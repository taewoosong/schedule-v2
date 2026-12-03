package schedule.dto;

import lombok.Getter;

@Getter
public class ScheduleUpdateRequestDto {
    private String title;
    private String content;
    private String password;
}
