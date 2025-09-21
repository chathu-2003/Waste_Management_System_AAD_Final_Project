package lk.ijse.gdse72.back_end.controller;

import lk.ijse.gdse72.back_end.dto.ApiResponse;
import lk.ijse.gdse72.back_end.dto.ScheduleDto;
import lk.ijse.gdse72.back_end.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/schedule")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class SheduleController {
    @Autowired
    ScheduleService scheduleService;

    @PostMapping("/save")
    public ResponseEntity<ApiResponse> saveSchedule(@RequestBody ScheduleDto scheduleDto){
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                scheduleService.save(scheduleDto)
        ));
    }

    @GetMapping("/retrieve")
    public ResponseEntity<ApiResponse> retrieveSchedule(){
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                scheduleService.retreive()
        ));
    }

    @PostMapping("/delete-employee")
    public ResponseEntity<ApiResponse> deleteSchedule(@Param("id") String id) {
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                scheduleService.deleteSchedule(id))
        );
    }

    @PostMapping("/update-employee")
    public ResponseEntity<ApiResponse> updateSchedule(@RequestBody ScheduleDto scheduleDto) {
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                scheduleService.updateSchedule(scheduleDto))
        );
    }
    @PostMapping("/get-employee")
    public ResponseEntity<ApiResponse> getByEmployee(@Param("id") String id) {
        System.out.println(id);
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                scheduleService.getByEmployee(id))
        );
    }
    @PostMapping("/set-employee-schedule")
    public ResponseEntity<ApiResponse> setemployeeschedule(@Param("id") String id,@Param("user") String user) {
        System.out.println(user);
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                scheduleService.setEmployeeSchedule(id,user))
        );
    }
}
