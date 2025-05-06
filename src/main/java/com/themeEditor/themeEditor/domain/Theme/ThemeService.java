package com.themeEditor.themeEditor.domain.Theme;

import com.themeEditor.themeEditor.domain.Theme.dto.ThemeDTO;
import com.themeEditor.themeEditor.domain.ThemeStyle.ThemeStyleService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ThemeService {

    private final ThemeRepository themeRepository;
    private final ThemeStyleService themeStyleService;

    public UUID createTheme(ThemeDTO themeDTO) {
        UUID themeId = UUID.randomUUID();

        Theme theme = new Theme(
                themeId,
                UUID.randomUUID(), //userid
                themeDTO.getThemeName(),
                themeDTO.getThemeDes(),
                themeDTO.getThemeImg(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        themeRepository.save(theme);
        return themeId;
    }

    public void updateThemeInfo(ThemeDTO themeDTO) {
        Theme theme = themeRepository.findById(themeDTO.getThemeId())
                .orElseThrow(() -> new IllegalArgumentException("해당 테마가 존재하지 않습니다."));

        theme.updateInfo(
                themeDTO.getThemeName(),
                themeDTO.getThemeImg(),
                themeDTO.getThemeDes()
        );

        themeRepository.save(theme); // JPA에서는 트랜잭션 안에서 자동 반영되기도 함
    }

    // 사용자 ID로 테마 목록 조회
    public List<ThemeDTO> getUserThemes(UUID userId) {
        // 사용자 ID로 해당 사용자의 테마 목록 조회
        List<Theme> themes = themeRepository.findAllByUserId(userId);

        // Theme 엔티티를 ThemeDTO로 변환
        return themes.stream().map(theme -> new ThemeDTO(
                theme.getThemeId(),
                theme.getThemeName(),
                theme.getThemeDes(),
                theme.getThemeImg()
        )).collect(Collectors.toList());
    }
}