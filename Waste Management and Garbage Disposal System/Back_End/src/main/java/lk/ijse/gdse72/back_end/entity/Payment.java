package lk.ijse.gdse72.back_end.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String wasteTypeText;
    private String amount;
    private String method ;
    private String reference;
    private String notes;
    private String status;
    private String date;

    @ManyToOne
    @JoinColumn(name = "user")
    private User user;

    public Payment(String wasteTypeText, String amount, String method, String reference, String notes, String status, String date, User user) {
        this.wasteTypeText = wasteTypeText;
        this.amount = amount;
        this.method = method;
        this.reference = reference;
        this.notes = notes;
        this.status = status;
        this.date = date;
        this.user = user;
    }
}
