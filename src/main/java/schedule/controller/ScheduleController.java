package schedule.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import schedule.dto.*;
import schedule.exception.ServiceException;
import schedule.service.ScheduleService;
import schedule.session.SessionUser;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ScheduleController {
    private final ScheduleService scheduleService;

    // 일정생성
    @PostMapping("/schedules")
    public ResponseEntity<ScheduleCreateResponseDto> createSchedule(
            @Valid @RequestBody ScheduleCreateRequestDto request,
            @SessionAttribute(name ="loginUser", required = false) SessionUser sessionUser) {
        if(sessionUser == null){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"로그인이 필요합니다.");
        }

        ScheduleCreateResponseDto scheduleCreateResponseDto = scheduleService.createSchedule(request, sessionUser.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED).body(scheduleCreateResponseDto);
    }

    // 전체조회
    @GetMapping("/schedules")
    public ResponseEntity<Page<SchedulePageResponseDto>> getAllSchedules(
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10")int size,
            @SessionAttribute(name ="loginUser", required = false) SessionUser sessionUser){
        if(sessionUser == null){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"로그인이 필요합니다.");
        }
        if(page < 0){
            throw new ServiceException(HttpStatus.BAD_REQUEST,"페이지 번호는 0 이상이어야 합니다.");
        }
        if(size < 1){
            throw new ServiceException(HttpStatus.BAD_REQUEST,"페이지 크기는 1 이상이어야 합니다.");
        }
        Page<SchedulePageResponseDto> scheduleReadResponseDto = scheduleService.findAllSchedules(sessionUser.getUserId(), page , size);
        return ResponseEntity.status(HttpStatus.OK).body(scheduleReadResponseDto);
    }

    // 단건조회
    @GetMapping("/schedules/{id}")
    public ResponseEntity<ScheduleReadResponseDto> getOneSchedules(@PathVariable Long id ,@SessionAttribute(name ="loginUser", required = false) SessionUser sessionUser){
        if(sessionUser == null){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"로그인이 필요합니다.");
        }
        ScheduleReadResponseDto scheduleReadResponseDto = scheduleService.findScheduleById(sessionUser.getUserId(), id);
        return ResponseEntity.status(HttpStatus.OK).body(scheduleReadResponseDto);
    }

    // 일정수정
    @PatchMapping("/schedules/{id}")
    public ResponseEntity<ScheduleUpdateResponseDto> updateSchedule(@PathVariable Long id,
                                                                    @Valid @RequestBody ScheduleUpdateRequestDto request ,
                                                                    @SessionAttribute(name ="loginUser", required = false) SessionUser sessionUser){
        if(sessionUser == null){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"로그인이 필요합니다.");
        }
        ScheduleUpdateResponseDto scheduleUpdateResponseDto = scheduleService.updateSchedule(request ,id ,sessionUser.getUserId());
        return ResponseEntity.status(HttpStatus.OK).body(scheduleUpdateResponseDto);
    }

    // 일정삭제
    @DeleteMapping("/schedules/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id,
                                               @Valid @RequestBody ScheduleDeleteRequestDto request,
                                               @SessionAttribute(name="loginUser",required = false) SessionUser sessionUser){
        if(sessionUser == null){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"로그인이 필요합니다.");
        }
        scheduleService.deleteScheduleById(request, id, sessionUser.getUserId());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
