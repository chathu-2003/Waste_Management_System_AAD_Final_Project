package lk.ijse.gdse72.back_end.dto;

import lk.ijse.gdse72.back_end.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Long id;
    private String username;
    private String email;
    private String password;
    private String confirmPassword;
    private String address;
    private Role role;

}
