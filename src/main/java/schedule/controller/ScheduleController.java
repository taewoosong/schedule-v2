package schedule.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import schedule.dto.*;
import schedule.service.ScheduleService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ScheduleController {
    private final ScheduleService scheduleService;

    // 일정생성
    @PostMapping("/schedules")
    public ResponseEntity<ScheduleCreateResponseDto> createSchedule(@RequestBody ScheduleCreateRequestDto request){
        ScheduleCreateResponseDto scheduleCreateResponseDto = scheduleService.createSchedule(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(scheduleCreateResponseDto);
    }

    // 전체조회
    @GetMapping("/schedules")
    public ResponseEntity<List<ScheduleReadResponseDto>> getAllSchedules(){
        List<ScheduleReadResponseDto> scheduleReadResponseDto = scheduleService.findAllSchedules();
        return ResponseEntity.status(HttpStatus.OK).body(scheduleReadResponseDto);
    }

    // 단건조회
    @GetMapping("/schedules/{id}")
    public ResponseEntity<ScheduleReadResponseDto> getOneSchedules(@PathVariable Long id){
        ScheduleReadResponseDto scheduleReadResponseDto = scheduleService.findScheduleById(id);
        return ResponseEntity.status(HttpStatus.OK).body(scheduleReadResponseDto);
    }

    // 일정수정
    @PatchMapping("/schedules/{id}")
    public ResponseEntity<ScheduleUpdateResponseDto> updateSchedule(@PathVariable Long id, @RequestBody ScheduleUpdateRequestDto request){
        ScheduleUpdateResponseDto scheduleUpdateResponseDto = scheduleService.updateSchedule(request , id);
        return ResponseEntity.status(HttpStatus.OK).body(scheduleUpdateResponseDto);
    }

    // 일정삭제
    @DeleteMapping("/schedules/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id, @RequestBody ScheduleDeleteRequestDto request){
        scheduleService.deleteScheduleById(request, id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
