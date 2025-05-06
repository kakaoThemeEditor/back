package com.themeEditor.themeEditor.domain.Token;

import com.themeEditor.themeEditor.domain.User.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtTokenProvider jwtProvider;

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

    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    public void deleteByUserId(UUID userId) {
        refreshTokenRepository.deleteByUserId(userId);
    }

    public boolean isExpired(RefreshToken token) {
        return token.getExpiryDate().isBefore(LocalDateTime.now());
    }

    public RefreshToken save(RefreshToken refreshToken) {
        return refreshTokenRepository.save(refreshToken);
    }
}
