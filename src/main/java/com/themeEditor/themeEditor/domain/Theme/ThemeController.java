package com.themeEditor.themeEditor.domain.Theme;

import com.themeEditor.themeEditor.domain.Theme.dto.ThemeCreateDTO;
import com.themeEditor.themeEditor.domain.Theme.dto.ThemeDTO;
import com.themeEditor.themeEditor.domain.ThemeStyle.ThemeStyleService;
import com.themeEditor.themeEditor.domain.ThemeStyle.dto.ThemeStyleDTO;
import com.themeEditor.themeEditor.domain.ThemeStyle.dto.ThemeStyleResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/theme")
@RequiredArgsConstructor
public class ThemeController {

    private final ThemeService themeService;
    private final ThemeStyleService themeStyleService;

    @PostMapping("/create")
    public ResponseEntity<ThemeStyleResponseDTO> createTheme(@RequestBody ThemeDTO themeDTO) {
        // 1. 테마 저장
        UUID themeId = themeService.createTheme(themeDTO);

        // 2. 테마스타일 초기화
        themeStyleService.createDefaultStyles(themeId);

        // 3. mainviewpage1 스타일만 추려서 응답 생성
        ThemeStyleDTO styleDTO = new ThemeStyleDTO(themeId, "MainViewStyle1");
        ThemeStyleResponseDTO mainViewPageStyles = themeStyleService.getStylesByPage(styleDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(mainViewPageStyles);
    }

    // 테마 이름, 설명, 이미지 업데이트
    @PostMapping("/info")
    public ResponseEntity<Void> updateThemeInfo(@RequestBody ThemeDTO themeDTO) {
        themeService.updateThemeInfo(themeDTO);
        return ResponseEntity.ok().build(); // 반환 데이터 없음
    }

//    // 사용자의 테마 목록 조회
//    @GetMapping("/loadList")
//    public ResponseEntity<List<ThemeDTO>> loadUserThemes(@RequestHeader("Authorization") String token) {
//
//    }
}
