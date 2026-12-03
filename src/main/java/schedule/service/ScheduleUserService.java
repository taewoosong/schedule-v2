package schedule.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import schedule.dto.UserCreateRequestDto;
import schedule.dto.UserCreateResponseDto;
import schedule.dto.UserReadResponseDto;
import schedule.entity.ScheduleUserEntity;
import schedule.repository.ScheduleUserRepository;

import java.awt.desktop.UserSessionEvent;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleUserService {
    private final ScheduleUserRepository scheduleUserRepository;

    // 유저생성
    @Transactional
    public UserCreateResponseDto createUser(UserCreateRequestDto request) {
        ScheduleUserEntity scheduleUserEntity = new ScheduleUserEntity(
                request.getUserName(),
                request.getEmail()
        );
        ScheduleUserEntity savedUserEntity = scheduleUserRepository.save(scheduleUserEntity);
        return new  UserCreateResponseDto(
                savedUserEntity.getUserId(),
                savedUserEntity.getUserName(),
                savedUserEntity.getEmail(),
                savedUserEntity.getCreatedAt(),
                savedUserEntity.getModifiedAt()
        );
    }

    // 유저전체조회
    @Transactional(readOnly = true)
    public List<UserReadResponseDto> findAllUsers(){
        List<ScheduleUserEntity> users = scheduleUserRepository.findAll();
        List<UserReadResponseDto> dtos = users.stream()
                .map(user -> new UserReadResponseDto(
                        user.getUserId(),
                        user.getUserName(),
                        user.getCreatedAt(),
                        user.getModifiedAt()
                )).toList();
        return dtos;
    }

    // 유저단건조회
    @Transactional(readOnly = true)
    public UserReadResponseDto findOneUser(Long userId){
        ScheduleUserEntity users = scheduleUserRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("없는 유저입니다."));

        UserReadResponseDto dto = new UserReadResponseDto(
                users.getUserId(),
                users.getUserName(),
                users.getCreatedAt(),
                users.getModifiedAt()
        );
        return dto;
    }
}
