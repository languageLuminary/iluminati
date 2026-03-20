package com.tek.dto.response;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class CommentResponseDto {
    private Long commentId;
    private String commentBody;
    private LocalDateTime createdAt;
    private SimpleUserDto author;
}