package com.timetable.service;

import com.timetable.dto.TimetableRequest;
import com.timetable.dto.TimetableResponse;
import com.timetable.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TimetableGeneratorService {

    @Autowired
    private TimeSlotGeneratorService slotService;

    public TimetableResponse generate(TimetableRequest request) {
        TimetableResponse response = new TimetableResponse();
        List<String> warnings = new ArrayList<>();

        CollegeConfig config  = request.getCollegeConfig();
        List<Teacher> teachers = request.getTeachers();
        List<String> sections = config.getSectionNames();
        List<String> days     = config.getWorkingDays();

        List<TimeSlot> allSlots    = slotService.generateTimeSlots(config);
        List<TimeSlot> periodSlots = slotService.getPeriodSlots(allSlots);
        List<Integer> morningIdx   = slotService.getMorningPeriodIndices(periodSlots, config.getLunchStartTime());
        List<Integer> afternoonIdx = slotService.getAfternoonPeriodIndices(periodSlots, config.getLunchStartTime());

        int totalPeriods = periodSlots.size();

        // Assign IDs
        for (int i = 0; i < teachers.size(); i++)
            if (teachers.get(i).getId() == null || teachers.get(i).getId().isBlank())
                teachers.get(i).setId("T" + (i + 1));

        // Grid: section -> day -> period-index -> entry
        Map<String, Map<String, TimetableEntry[]>> grid = new LinkedHashMap<>();
        for (String sec : sections) {
            grid.put(sec, new LinkedHashMap<>());
            for (String day : days)
                grid.get(sec).put(day, new TimetableEntry[totalPeriods]);
        }

        // Teacher busy tracker: teacherId -> day -> set of period indices
        Map<String, Map<String, Set<Integer>>> busy = new HashMap<>();
        for (Teacher t : teachers) {
            busy.put(t.getId(), new HashMap<>());
            for (String day : days)
                busy.get(t.getId()).put(day, new HashSet<>());
        }

        Random rnd = new Random(42);

        // ---- STEP 1: Schedule LAB sessions first ----
        for (String sec : sections) {
            for (Teacher t : teachers) {
                if (t.getLabSessionsPerWeek() <= 0 || !t.isCanHandleLab()) continue;
                int labPeriods = Math.max(2, config.getLabDurationMins() / config.getPeriodDurationMins());
                int scheduled  = 0;

                List<String> shuffled = new ArrayList<>(days);
                Collections.shuffle(shuffled, rnd);

                for (String day : shuffled) {
                    if (scheduled >= t.getLabSessionsPerWeek()) break;
                    if (t.getUnavailableDays() != null && t.getUnavailableDays().contains(day)) continue;

                    int[] start = findConsecutive(grid.get(sec).get(day), busy.get(t.getId()).get(day), afternoonIdx, labPeriods);
                    if (start == null)
                        start = findConsecutive(grid.get(sec).get(day), busy.get(t.getId()).get(day), morningIdx, labPeriods);

                    if (start != null) {
                        String labSubj = (t.getLabSubject() != null && !t.getLabSubject().isBlank())
                                ? t.getLabSubject() : t.getSubject() + " Lab";
                        for (int k = 0; k < labPeriods; k++) {
                            int idx = start[0] + k;
                            grid.get(sec).get(day)[idx] = new TimetableEntry(
                                    day, sec, periodSlots.get(idx), labSubj, t.getName(), t.getId(), "lab");
                            busy.get(t.getId()).get(day).add(idx);
                        }
                        scheduled++;
                    } else {
                        warnings.add("Could not schedule lab for " + t.getName() + " (Section " + sec + ") on " + day);
                    }
                }
            }
        }

        // ---- STEP 2: Schedule Theory periods ----
        for (String sec : sections) {
            for (Teacher t : teachers) {
                int total = t.getPeriodsPerWeekPerSection();
                int assigned = 0;

                List<String> orderedDays = preferredDayOrder(days, t.getPreferredDays(), t.getUnavailableDays(), rnd);
                int perDay = Math.max(1, total / days.size());
                List<Integer> preferred = preferredIndices(t.getPreferredTimeSlot(), morningIdx, afternoonIdx);

                for (String day : orderedDays) {
                    if (assigned >= total) break;
                    if (t.getUnavailableDays() != null && t.getUnavailableDays().contains(day)) continue;
                    int dayCount = 0;

                    for (int idx : preferred) {
                        if (assigned >= total || dayCount >= perDay) break;
                        if (grid.get(sec).get(day)[idx] != null) continue;
                        if (busy.get(t.getId()).get(day).contains(idx)) continue;

                        grid.get(sec).get(day)[idx] = new TimetableEntry(
                                day, sec, periodSlots.get(idx), t.getSubject(), t.getName(), t.getId(), "theory");
                        busy.get(t.getId()).get(day).add(idx);
                        assigned++;
                        dayCount++;
                    }
                }

                if (assigned < total)
                    warnings.add("Only " + assigned + "/" + total + " theory periods for "
                            + t.getName() + " (Section " + sec + ")");
            }
        }

        // ---- STEP 3: Fill remaining slots as Free Period ----
        for (String sec : sections)
            for (String day : days)
                for (int i = 0; i < totalPeriods; i++)
                    if (grid.get(sec).get(day)[i] == null)
                        grid.get(sec).get(day)[i] = new TimetableEntry(
                                day, sec, periodSlots.get(i), "Free Period", "-", "-", "free");

        // ---- BUILD section timetable map ----
        Map<String, Map<String, List<TimetableEntry>>> timetableMap = new LinkedHashMap<>();
        for (String sec : sections) {
            timetableMap.put(sec, new LinkedHashMap<>());
            for (String day : days) {
                List<TimetableEntry> list = new ArrayList<>();
                TimetableEntry[] pg = grid.get(sec).get(day);
                int pi = 0;
                for (TimeSlot slot : allSlots) {
                    if ("period".equals(slot.getType()))
                        list.add(pg[pi++]);
                    else
                        list.add(new TimetableEntry(day, sec, slot, slot.getLabel(), "-", "-", slot.getType()));
                }
                timetableMap.get(sec).put(day, list);
            }
        }

        // ---- BUILD teacher timetable map ----
        Map<String, Map<String, List<TimetableEntry>>> teacherMap = new LinkedHashMap<>();
        for (Teacher t : teachers) {
            teacherMap.put(t.getName(), new LinkedHashMap<>());
            for (String day : days) {
                List<TimetableEntry> list = new ArrayList<>();
                for (String sec : sections)
                    for (TimetableEntry e : timetableMap.get(sec).get(day))
                        if (t.getId().equals(e.getTeacherId()))
                            list.add(new TimetableEntry(e.getDay(), e.getSection(),
                                    e.getTimeSlot(), e.getSubject(), e.getTeacherName(), e.getTeacherId(), e.getType()));
                list.sort(Comparator.comparing(e -> e.getTimeSlot().getStartTime()));
                teacherMap.get(t.getName()).put(day, list);
            }
        }

        response.setSuccess(true);
        response.setMessage("Timetable generated successfully!");
        response.setTimeSlots(allSlots);
        response.setTimetable(timetableMap);
        response.setTeacherTimetable(teacherMap);
        response.setWarnings(warnings);
        return response;
    }

    // Find consecutive free slots in candidateIndices
    private int[] findConsecutive(TimetableEntry[] grid, Set<Integer> teacherBusy,
                                   List<Integer> candidates, int needed) {
        List<Integer> sorted = new ArrayList<>(candidates);
        Collections.sort(sorted);
        for (int i = 0; i <= sorted.size() - needed; i++) {
            boolean ok = true;
            int start = sorted.get(i);
            for (int k = 0; k < needed; k++) {
                int idx = start + k;
                if (idx >= grid.length || grid[idx] != null
                        || teacherBusy.contains(idx) || !sorted.contains(idx)) {
                    ok = false; break;
                }
            }
            if (ok) return new int[]{start};
        }
        return null;
    }

    private List<String> preferredDayOrder(List<String> all, List<String> preferred,
                                            List<String> unavail, Random rnd) {
        List<String> order = new ArrayList<>();
        if (preferred != null)
            for (String d : preferred)
                if (all.contains(d) && (unavail == null || !unavail.contains(d))) order.add(d);
        for (String d : all)
            if (!order.contains(d) && (unavail == null || !unavail.contains(d))) order.add(d);
        return order;
    }

    private List<Integer> preferredIndices(String pref, List<Integer> morning, List<Integer> afternoon) {
        List<Integer> combined = new ArrayList<>();
        if ("afternoon".equalsIgnoreCase(pref)) { combined.addAll(afternoon); combined.addAll(morning); }
        else { combined.addAll(morning); combined.addAll(afternoon); }
        return combined;
    }
}