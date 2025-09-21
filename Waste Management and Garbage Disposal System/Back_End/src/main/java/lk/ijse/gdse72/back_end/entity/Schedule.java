package lk.ijse.gdse72.back_end.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lk.ijse.gdse72.back_end.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user")
    @JsonIgnore
    private User user;

    private String address;
    private String date;
    private String time;
    private String phone;
    private String type;
    private String note;

    public Schedule(User user, String address, String date, String time, String phone, String type, String note, User asignUser) {
        this.user = user;
        this.address = address;
        this.date = date;
        this.time = time;
        this.phone = phone;
        this.type = type;
        this.note = note;
        this.asignUser = asignUser;
    }

    public Schedule(User user, String address, String date, String time, String phone, String type, String note) {
        this.user = user;
        this.address = address;
        this.date = date;
        this.time = time;
        this.phone = phone;
        this.type = type;
        this.note = note;
    }

    @ManyToOne
    @JoinColumn(name = "asignUser", nullable = true)
    @JsonIgnore
    private User asignUser;

    // safe toString – no User fields
    @Override
    public String toString() {
        return "Schedule(id=" + id +
                ", address=" + address +
                ", date=" + date +
                ", time=" + time +
                ", phone=" + phone +
                ", type=" + type +
                ", note=" + note + ")";
    }
}