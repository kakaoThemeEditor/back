package com.themeEditor.themeEditor.domain.User.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class UserTokenResponseDTO {
    private  String userName;
    private final String accessToken;
    private final String refreshToken;

}