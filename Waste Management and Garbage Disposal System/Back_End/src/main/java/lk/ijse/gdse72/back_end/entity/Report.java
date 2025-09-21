package lk.ijse.gdse72.back_end.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "reports")
    private User user;

    private String date;
    private String type;
    private String address;
    private String level;
    private String description;
    private String states;

    public Report(User user, String date, String type, String address, String level, String description, String states) {
        this.user = user;
        this.date = date;
        this.type = type;
        this.address = address;
        this.level = level;
        this.description = description;
        this.states = states;
    }
}
