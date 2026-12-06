package schedule.service;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import schedule.config.PasswordEncoder;
import schedule.dto.LoginRequestDto;
import schedule.dto.LoginResponseDto;
import schedule.entity.User;
import schedule.exception.ServiceException;
import schedule.repository.ScheduleUserRepository;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final ScheduleUserRepository scheduleUserRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto request){
        User users = scheduleUserRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ServiceException(HttpStatus.UNAUTHORIZED,"이메일 또는 비밀번호가 올바르지 않습니다."));

        if(users.getPassword() == null || !passwordEncoder.matches(request.getPassword(), users.getPassword())){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"이메일 또는 비밀번호가 올바르지 않습니다.");
        }

        return new LoginResponseDto(
                users.getUserId(),
                users.getUserName()
        );
    }
}
