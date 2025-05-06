package com.themeEditor.themeEditor.domain.User;

import com.themeEditor.themeEditor.domain.Theme.Theme;
import com.themeEditor.themeEditor.domain.Token.JwtTokenProvider;
import com.themeEditor.themeEditor.domain.Token.RefreshToken;
import com.themeEditor.themeEditor.domain.Token.RefreshTokenService;
import com.themeEditor.themeEditor.domain.User.dto.UserLoginDTO;
import com.themeEditor.themeEditor.domain.User.dto.UserRegisterDTO;
import com.themeEditor.themeEditor.domain.User.dto.UserTokenResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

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

    // 로그인 기능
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
}