package schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import schedule.entity.ScheduleEntity;

public interface ScheduleRepository extends JpaRepository<ScheduleEntity, Long> {
}
