package com.gauri.ridesphere.mapper;

import com.gauri.ridesphere.dto.UserResponse;
import com.gauri.ridesphere.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "role", source = "role")
    UserResponse toResponse(User user);

    // Optional: if you ever need to map from DTO → entity (e.g. partial update)
    // @Mapping(target = "password", ignore = true)  // never map password from DTO
    // User toEntity(UserUpdateRequest dto);
}