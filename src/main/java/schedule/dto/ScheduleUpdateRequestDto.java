package schedule.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class ScheduleUpdateRequestDto {
    @Pattern(regexp = ".*\\S.*", message = "공백을 입력할 수 없습니다.")
    @Size(message = "제목은 최대 10자리 입니다.", max = 10)
    private String title;
    @Pattern(regexp = ".*\\S.*", message = "공백을 입력할 수 없습니다.")
    @Size(message = "내용은 최대 100자 입니다.", max = 100)
    private String content;
    @NotBlank(message = "공백을 입력할 수 없습니다.")
    @Size(message = "비밀번호는 최소 8자리 이상입니다.", min = 8)
    private String password;
}
