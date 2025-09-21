package lk.ijse.gdse72.back_end.repository;

import lk.ijse.gdse72.back_end.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message,Long> {
}
