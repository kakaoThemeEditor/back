package com.themeEditor.themeEditor.domain.User.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResetPasswordDTO {
    private String email;
    private String password;
}
