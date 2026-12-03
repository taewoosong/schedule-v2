package schedule.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import schedule.dto.UserCreateRequestDto;
import schedule.dto.UserCreateResponseDto;
import schedule.dto.UserReadResponseDto;
import schedule.service.ScheduleUserService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ScheduleUserController {
    private final ScheduleUserService scheduleUserService;

    @PostMapping("/users")
    public ResponseEntity<UserCreateResponseDto> userCreate(@RequestBody UserCreateRequestDto request) {
        UserCreateResponseDto userCreateResponseDto = scheduleUserService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(userCreateResponseDto);
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserReadResponseDto>> getAllUsers() {
        List<UserReadResponseDto> userReadResponseDto = scheduleUserService.findAllUsers();
        return ResponseEntity.status(HttpStatus.OK).body(userReadResponseDto);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<UserReadResponseDto> getOneUser(@PathVariable Long userId) {
        UserReadResponseDto userReadResponseDto = scheduleUserService.findOneUser(userId);
        return ResponseEntity.status(HttpStatus.OK).body(userReadResponseDto);
    }
}
