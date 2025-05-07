package com.themeEditor.themeEditor.domain.Token;

import com.themeEditor.themeEditor.domain.User.User;
import com.themeEditor.themeEditor.domain.User.UserRepository;
import com.themeEditor.themeEditor.domain.User.dto.UserTokenResponseDTO;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;
    private final JwtTokenProvider jwtProvider;

    @Transactional
    public RefreshToken createRefreshToken(User user) {
        String token = jwtProvider.createRefreshToken(user);
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expiryDate = now.plusDays(7); // 또는 JwtProvider에서 만료일도 같이 반환하게 할 수 있음

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setTokenId(UUID.randomUUID());
        refreshToken.setUserId(user.getUserId());
        refreshToken.setToken(token);
        refreshToken.setCreateDate(now);
        refreshToken.setExpiryDate(expiryDate);

        return refreshTokenRepository.save(refreshToken);
    }

    @Transactional
    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    @Transactional
    public void deleteByUserId(UUID userId) {
        refreshTokenRepository.deleteByUserId(userId);
    }

    @Transactional
    public boolean isExpired(RefreshToken token) {
        return token.getExpiryDate().isBefore(LocalDateTime.now());
    }

    @Transactional
    public RefreshToken save(RefreshToken refreshToken) {
        return refreshTokenRepository.save(refreshToken);
    }

    public Optional<RefreshToken> findByUserId(UUID userId) {
        return refreshTokenRepository.findByUserId(userId);
    }

}
