package lk.ijse.gdse72.back_end.service;


//
//import com.assignment.backend.dto.AuthDTO;
//import com.assignment.backend.dto.AuthResponseDTO;
//import com.assignment.backend.dto.RegisterDTO;
//import com.assignment.backend.entity.Role;
//import com.assignment.backend.entity.User;
//import com.assignment.backend.repository.UserRepository;
//import com.assignment.backend.util.JwtUtil;
import lk.ijse.gdse72.back_end.dto.*;
import lk.ijse.gdse72.back_end.entity.Report;
import lk.ijse.gdse72.back_end.entity.Role;
import lk.ijse.gdse72.back_end.entity.User;
import lk.ijse.gdse72.back_end.repository.UserRepository;
import lk.ijse.gdse72.back_end.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthResponseDTO authenticate(AuthDTO authDTO) {
        User user =
                userRepository.findByEmail(authDTO.getEmail())
                        .orElseThrow(
                                ()-> new UsernameNotFoundException("Username not found"));
        if (!passwordEncoder.matches
                (authDTO.getPassword(),
                        user.getPassword())) {
            throw new BadCredentialsException("Wrong password");
        }
        String  token = jwtUtil.generateToken(authDTO.getEmail());
        String role = String.valueOf(user.getRole());
        return new AuthResponseDTO(token);
    }

    public String register(RegisterDTO registerDTO) {

        if (userRepository.findByEmail(registerDTO.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        if (!registerDTO.getPassword().equals(registerDTO.getConfirmPassword())) {
            throw new RuntimeException("Passwords do not match");
        }

        User user = User.builder()
                .username(registerDTO.getUsername())  // fix here
                .email(registerDTO.getEmail())
                .password(passwordEncoder.encode(registerDTO.getPassword()))
                .address(registerDTO.getAddress())
                .role(Role.valueOf(registerDTO.getRole()))
                .build();

        userRepository.save(user);
        return "User Registration Successful";
    }

    public List<UserDto> getEmployee() {
        List<User> list = userRepository.findAll();
        List<UserDto> newList = new ArrayList<>();
        for (User user: list){
            newList.add(
                    new UserDto(
                            user.getId(),
                            user.getUsername(),
                            user.getEmail(),
                            user.getPassword(),
                            user.getConfirmPassword(),
                            user.getAddress(),
                            user.getRole()
                    )
            );
        }
        return newList;
    }

    public String deleteEmployee(String id) {
        User user = userRepository.findByIds(id);
        userRepository.delete(user);
        return "User Registration Successful";
    }

    public String updateEmployee(String id) {
        User user = userRepository.findByIds(id);
        userRepository.save(user);
        return "User Registration Successful";
    }

    public Object updateEmployee(UserDto userDto) {
        User user = userRepository.findByIds(userDto.getId().toString());
        user.setEmail(userDto.getEmail());
        user.setAddress(userDto.getAddress());
        user.setRole(userDto.getRole());
        userRepository.save(user);
        return "Successful";
    }
}