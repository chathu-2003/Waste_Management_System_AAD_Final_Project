package lk.ijse.gdse72.back_end.repository;

import lk.ijse.gdse72.back_end.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
}
