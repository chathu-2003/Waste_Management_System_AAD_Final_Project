package lk.ijse.gdse72.back_end.repository;

//import lk.ijse.gdse72.spring_sequrity_with_jwt.entity.User;
import lk.ijse.gdse72.back_end.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);

    @Query("SELECT u FROM User u WHERE u.email = :address")
    User findByEmails(@Param("address") String address);
    @Query("SELECT u FROM User u WHERE u.id = :address")
    User findByEmailsid(@Param("address") String address);

    @Query("SELECT u FROM User u WHERE u.id = :id")
    User findByIds(@Param("id") String id);
}
