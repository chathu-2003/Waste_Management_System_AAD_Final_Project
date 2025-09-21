package lk.ijse.gdse72.back_end.controller;

import lk.ijse.gdse72.back_end.dto.ApiResponse;
import lk.ijse.gdse72.back_end.dto.ScheduleDto;
import lk.ijse.gdse72.back_end.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/message")
public class MessageController {
    @Autowired
    ScheduleService scheduleService;

    @PostMapping("/save")
    public ResponseEntity<ApiResponse> saveSchedule(@RequestBody ScheduleDto scheduleDto){
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                scheduleService.save(scheduleDto)));
    }
}
