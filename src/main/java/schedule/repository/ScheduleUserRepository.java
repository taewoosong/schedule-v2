package schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import schedule.entity.ScheduleUserEntity;

public interface ScheduleUserRepository extends JpaRepository<ScheduleUserEntity, Long> {
}
