package schedule.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class UserCreateResponseDto {
    private final Long userId;
    private final String userName;
    private final String email;
    //private final String userPassword; LV3 에서 구현예정
    private final LocalDateTime createdAt;
    private final LocalDateTime modifiedAt;

    public UserCreateResponseDto(Long userId, String userName, String email, LocalDateTime createdAt, LocalDateTime modifiedAt) {
        this.userId = userId;
        this.userName = userName;
        this.email = email;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }
}
