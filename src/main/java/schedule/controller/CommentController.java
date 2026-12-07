package schedule.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import schedule.dto.CommentCreateRequestDto;
import schedule.dto.CommentCreateResponseDto;
import schedule.exception.ServiceException;
import schedule.repository.CommentRepository;
import schedule.service.CommentService;
import schedule.session.SessionUser;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    // 댓글생성
    @PostMapping("/schedules/{scheduleId}/comments")
    public ResponseEntity<CommentCreateResponseDto>  createComment(@PathVariable Long scheduleId,
            @Valid @RequestBody CommentCreateRequestDto request,
            @SessionAttribute(name = "loginUser" , required = false) SessionUser sessionUser) {
        if(sessionUser == null){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"로그인이 필요합니다.");
        }
        CommentCreateResponseDto commentCreateResponseDto = commentService.createComment(request,
                sessionUser.getUserId(), scheduleId);
        return ResponseEntity.status(HttpStatus.CREATED).body(commentCreateResponseDto);
    }

    // 해당글 댓글 전체조회
    @GetMapping("/schedules/{scheduleId}/comments")
    public ResponseEntity<List<CommentCreateResponseDto>> getAllComment(@PathVariable Long scheduleId,
            @SessionAttribute(name = "loginUser" , required = false) SessionUser sessionUser){
        if(sessionUser == null){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"로그인이 필요합니다.");
        }
        List<CommentCreateResponseDto> commentCreateResponseDtos = commentService.getAllComments(scheduleId);
        return ResponseEntity.status(HttpStatus.OK).body(commentCreateResponseDtos);
    }

}
