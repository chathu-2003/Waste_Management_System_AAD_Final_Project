package lk.ijse.gdse72.back_end.controller;

import lk.ijse.gdse72.back_end.dto.ApiResponse;
import lk.ijse.gdse72.back_end.dto.AuthDTO;
import lk.ijse.gdse72.back_end.dto.RegisterDTO;
import lk.ijse.gdse72.back_end.dto.UserDto;
import lk.ijse.gdse72.back_end.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerUser(
            @RequestBody RegisterDTO registerDTO) {
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                authService.register(registerDTO))
        );
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(
            @RequestBody AuthDTO authDTO) {
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                authService.authenticate(authDTO))
        );
    }

    @PostMapping("/get-employee")
    public ResponseEntity<ApiResponse> getEmployee() {
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                authService.getEmployee())
        );
    }

    @PostMapping("/delete-employee")
    public ResponseEntity<ApiResponse> deleteEmployee(@Param("id") String id) {
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                authService.deleteEmployee(id))
        );
    }

    @PostMapping("/update-employee")
    public ResponseEntity<ApiResponse> updateEmployee(@RequestBody UserDto userDto) {
        return ResponseEntity.ok(new ApiResponse(
                200,
                "OK",
                authService.updateEmployee(userDto))
        );
    }
}