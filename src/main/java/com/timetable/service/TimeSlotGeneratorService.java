package com.timetable.service;

import com.timetable.model.CollegeConfig;
import com.timetable.model.TimeSlot;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class TimeSlotGeneratorService {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("HH:mm");

    public List<TimeSlot> generateTimeSlots(CollegeConfig config) {
        List<TimeSlot> slots = new ArrayList<>();

        LocalTime current   = LocalTime.parse(config.getStartTime(), FMT);
        LocalTime endOfDay  = LocalTime.parse(config.getEndTime(), FMT);
        LocalTime lunchStart = LocalTime.parse(config.getLunchStartTime(), FMT);
        LocalTime lunchEnd   = lunchStart.plusMinutes(config.getLunchDurationMins());

        int periodNum = 1;
        boolean lunchAdded = false;

        while (current.isBefore(endOfDay)) {

            // Insert lunch exactly at lunchStart
            if (!lunchAdded && !current.isBefore(lunchStart) && current.isBefore(lunchEnd)) {
                slots.add(new TimeSlot(format(current), format(lunchEnd), "lunch", 0));
                current = lunchEnd;
                lunchAdded = true;
                continue;
            }

            // Insert partial break + lunch if period would cross lunchStart
            if (!lunchAdded
                    && current.plusMinutes(config.getPeriodDurationMins()).isAfter(lunchStart)
                    && !current.equals(lunchStart)) {
                if (!current.equals(lunchStart))
                    slots.add(new TimeSlot(format(current), format(lunchStart), "break", 0));
                slots.add(new TimeSlot(format(lunchStart), format(lunchEnd), "lunch", 0));
                current = lunchEnd;
                lunchAdded = true;
                continue;
            }

            LocalTime periodEnd = current.plusMinutes(config.getPeriodDurationMins());
            if (periodEnd.isAfter(endOfDay)) break;

            slots.add(new TimeSlot(format(current), format(periodEnd), "period", periodNum++));
            current = periodEnd;

            // Short break between periods
            if (config.getBreakDurationMins() > 0 && current.isBefore(endOfDay)) {
                LocalTime breakEnd = current.plusMinutes(config.getBreakDurationMins());
                if (!lunchAdded && breakEnd.isAfter(lunchStart)) continue;
                if (!breakEnd.isAfter(endOfDay)) {
                    slots.add(new TimeSlot(format(current), format(breakEnd), "break", 0));
                    current = breakEnd;
                }
            }
        }
        return slots;
    }

    public List<TimeSlot> getPeriodSlots(List<TimeSlot> allSlots) {
        return allSlots.stream().filter(s -> "period".equals(s.getType())).toList();
    }

    public List<Integer> getMorningPeriodIndices(List<TimeSlot> periodSlots, String lunchStart) {
        LocalTime lunch = LocalTime.parse(lunchStart, FMT);
        List<Integer> idx = new ArrayList<>();
        for (int i = 0; i < periodSlots.size(); i++)
            if (LocalTime.parse(periodSlots.get(i).getStartTime(), FMT).isBefore(lunch)) idx.add(i);
        return idx;
    }

    public List<Integer> getAfternoonPeriodIndices(List<TimeSlot> periodSlots, String lunchStart) {
        LocalTime lunch = LocalTime.parse(lunchStart, FMT);
        List<Integer> idx = new ArrayList<>();
        for (int i = 0; i < periodSlots.size(); i++)
            if (!LocalTime.parse(periodSlots.get(i).getStartTime(), FMT).isBefore(lunch)) idx.add(i);
        return idx;
    }

    private String format(LocalTime t) { return t.format(FMT); }
}