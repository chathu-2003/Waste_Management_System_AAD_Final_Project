package lk.ijse.gdse72.back_end.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDto {
    private Long id;
    private String date;
    private String wasteTypeText;
    private String amount;
    private String method ;
    private String reference;
    private String notes;
    private String user;
    private String status;
}
