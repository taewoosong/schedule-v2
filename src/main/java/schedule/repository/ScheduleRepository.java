package schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import schedule.entity.Schedule;

import java.util.List;
import java.util.Optional;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    Optional<Schedule> findById(Long userId);

    List<Schedule> findByUser_UserId(Long userId);
}
