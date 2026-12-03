package schedule.service;

import lombok.RequiredArgsConstructor;
import org.apache.el.stream.Stream;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import schedule.dto.*;
import schedule.entity.ScheduleEntity;
import schedule.repository.ScheduleRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;

    // 일정생성
    @Transactional
    public ScheduleCreateResponseDto createSchedule(ScheduleCreateRequestDto request) {

        ScheduleEntity scheduleEntity = new ScheduleEntity(
                request.getUserName(),
                request.getTitle(),
                request.getContent(),
                request.getPassword()
        );
        ScheduleEntity savedScheduleEntity = scheduleRepository.save(scheduleEntity);
        return  new ScheduleCreateResponseDto(
                savedScheduleEntity.getId(),
                savedScheduleEntity.getUserName(),
                savedScheduleEntity.getTitle(),
                savedScheduleEntity.getContent(),
                savedScheduleEntity.getCreatedAt(),
                savedScheduleEntity.getModifiedAt()
        );
    }

    // 전체조회
    @Transactional(readOnly = true)
    public List<ScheduleReadResponseDto> findAllSchedules() {
        List<ScheduleEntity> schedule = scheduleRepository.findAll();
        List<ScheduleReadResponseDto> dtos = schedule.stream()
                .map(scheduleEntity -> new ScheduleReadResponseDto
                        (
                        scheduleEntity.getId(),
                        scheduleEntity.getUserName(),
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
    public ScheduleReadResponseDto findScheduleById(Long id) {
        ScheduleEntity schedule = scheduleRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("없는 일정입니다."));

        return new ScheduleReadResponseDto(
                schedule.getId(),
                schedule.getUserName(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

    // 일정 수정
    @Transactional
    public ScheduleUpdateResponseDto updateSchedule(ScheduleUpdateRequestDto request, Long id) {
        ScheduleEntity schedule = scheduleRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("없는 일정입니다."));

        if(!request.getPassword().equals(schedule.getPassword())){
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        schedule.scheduleUpdate(request.getTitle(),request.getContent());
        return new ScheduleUpdateResponseDto(
                schedule.getId(),
                schedule.getUserName(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

    // 일정 삭제
    @Transactional
    public void deleteScheduleById(ScheduleDeleteRequestDto request , Long id) {
        ScheduleEntity schedule = scheduleRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("없는 일정입니다."));

        if(!request.getPassword().equals(schedule.getPassword())){
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }
        scheduleRepository.deleteById(id);
    }
}
