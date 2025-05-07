package com.themeEditor.themeEditor.domain.Theme;

import com.themeEditor.themeEditor.domain.Theme.dto.ThemeCreateDTO;
import com.themeEditor.themeEditor.domain.Theme.dto.ThemeDTO;
import com.themeEditor.themeEditor.domain.Theme.dto.ThemeDownloadDTO;
import com.themeEditor.themeEditor.domain.ThemeStyle.ThemeStyleService;
import com.themeEditor.themeEditor.domain.ThemeStyle.dto.ThemeStyleDTO;
import com.themeEditor.themeEditor.domain.ThemeStyle.dto.ThemeStyleResponseDTO;
import com.themeEditor.themeEditor.domain.Token.JwtTokenProvider;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/theme")
@RequiredArgsConstructor
public class ThemeController {

    private final ThemeService themeService;
    private final ThemeStyleService themeStyleService;
    private final JwtTokenProvider jwtProvider;

    @PostMapping("/create")
    public ResponseEntity<ThemeStyleResponseDTO> createTheme(@RequestBody ThemeDTO themeDTO, @RequestHeader("Authorization") String token) {
         // 'Authorization' 헤더에서 "Bearer" 부분을 제외한 토큰 추출
         if (token == null || !token.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
        String jwtToken = token.substring(7); // "Bearer " 부분 제거

        // 토큰 검증
        if (!jwtProvider.validateToken(jwtToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        // JWT 토큰에서 사용자 ID 추출
        UUID userId = jwtProvider.getUserIdFromToken(jwtToken);

        // 1. 테마 저장
        UUID themeId = themeService.createTheme(themeDTO, userId);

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

    @GetMapping("/loadList")
    public ResponseEntity<List<ThemeDTO>> loadUserThemes(@RequestHeader("Authorization") String token) {
        // 'Authorization' 헤더에서 "Bearer" 부분을 제외한 토큰 추출
        if (token == null || !token.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
        String jwtToken = token.substring(7); // "Bearer " 부분 제거

        // 토큰 검증
        if (!jwtProvider.validateToken(jwtToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        // JWT 토큰에서 사용자 ID 추출
        UUID userId = jwtProvider.getUserIdFromToken(jwtToken);

        // 사용자 ID로 테마 목록 조회
        List<ThemeDTO> themes = themeService.getUserThemes(userId);

        // 테마 목록 반환
        return ResponseEntity.ok(themes);
    }


    @PostMapping("/download")
    public void downloadTheme(@RequestBody ThemeDownloadDTO request, HttpServletResponse response) {
        try {
            themeService.downloadThemeAsZip(request.getThemeId(), response);
        } catch (Exception e) {
            throw new RuntimeException("테마 다운로드 실패", e);
        }
    }

    @PostMapping("/upload-image")
    public ResponseEntity<String> uploadThemeImage(
            @RequestParam("themeName") String themeName,
            @RequestParam("image") MultipartFile imageFile) throws IOException {

        String projectPath = System.getProperty("user.dir");  // 현재 실행 중인 프로젝트 경로
        Path imageDir = Paths.get(projectPath, "src/main/resources/Images", themeName);
        // 폴더가 존재하지 않으면 생성
        if (!Files.exists(imageDir)) {
            Files.createDirectories(imageDir);
        }


        Path imagePath = imageDir.resolve(imageFile.getOriginalFilename());

        // 동일한 이름의 파일이 이미 존재하면 저장하지 않음
        if (Files.exists(imagePath)) {
            return ResponseEntity
                    .ok("이미 동일한 이름의 이미지가 존재하여 저장하지 않았습니다.");
        }

        // 이미지 저장
        imageFile.transferTo(imagePath.toFile());

        return ResponseEntity.ok("이미지 업로드 완료");
    }

}
