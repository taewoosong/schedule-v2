package schedule.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import schedule.dto.CommentCreateRequestDto;
import schedule.dto.CommentCreateResponseDto;
import schedule.exception.ServiceException;
import schedule.service.CommentService;
import schedule.session.SessionUser;

@RestController
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    // 댓글생성
    @PostMapping("/schedules/{scheduleId}/comments")
    public ResponseEntity<CommentCreateResponseDto>  createComment(@PathVariable Long scheduleId,
            @Valid @RequestBody CommentCreateRequestDto request,
            @SessionAttribute(name ="loginUser" , required = false) SessionUser sessionUser) {
        if(sessionUser == null){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"로그인이 필요합니다.");
        }
        CommentCreateResponseDto commentCreateResponseDto = commentService.createComment(request,
                sessionUser.getUserId(), scheduleId);
        return ResponseEntity.status(HttpStatus.CREATED).body(commentCreateResponseDto);
    }
}
