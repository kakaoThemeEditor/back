package com.themeEditor.themeEditor.domain.User;

import com.themeEditor.themeEditor.domain.Theme.Theme;
import com.themeEditor.themeEditor.domain.Token.JwtTokenProvider;
import com.themeEditor.themeEditor.domain.Token.RefreshToken;
import com.themeEditor.themeEditor.domain.Token.RefreshTokenService;
import com.themeEditor.themeEditor.domain.User.dto.UserLoginDTO;
import com.themeEditor.themeEditor.domain.User.dto.UserRegisterDTO;
import com.themeEditor.themeEditor.domain.User.dto.UserResetPasswordDTO;
import com.themeEditor.themeEditor.domain.User.dto.UserTokenResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtProvider;
    private final RefreshTokenService refreshTokenService;
    private final EmailSenderService emailSenderService;

    @Transactional
    public UserTokenResponseDTO registerUser(UserRegisterDTO request) {
        // 이메일 중복 체크
        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            throw new IllegalArgumentException("이미 존재하는 이메일입니다.");
        }

        // 비밀번호 암호화
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        // User 엔티티 생성
        UUID userId = UUID.randomUUID();

        User user = new User();
        user.setUserId(userId);
        user.setEmail(request.getEmail());
        user.setPassword(encodedPassword);
        user.setName(request.getName());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        // 유저 저장
        userRepository.save(user);

        String accessToken = jwtProvider.createAccessToken(user);
        String refreshTokenStr = jwtProvider.createRefreshToken(user);

        // RefreshToken DB 저장
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setTokenId(UUID.randomUUID());
        refreshToken.setUserId(user.getUserId());
        refreshToken.setToken(refreshTokenStr);
        refreshToken.setCreateDate(LocalDateTime.now());
        refreshToken.setExpiryDate(jwtProvider.getRefreshTokenExpiryDate());
        refreshTokenService.save(refreshToken);

        return new UserTokenResponseDTO(user.getName(), accessToken, refreshTokenStr);
    }

    @Transactional
    public UserTokenResponseDTO loginUser(UserLoginDTO request, HttpServletRequest httpServletRequest) {
        // 헤더에서 access token 추출
        String accessToken = jwtProvider.resolveToken(httpServletRequest);

        if (accessToken != null && jwtProvider.validateToken(accessToken)) {
            // 토큰이 유효하면, 추가적인 인증 없이 로그인 유지
            return new UserTokenResponseDTO("로그인 상태 유지", accessToken, null);
        }

        // 이메일로 사용자 찾기
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());
        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("이메일 또는 비밀번호가 잘못되었습니다.");
        }

        User user = userOptional.get();

        // 비밀번호 확인
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("이메일 또는 비밀번호가 잘못되었습니다.");
        }

        // 새로운 토큰 발급
        String newAccessToken = jwtProvider.createAccessToken(user);
        String refreshTokenStr = jwtProvider.createRefreshToken(user);

        // 기존 리프레시 토큰 삭제 후 새 토큰 저장
        refreshTokenService.deleteByUserId(user.getUserId());
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setTokenId(UUID.randomUUID());
        refreshToken.setUserId(user.getUserId());
        refreshToken.setToken(refreshTokenStr);
        refreshToken.setCreateDate(LocalDateTime.now());
        refreshToken.setExpiryDate(jwtProvider.getRefreshTokenExpiryDate());
        refreshTokenService.save(refreshToken);

        // 응답
        return new UserTokenResponseDTO(user.getName(), newAccessToken, refreshTokenStr);
    }

    @Transactional
    public void resetPassword(UserResetPasswordDTO request) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());
        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("존재하지 않는 이메일입니다.");
        }

        User user = userOptional.get();
        String encodedPassword = passwordEncoder.encode(request.getPassword());
        user.setPassword(encodedPassword);
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);
    }

    @Transactional
    public void sendVerificationEmail(String email) {
        String token = jwtProvider.createEmailVerificationToken(email);
        String verificationLink = "http://localhost:8080/auth/verify-email?token=" + token;

        emailSenderService.sendEmail(
                email,
                "이메일 인증",
                "다음 링크를 클릭하여 인증을 완료해주세요:\n" + verificationLink
        );
    }

    @Transactional
    public boolean verifyEmail(String token) {
        // 토큰 유효성 검증
        if (!jwtProvider.validateEmailVerificationToken(token)) {
            throw new IllegalArgumentException("유효하지 않거나 만료된 토큰입니다.");
        }

        // 토큰에서 이메일 추출
        String email = jwtProvider.getEmailFromVerificationToken(token);

        // 이메일 인증 상태 변경 없이 인증만 완료
        return true; // 인증이 완료되었음을 나타냄
    }

    @Transactional
    public UserTokenResponseDTO refreshTokens(String refreshToken) {
        // 1. 토큰 유효성 검증
        if (!jwtProvider.validateToken(refreshToken)) {
            throw new RuntimeException("유효하지 않은 리프레시 토큰입니다.");
        }

        // 2. 사용자 ID 추출
        UUID userId = jwtProvider.getUserIdFromToken(refreshToken);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException("사용자를 찾을 수 없습니다."));

        // 3. DB에서 저장된 리프레시 토큰 가져오기
        RefreshToken savedToken = refreshTokenService.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("저장된 리프레시 토큰이 없습니다."));

        // 4. 전달받은 토큰과 비교
        if (!refreshToken.equals(savedToken.getToken())) {
            throw new RuntimeException("저장된 리프레시 토큰과 일치하지 않습니다.");
        }

        // 5. 새 토큰 발급
        String newAccessToken = jwtProvider.createAccessToken(user);
        String newRefreshToken = jwtProvider.createRefreshToken(user);

        // 6. 리프레시 토큰 갱신
        savedToken.setToken(newRefreshToken);
        savedToken.setCreateDate(LocalDateTime.now());
        savedToken.setExpiryDate(jwtProvider.getRefreshTokenExpiryDate());
        refreshTokenService.save(savedToken);

        return new UserTokenResponseDTO(user.getName(), newAccessToken, newRefreshToken);
    }
}