package com.tek.mappers;

import com.tek.dto.response.SimpleUserDto;
import com.tek.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    SimpleUserDto userToSimpleUserDto(User user);
}