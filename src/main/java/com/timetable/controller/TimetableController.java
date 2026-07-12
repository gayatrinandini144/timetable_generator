package com.timetable.controller;

import com.timetable.dto.TimetableRequest;
import com.timetable.dto.TimetableResponse;
import com.timetable.model.CollegeConfig;
import com.timetable.model.TimeSlot;
import com.timetable.service.TimeSlotGeneratorService;
import com.timetable.service.TimetableGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TimetableController {

    @Autowired
    private TimetableGeneratorService generatorService;

    @Autowired
    private TimeSlotGeneratorService slotService;

    @PostMapping("/generate")
    public ResponseEntity<TimetableResponse> generateTimetable(@RequestBody TimetableRequest request) {
        try {
            TimetableResponse response = generatorService.generate(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            TimetableResponse err = new TimetableResponse();
            err.setSuccess(false);
            err.setMessage("Error: " + e.getMessage());
            return ResponseEntity.badRequest().body(err);
        }
    }

    @PostMapping("/preview-slots")
    public ResponseEntity<List<TimeSlot>> previewSlots(@RequestBody CollegeConfig config) {
        try {
            List<TimeSlot> slots = slotService.generateTimeSlots(config);
            return ResponseEntity.ok(slots);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Smart Timetable Generator is running!");
    }
}