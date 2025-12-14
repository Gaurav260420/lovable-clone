package com.gaurav.projects.lovableclone.mapper;

import com.gaurav.projects.lovableclone.dto.auth.SignupRequest;
import com.gaurav.projects.lovableclone.dto.auth.UserProfileResponse;
import com.gaurav.projects.lovableclone.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(SignupRequest signupRequest);
    UserProfileResponse toUserProfileResponse(User user);
}
