package com.ethan.rubato.auth.mapper;

import com.ethan.rubato.auth.dto.UserResponse;
import com.ethan.rubato.repertoire.entity.AppUser;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse appUserToResponse(AppUser appUser);
}
