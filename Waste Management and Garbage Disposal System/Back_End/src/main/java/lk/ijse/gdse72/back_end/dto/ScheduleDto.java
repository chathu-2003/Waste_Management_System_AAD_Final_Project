package lk.ijse.gdse72.back_end.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScheduleDto {
    private Long id;
    private String user;
    private String address;
    private String date;
    private String time;
    private String phone;
    private String type;
    private String note;
    private String asignEmployee;

    public ScheduleDto(String user, String address, String date, String time, String phone, String type, String note) {
        this.user = user;
        this.address = address;
        this.date = date;
        this.time = time;
        this.phone = phone;
        this.type = type;
        this.note = note;
    }

    public ScheduleDto(String user, String address, String date, String time, String phone, String type, String note, String asignEmployee) {
        this.user = user;
        this.address = address;
        this.date = date;
        this.time = time;
        this.phone = phone;
        this.type = type;
        this.note = note;
        this.asignEmployee = asignEmployee;
    }
}
