package schedule.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import schedule.dto.*;
import schedule.exception.ServiceException;
import schedule.service.ScheduleUserService;
import schedule.session.SessionUser;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ScheduleUserController {
    private final ScheduleUserService scheduleUserService;

    @PostMapping("/users")
    public ResponseEntity<UserCreateResponseDto> userCreate(@Valid @RequestBody UserCreateRequestDto request) {
        UserCreateResponseDto userCreateResponseDto = scheduleUserService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(userCreateResponseDto);
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserReadResponseDto>> getAllUsers(@SessionAttribute(name ="loginUser",required = false) SessionUser sessionUser) {
        if(sessionUser == null){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"로그인이 필요합니다.");
        }
        List<UserReadResponseDto> userReadResponseDto = scheduleUserService.findAllUsers();
        return ResponseEntity.status(HttpStatus.OK).body(userReadResponseDto);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<UserReadResponseDto> getOneUser(@PathVariable Long userId, @SessionAttribute(name ="loginUser",required = false) SessionUser sessionUser) {
        if(sessionUser == null){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"로그인이 필요합니다.");
        }
        UserReadResponseDto userReadResponseDto = scheduleUserService.findOneUser(userId);
        return ResponseEntity.status(HttpStatus.OK).body(userReadResponseDto);
    }

    @PatchMapping("/users/{userId}")
    public ResponseEntity<UserUpdateResponseDto> updateUser(@PathVariable Long userId, @Valid @RequestBody UserUpdateRequestDto request,
                                                            @SessionAttribute(name ="loginUser",required = false) SessionUser sessionUser) {
        if(sessionUser == null){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"로그인이 필요합니다.");
        }
        UserUpdateResponseDto userUpdateResponseDto = scheduleUserService.updateUser(userId , request, sessionUser.getUserId());
        return ResponseEntity.status(HttpStatus.OK).body(userUpdateResponseDto);
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long userId, @SessionAttribute(name ="loginUser",required = false) SessionUser sessionUser) {
        if(sessionUser == null){
            throw new ServiceException(HttpStatus.UNAUTHORIZED,"로그인이 필요합니다.");
        }
        scheduleUserService.deleteUser(userId, sessionUser.getUserId());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
