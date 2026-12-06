package schedule.dto;

import lombok.Getter;

@Getter
public class ScheduleCreateRequestDto {
    private String title;
    private String content;
    private String password;
}
