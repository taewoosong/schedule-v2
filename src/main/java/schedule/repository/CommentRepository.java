package schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import schedule.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}
