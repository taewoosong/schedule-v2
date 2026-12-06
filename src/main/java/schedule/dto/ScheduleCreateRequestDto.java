package schedule.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class ScheduleCreateRequestDto {
    @Size(message = "제목은 최대 10자리 입니다.", max = 10)
    @NotBlank(message = "공백을 입력할 수 없습니다.")
    private String title;
    @Size(message = "내용은 최대 100자 입니다.", max = 100)
    @NotBlank(message = "공백을 입력할 수 없습니다.")
    private String content;
    @Size(message = "비밀번호는 최소 8자리 이상입니다.", min = 8)
    @NotBlank(message = "공백을 입력할 수 없습니다.")
    private String password;
}
