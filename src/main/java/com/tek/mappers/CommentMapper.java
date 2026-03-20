package com.tek.mappers;

import com.tek.dto.response.CommentResponseDto;
import com.tek.entity.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface CommentMapper {

    @Mapping(source = "user", target = "author") // We are mapping the 'user' field from the Comment entity to the 'author' field in the CommentResponseDto.
    CommentResponseDto commentToCommentResponseDto(Comment comment);

    List<CommentResponseDto> commentsToCommentResponseDtos(List<Comment> comments);
}