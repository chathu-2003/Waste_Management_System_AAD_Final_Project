package lk.ijse.gdse72.back_end.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lk.ijse.gdse72.back_end.entity.Payment;
import lk.ijse.gdse72.back_end.entity.Role;
import lk.ijse.gdse72.back_end.entity.Schedule;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String email;
    private String password;
    @Transient
    private String confirmPassword;
    private String address;
    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Schedule> schedules;

    @OneToMany(mappedBy = "asignUser")
    @JsonIgnore
    private List<Schedule> asigns;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Payment> payments;

    // safe toString – no collections
    @Override
    public String toString() {
        return "User(id=" + id +
                ", username=" + username +
                ", email=" + email +
                ", address=" + address +
                ", role=" + role + ")";
    }
}