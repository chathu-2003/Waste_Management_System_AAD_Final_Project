package lk.ijse.gdse72.back_end.service;

import lk.ijse.gdse72.back_end.dto.PaymentDto;
import lk.ijse.gdse72.back_end.dto.ScheduleDto;
import lk.ijse.gdse72.back_end.entity.Payment;
import lk.ijse.gdse72.back_end.entity.Schedule;
import lk.ijse.gdse72.back_end.repository.PaymentRepository;
import lk.ijse.gdse72.back_end.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PaymentService {
    @Autowired
    PaymentRepository paymentRepository;
    @Autowired
    UserRepository userRepository;
    public String save(PaymentDto paymentDto) {
        paymentRepository.save(
                new Payment(
                        paymentDto.getWasteTypeText(),
                        paymentDto.getAmount(),
                        paymentDto.getMethod(),
                        paymentDto.getReference(),
                        paymentDto.getNotes(),
                        paymentDto.getStatus(),
                        paymentDto.getDate(),
                        userRepository.findByEmailsid(paymentDto.getUser())
                )
        );
        return "Save Successfully";
    }

    public List<PaymentDto> retrieve() {
        List<Payment> data = paymentRepository.findAll();
        List<PaymentDto> newData = new ArrayList<>();
        for (Payment payment: data){
            newData.add(
                    new PaymentDto(
                            payment.getId(),
                            payment.getDate(),
                            payment.getWasteTypeText(),
                            payment.getAmount(),
                            payment.getMethod(),
                            payment.getReference(),
                            payment.getNotes(),
                            payment.getUser().getUsername(),
                            payment.getStatus()
                    )
            );
        }
        return  newData;
    }
}
