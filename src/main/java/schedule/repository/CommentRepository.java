package schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import schedule.entity.Comment;
import schedule.entity.Schedule;
import schedule.entity.User;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findBySchedule_Id(Long Id);
    List<Comment> findByUser_UserId(Long userId);
    List<Comment> findBySchedule_User_UserId(Long userId);
    long countBySchedule_Id(Long Id);
    Long user(User user);

}

