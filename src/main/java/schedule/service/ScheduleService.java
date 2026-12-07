package schedule.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import schedule.config.PasswordEncoder;
import schedule.dto.*;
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
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final ScheduleUserRepository scheduleUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final CommentRepository commentRepository;

    // 일정생성
    @Transactional
    public ScheduleCreateResponseDto createSchedule(ScheduleCreateRequestDto request, Long userId) {

        User users = scheduleUserRepository.findById(userId)
                .orElseThrow(() -> new ServiceException(HttpStatus.NOT_FOUND,"없는 유저 입니다."));

        Schedule schedule = new Schedule(
                users,
                request.getTitle(),
                request.getContent(),
                passwordEncoder.encode(request.getPassword())
        );
        Schedule savedSchedule = scheduleRepository.save(schedule);
        return  new ScheduleCreateResponseDto(
                savedSchedule.getId(),
                savedSchedule.getUser().getUserId(),
                savedSchedule.getTitle(),
                savedSchedule.getContent(),
                savedSchedule.getCreatedAt(),
                savedSchedule.getModifiedAt()
        );
    }

    // 전체조회
    @Transactional(readOnly = true)
    public List<ScheduleReadResponseDto> findAllSchedules(Long userId) {
        List<Schedule> schedule = scheduleRepository.findByUser_UserId(userId);

        List<ScheduleReadResponseDto> dtos = schedule.stream()
                .map(scheduleEntity -> new ScheduleReadResponseDto
                        (
                        scheduleEntity.getId(),
                        scheduleEntity.getUser().getUserId(),
                        scheduleEntity.getTitle(),
                        scheduleEntity.getContent(),
                        scheduleEntity.getCreatedAt(),
                        scheduleEntity.getModifiedAt())
                )
                .toList();
        return dtos;
    }

    // 단건조회
    @Transactional(readOnly = true)
    public ScheduleReadResponseDto findScheduleById(Long userId, Long id) {
        Schedule schedule = scheduleRepository.findById(id).orElseThrow(
                () -> new ServiceException(HttpStatus.NOT_FOUND,"없는 일정입니다."));

        if(!userId.equals(schedule.getUser().getUserId())){
            throw new ServiceException(HttpStatus.FORBIDDEN,"조회 권한이 없습니다.");
        }

        return new ScheduleReadResponseDto(
                schedule.getId(),
                schedule.getUser().getUserId(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

    // 일정 수정
    @Transactional
    public ScheduleUpdateResponseDto updateSchedule(ScheduleUpdateRequestDto request, Long id, Long userId) {


        Schedule schedule = scheduleRepository.findById(id).orElseThrow(
                () -> new ServiceException(HttpStatus.NOT_FOUND,"없는 일정입니다."));

        if(!userId.equals(schedule.getUser().getUserId())){
            throw new ServiceException(HttpStatus.FORBIDDEN,"수정 권한이 없습니다.");
        }

        if(!passwordEncoder.matches(request.getPassword(), schedule.getPassword())){
            throw new ServiceException(HttpStatus.FORBIDDEN,"비밀번호가 일치하지 않습니다.");
        }

        schedule.scheduleUpdate(request.getTitle(),request.getContent());
        return new ScheduleUpdateResponseDto(
                schedule.getId(),
                schedule.getUser().getUserId(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

    // 일정 삭제
    @Transactional
    public void deleteScheduleById(ScheduleDeleteRequestDto request , Long id, Long userId) {

        Schedule schedule = scheduleRepository.findById(id).orElseThrow(
                () -> new ServiceException(HttpStatus.NOT_FOUND,"없는 일정입니다."));

        if(!userId.equals(schedule.getUser().getUserId())){
            throw new ServiceException(HttpStatus.FORBIDDEN,"삭제 권한이 없습니다.");
        }

        if(!passwordEncoder.matches(request.getPassword(), schedule.getPassword())){
            throw new ServiceException(HttpStatus.FORBIDDEN,"비밀번호가 일치하지 않습니다.");
        }
        List<Comment> commentList = commentRepository.findBySchedule_Id(id);
        commentRepository.deleteAll(commentList);
        scheduleRepository.deleteById(id);
    }

    //페이지 조회
    @Transactional(readOnly = true)
    public Page<SchedulePageResponseDto> findAllSchedules(Long userId, int page, int size) {
        // 페이징 및 정렬조건 생성
        Pageable pageSort = PageRequest.of(
                page, size, Sort.Direction.DESC, "modifiedAt");
        // 페이징 조건에 맞는 일정 조회
        Page<Schedule> schedules = scheduleRepository.findByUser_UserId(userId, pageSort);
        // page의 map 을 활용하여 DTO 변환
        Page<SchedulePageResponseDto> dtos = schedules.map(pageEntity -> new SchedulePageResponseDto(
                pageEntity.getTitle(),
                pageEntity.getContent(),
                commentRepository.countBySchedule_Id(pageEntity.getId()),
                pageEntity.getCreatedAt(),
                pageEntity.getModifiedAt(),
                pageEntity.getUser().getUserName()
        ));
        return dtos;
    }
}
