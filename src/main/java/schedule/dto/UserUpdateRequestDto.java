package schedule.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class UserUpdateRequestDto {
    @Pattern(regexp = ".*\\S.*", message = "공백을 입력할 수 없습니다.")
    private String userName;
    @Email(message = "이메일 형식만 입력해주세요")
    @Pattern(regexp = ".*\\S.*", message = "공백을 입력할 수 없습니다.")
    private String email;
    @Size(message = "비밀번호는 최소 8자리 이상입니다.", min = 8)
    @NotBlank(message = "공백을 입력할 수 없습니다.")
    private String currentPassword;
}
