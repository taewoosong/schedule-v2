package schedule.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class CommentCreateRequestDto {
    @Size(message = "내용은 최대 100자 입니다.", max = 50)
    @NotBlank(message = "공백을 입력할 수 없습니다.")
    private String comment;
}
