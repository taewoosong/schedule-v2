package schedule.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import schedule.config.PasswordEncoder;
import schedule.dto.LoginRequestDto;
import schedule.dto.LoginResponseDto;
import schedule.service.AuthService;
import jakarta.servlet.http.HttpSession;
import schedule.session.SessionUser;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/auth/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto request, HttpSession session){
        LoginResponseDto loginResponseDto = authService.login(request);
        SessionUser sessionUser = new SessionUser(loginResponseDto.getUserId());
        session.setAttribute("loginUser",sessionUser);
        return ResponseEntity.status(HttpStatus.OK).body(loginResponseDto);
    }
}
