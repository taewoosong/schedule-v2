package schedule.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import schedule.dto.*;
import schedule.entity.Schedule;
import schedule.entity.User;
import schedule.repository.ScheduleRepository;
import schedule.repository.ScheduleUserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleUserService {
    private final ScheduleUserRepository scheduleUserRepository;
    private final ScheduleRepository scheduleRepository;


    // 유저생성
    @Transactional
    public UserCreateResponseDto createUser(UserCreateRequestDto request) {
        if(scheduleUserRepository.existsByEmail(request.getEmail())){
            throw new IllegalArgumentException("중복된 이메일입니다.");
        }
        User user = new User(
                request.getUserName(),
                request.getEmail(),
                request.getPassword()
        );
        User savedUserEntity = scheduleUserRepository.save(user);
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
        List<User> users = scheduleUserRepository.findAll();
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
        User users = scheduleUserRepository.findById(userId)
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
    public UserUpdateResponseDto updateUser(Long userId,UserUpdateRequestDto request, Long loginUserId){
        User users = scheduleUserRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("없는 유저 입니다."));
        if(scheduleUserRepository.existsByEmailAndUserIdNot(request.getEmail(), loginUserId)){
            throw new IllegalArgumentException("중복된 이메일입니다.");
        }
        if(!userId.equals(loginUserId)){
            throw new IllegalArgumentException("수정 권한이 없습니다.");
        }
        if(!request.getCurrentPassword().equals(users.getPassword())){
            throw new IllegalArgumentException("비밀번호가 틀렸습니다.");
        }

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
    public void deleteUser(Long userId, Long loginUserId){
        User users = scheduleUserRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("없는 유저 입니다."));
        if(!userId.equals(loginUserId)){
            throw new IllegalArgumentException("삭제 권한이 없습니다.");
        }
        List<Schedule> deleteUsersContent = scheduleRepository.findByUser_UserId(userId);
        scheduleRepository.deleteAll(deleteUsersContent);
        scheduleUserRepository.deleteById(userId);
    }
}
