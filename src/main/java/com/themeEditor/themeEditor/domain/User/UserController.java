package com.themeEditor.themeEditor.domain.User;


import com.themeEditor.themeEditor.domain.User.dto.UserLoginDTO;
import com.themeEditor.themeEditor.domain.User.dto.UserRegisterDTO;
import com.themeEditor.themeEditor.domain.User.dto.UserTokenResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserTokenResponseDTO> register(@RequestBody UserRegisterDTO request) {
        UserTokenResponseDTO tokens = userService.registerUser(request);
        return ResponseEntity.ok(tokens);
    }

    @PostMapping("/login")
    public UserTokenResponseDTO login(@RequestBody UserLoginDTO request, HttpServletRequest httpServletRequest) {
        return userService.loginUser(request, httpServletRequest);
    }
}