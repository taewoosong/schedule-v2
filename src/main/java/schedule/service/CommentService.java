package schedule.service;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import schedule.dto.CommentCreateRequestDto;
import schedule.dto.CommentCreateResponseDto;
import schedule.entity.Comment;
import schedule.entity.Schedule;
import schedule.entity.User;
import schedule.exception.ServiceException;
import schedule.repository.CommentRepository;
import schedule.repository.ScheduleRepository;
import schedule.repository.ScheduleUserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final ScheduleRepository scheduleRepository;
    private final ScheduleUserRepository scheduleUserRepository;
    private final CommentRepository commentRepository;

    //댓글생성
    @Transactional
    public CommentCreateResponseDto createComment(CommentCreateRequestDto request, Long userId , Long scheduleId) {
        User user = scheduleUserRepository.findById(userId).orElseThrow
                (() -> new ServiceException(HttpStatus.NOT_FOUND,"없는 유저 입니다."));
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow
                (() -> new ServiceException(HttpStatus.NOT_FOUND,"없는 일정 입니다."));
        Comment comment = new Comment(
                user,
                schedule,
                request.getComment()
        );
        Comment savedComment = commentRepository.save(comment);
        return new CommentCreateResponseDto(
                savedComment.getId(),
                userId,
                scheduleId,
                savedComment.getComment(),
                savedComment.getCreatedAt(),
                savedComment.getModifiedAt()
        );

    }
    // 해당글 댓글 전체조회
    @Transactional(readOnly = true)
    public List<CommentCreateResponseDto> getAllComments(Long scheduleId) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow
                (() -> new ServiceException(HttpStatus.NOT_FOUND,"없는 일정 입니다."));
        List<Comment> comments = commentRepository.findBySchedule_Id(scheduleId);
        List<CommentCreateResponseDto> dtos = comments.stream()
                .map(commentEntity -> new CommentCreateResponseDto(
                        commentEntity.getId(),
                        commentEntity.getUser().getUserId(),
                        scheduleId,
                        commentEntity.getComment(),
                        commentEntity.getCreatedAt(),
                        commentEntity.getModifiedAt()

                ))
                .toList();
        return dtos;
    }

}
