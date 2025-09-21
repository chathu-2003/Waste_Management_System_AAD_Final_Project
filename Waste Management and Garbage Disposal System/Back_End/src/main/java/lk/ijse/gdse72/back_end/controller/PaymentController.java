package lk.ijse.gdse72.back_end.controller;

import lk.ijse.gdse72.back_end.dto.ApiResponse;
import lk.ijse.gdse72.back_end.dto.PaymentDto;
import lk.ijse.gdse72.back_end.dto.RegisterDTO;
import lk.ijse.gdse72.back_end.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
@RequiredArgsConstructor
@CrossOrigin
public class PaymentController {
    @Autowired
    PaymentService paymentService;
    @PostMapping("/save")
    public ResponseEntity<ApiResponse> registerUser(
            @RequestBody PaymentDto paymentDto) {
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                paymentService.save(paymentDto)));
    }

    @PostMapping("/retrieve")
    public ResponseEntity<ApiResponse> registerUser() {
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                paymentService.retrieve()));
    }
}
