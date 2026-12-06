package schedule.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class ScheduleDeleteRequestDto {

    @NotBlank(message = "공백을 입력할 수 없습니다.")
    @Size(message = "비밀번호는 최소 8자리 이상입니다.", min = 8)
    private final String password;

    public ScheduleDeleteRequestDto(String password) {
        this.password = password;
    }
}
