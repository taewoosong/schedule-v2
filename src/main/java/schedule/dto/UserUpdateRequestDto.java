package schedule.dto;

import lombok.Getter;

@Getter
public class UserUpdateRequestDto {
    private String userName;
    private String email;
    private String currentPassword;
}
