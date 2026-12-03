package schedule.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ScheduleCreateRequestDto {
    private String userName;
    private String title;
    private String content;
    private String password;
}
