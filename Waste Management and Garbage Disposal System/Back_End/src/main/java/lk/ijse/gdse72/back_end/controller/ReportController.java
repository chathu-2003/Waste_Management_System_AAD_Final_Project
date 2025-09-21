package lk.ijse.gdse72.back_end.controller;

import lk.ijse.gdse72.back_end.dto.ApiResponse;
import lk.ijse.gdse72.back_end.dto.ReportDto;
import lk.ijse.gdse72.back_end.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/report")
public class ReportController {
    @Autowired
    ReportService reportService;

    @PostMapping("/save")
    public ResponseEntity<ApiResponse> saveReport(@RequestBody ReportDto reportDto){
        System.out.println("save report");
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                reportService.save(reportDto))
        );
    }

    @GetMapping("/retrieve")
    public ResponseEntity<ApiResponse> retrieveReport(){
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                reportService.retrieve()
        ));
    }

    @PostMapping("/delete")
    public ResponseEntity<ApiResponse> deleteReport(@Param("id") String id){
        System.out.println("delete report");
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                reportService.delete(id))
        );
    }

    @PostMapping("/update")
    public ResponseEntity<ApiResponse> updateReport(@Param("id") String id,@Param("level") String level){
        System.out.println("update report");
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                reportService.update(id,level))
        );
    }

}
