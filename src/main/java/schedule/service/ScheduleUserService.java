package schedule.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import schedule.dto.*;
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

        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new IllegalArgumentException("비밀번호를 입력하세요.");
        }
        if(request.getPassword().length() < 8){
            throw new IllegalArgumentException("비밀번호는 8글자 이상입니다.");
        }
        ScheduleUserEntity scheduleUserEntity = new ScheduleUserEntity(
                request.getUserName(),
                request.getEmail(),
                request.getPassword()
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

    // 유저 정보수정
    @Transactional
    public UserUpdateResponseDto updateUser(Long userId, UserUpdateRequestDto request){
        ScheduleUserEntity users = scheduleUserRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("없는 유저 입니다."));

        users.updateUser(request.getUserName(), request.getEmail());
        return new UserUpdateResponseDto(
                users.getUserId(),
                users.getUserName(),
                users.getEmail(),
                users.getCreatedAt(),
                users.getModifiedAt()
        );
    }

    @Transactional
    public void deleteUser(Long userId){
        ScheduleUserEntity users = scheduleUserRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("없는 유저 입니다."));

        scheduleUserRepository.deleteById(userId);
    }
}
