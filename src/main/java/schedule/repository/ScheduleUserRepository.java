package schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import schedule.entity.Comment;
import schedule.entity.User;

import java.util.List;
import java.util.Optional;

public interface ScheduleUserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByEmailAndUserIdNot  (String email, Long userId);
}
