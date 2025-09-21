package lk.ijse.gdse72.back_end.repository;

import lk.ijse.gdse72.back_end.entity.Message;
import lk.ijse.gdse72.back_end.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<Report,Long> {
}
