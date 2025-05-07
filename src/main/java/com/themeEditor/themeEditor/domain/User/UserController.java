package com.themeEditor.themeEditor.domain.User;


import com.themeEditor.themeEditor.domain.Token.JwtTokenProvider;
import com.themeEditor.themeEditor.domain.User.dto.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final JwtTokenProvider jwtProvider;

    @PostMapping("/register")
    public ResponseEntity<UserTokenResponseDTO> register(@RequestBody UserRegisterDTO request) {
        UserTokenResponseDTO tokens = userService.registerUser(request);
        return ResponseEntity.ok(tokens);
    }

    @PostMapping("/login")
    public UserTokenResponseDTO login(@RequestBody UserLoginDTO request, HttpServletRequest httpServletRequest) {
        return userService.loginUser(request, httpServletRequest);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody UserResetPasswordDTO request) {
        userService.resetPassword(request);
        return ResponseEntity.ok("비밀번호가 성공적으로 변경되었습니다.");
    }

    @PostMapping("/send-verification-email")
    public ResponseEntity<String> sendVerificationEmail(@RequestBody UserEmailDTO request) {
        userService.sendVerificationEmail(request.getEmail());
        return ResponseEntity.ok("인증 이메일이 전송되었습니다.");
    }

    @GetMapping("/verify-email")
    public ResponseEntity<String> verifyEmail(@RequestParam("token") String token) {
        try {
            boolean isVerified = userService.verifyEmail(token); // 이메일 인증 처리
            if (isVerified) {
                return ResponseEntity.ok("이메일 인증이 완료되었습니다.");
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("유효하지 않거나 만료된 인증 링크입니다.");
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("유효하지 않거나 만료된 인증 링크입니다.");
        }
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<UserTokenResponseDTO> refresh(@RequestBody UserTokenResponseDTO dto) {
        UserTokenResponseDTO tokens = userService.refreshTokens(dto.getRefreshToken());
        return ResponseEntity.ok(tokens);
    }

}