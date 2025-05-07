package com.themeEditor.themeEditor.domain.Theme;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.themeEditor.themeEditor.domain.Theme.dto.ThemeDTO;
import com.themeEditor.themeEditor.domain.ThemeStyle.ThemeStyle;
import com.themeEditor.themeEditor.domain.ThemeStyle.ThemeStyleRepository;
import com.themeEditor.themeEditor.domain.ThemeStyle.ThemeStyleService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@RequiredArgsConstructor
@Service
public class ThemeService {

    private final ThemeRepository themeRepository;
    private final ThemeStyleRepository themeStyleRepository;

    public UUID createTheme(ThemeDTO themeDTO, UUID userId) {
        UUID themeId = UUID.randomUUID();

        Theme theme = new Theme(
                themeId,
                userId,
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

    public void downloadThemeAsZip(UUID themeId, HttpServletResponse response) throws IOException {
        Theme theme = themeRepository.findById(themeId)
                .orElseThrow(() -> new IllegalArgumentException("해당 테마가 존재하지 않습니다."));

        String themeName = theme.getThemeName();
        List<ThemeStyle> styles = themeStyleRepository.findAllByThemeId(themeId);

        // 1. 병합 Map 만들기
        Map<String, ObjectNode> mergedStyles = new HashMap<>();
        ObjectMapper mapper = new ObjectMapper();

        for (ThemeStyle style : styles) {
            String selector = style.getThemeDataName().replaceAll("_", "-");

            ObjectNode styleJson = (ObjectNode) mapper.readTree(style.getThemeData());

            mergedStyles.merge(selector, styleJson, (existing, incoming) -> {
                existing.setAll(incoming);
                return existing;
            });
        }

        // 2. zip 파일 생성
        response.setContentType("application/zip");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + themeName + ".ktheme\"");

        try (ZipOutputStream zipOut = new ZipOutputStream(response.getOutputStream())) {
            // CSS 파일 만들기
            ZipEntry cssEntry = new ZipEntry("KakaoTalkTheme.css");
            zipOut.putNextEntry(cssEntry);

            StringWriter cssContent = new StringWriter();
            PrintWriter writer = new PrintWriter(cssContent);

            // 1. ManifestStyle 추가
            writer.println("ManifestStyle {");
            writer.printf("  -kakaotalk-theme-name: '%s';%n", themeName);
            writer.println("  -kakaotalk-theme-version: '11.1.0';");
            writer.println("  -kakaotalk-theme-url: 'http://www.kakao.com';");
            writer.println("  -kakaotalk-author-name: 'Kakao Corp.';");

            // 패키지 네이밍 규칙에 따라 theme-id 구성
            String themeIdString = "com.themeEditor.kakaotalktheme." + themeName.toLowerCase().replaceAll("\\s+", "");
            writer.printf("  -kakaotalk-theme-id: '%s';%n", themeIdString);
            writer.println("}");

            for (Map.Entry<String, ObjectNode> entry : mergedStyles.entrySet()) {
                writer.println(entry.getKey() + " {");
                Iterator<Map.Entry<String, JsonNode>> fields = entry.getValue().fields();
                while (fields.hasNext()) {
                    Map.Entry<String, JsonNode> field = fields.next();
                    String value = field.getValue().asText();
                    
                    if (value.matches("(?i).+\\.(png|jpe?g|gif|webp)$")) {
                        writer.printf("  %s: \"%s\";%n", field.getKey(), value);
                    } else {
                        writer.printf("  %s: %s;%n", field.getKey(), value);
                    }
                }
                writer.println("}");
            }


            writer.flush();
            zipOut.write(cssContent.toString().getBytes(StandardCharsets.UTF_8));
            zipOut.closeEntry();

            Path imageDir = Paths.get("src/main/resources/Images", themeName);
            if (Files.exists(imageDir)) {
                Files.walk(imageDir)
                        .filter(Files::isRegularFile)
                        .forEach(filePath -> {
                            try {
                                String fileName = filePath.getFileName().toString();
                                ZipEntry imageEntry = new ZipEntry("Images/" + fileName);
                                zipOut.putNextEntry(imageEntry);
                                Files.copy(filePath, zipOut);
                                zipOut.closeEntry();
                            } catch (IOException e) {
                                // 로깅 및 무시 처리
                            }
                        });

                // Images 폴더 추가 (빈 폴더라도 추가됨)
                zipOut.putNextEntry(new ZipEntry("Images/"));
                zipOut.closeEntry();
            }
        }
    }


}
