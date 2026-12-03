package schedule.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ScheduleCreateRequestDto {
    private Long userId;
    private String title;
    private String content;
    private String password;
}
