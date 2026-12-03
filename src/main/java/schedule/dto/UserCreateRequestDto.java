package schedule.dto;

import lombok.Getter;

@Getter
public class UserCreateRequestDto {
    private String userName;
    private String email;
    //private String password; LV3 에서 구현예정
}
