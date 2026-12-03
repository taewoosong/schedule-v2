package schedule.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class UserReadResponseDto {
    private final Long userId;
    private final String userName;
    private final LocalDateTime createdAt;
    private final LocalDateTime modifiedAt;

    public UserReadResponseDto(Long userId, String userName, LocalDateTime createdAt, LocalDateTime modifiedAt) {
        this.userId = userId;
        this.userName = userName;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }
}
