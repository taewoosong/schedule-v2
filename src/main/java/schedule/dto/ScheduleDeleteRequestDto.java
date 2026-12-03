package schedule.dto;

import lombok.Getter;

@Getter
public class ScheduleDeleteRequestDto {
    private final String password;

    public ScheduleDeleteRequestDto(String password) {
        this.password = password;
    }
}
