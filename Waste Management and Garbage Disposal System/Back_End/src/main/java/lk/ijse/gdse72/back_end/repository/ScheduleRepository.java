package lk.ijse.gdse72.back_end.repository;

import lk.ijse.gdse72.back_end.entity.Schedule;
import lk.ijse.gdse72.back_end.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule,Long> {
    @Query("SELECT s FROM Schedule s WHERE s.id = :id")
    Schedule findByIds(String id);
    @Query("SELECT s FROM Schedule s WHERE s.user = :id")
    List<Schedule> findByUser(User id);
}
