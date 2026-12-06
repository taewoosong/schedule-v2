package schedule.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import schedule.dto.LoginRequestDto;
import schedule.dto.LoginResponseDto;
import schedule.entity.User;
import schedule.repository.ScheduleUserRepository;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final ScheduleUserRepository scheduleUserRepository;

    public LoginResponseDto login(LoginRequestDto request){
        User users = scheduleUserRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("이메일 또는 비밀번호가 올바르지 않습니다."));

        if(users.getPassword() == null || !users.getPassword().equals(request.getPassword())){
            throw new IllegalArgumentException("이메일 또는 비밀번호가 올바르지 않습니다.");
        }

        return new LoginResponseDto(
                users.getUserId(),
                users.getUserName()
        );
    }
}
