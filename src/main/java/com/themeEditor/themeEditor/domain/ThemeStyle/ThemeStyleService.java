package com.themeEditor.themeEditor.domain.ThemeStyle;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.themeEditor.themeEditor.domain.ThemeStyle.dto.ThemeStyleDTO;
import com.themeEditor.themeEditor.domain.ThemeStyle.dto.ThemeStyleDataDTO;
import com.themeEditor.themeEditor.domain.ThemeStyle.dto.ThemeStyleResponseDTO;
import com.themeEditor.themeEditor.domain.ThemeStyle.dto.ThemeStyleUpdateDTO;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ThemeStyleService {

    private final ThemeStyleRepository themeStyleRepository;

    private static final Map<ThemeDataName, String> defaultStyleData = new HashMap<>();


    @Transactional
    public void createDefaultStyles(UUID themeId) {
        List<ThemeStyle> defaults = ThemeStyleInitializer.initializeDefaultThemeStyles(themeId);
        themeStyleRepository.saveAll(defaults);
    }


    public ThemeStyleResponseDTO getStylesByPage(ThemeStyleDTO dto) {
        List<ThemeStyle> styleList = themeStyleRepository.findByThemeIdAndStyleType(
                dto.getThemeId(), dto.getStyleType()
        );

        ObjectMapper objectMapper = new ObjectMapper();

        List<ThemeStyleDataDTO> styleDataList = styleList.stream()
                .map(style -> new ThemeStyleDataDTO(
                        style.getThemeDataName(),
                        style.getThemeData()
                ))
                .toList();

        return new ThemeStyleResponseDTO(dto.getThemeId(), dto.getStyleType(), styleDataList);
    }



    @Transactional
    public void updateStyles(ThemeStyleUpdateDTO dto) {
        UUID themeId = dto.getThemeId();
        LocalDateTime now = LocalDateTime.now();

        // styleTypeMap이 null 또는 비어있는지 확인
        if (dto.getStyleTypeMap() == null || dto.getStyleTypeMap().isEmpty()) {
            throw new IllegalArgumentException("styleTypeMap은 null이거나 비어있을 수 없습니다.");
        }

        // styleTypeMap에 대해 처리
        for (Map.Entry<String, List<ThemeStyleDataDTO>> entry : dto.getStyleTypeMap().entrySet()) {
            String styleType = entry.getKey();
            List<ThemeStyle> existingStyles = themeStyleRepository.findByThemeIdAndStyleType(themeId, styleType);

            // 빠른 조회를 위한 맵 구성
            Map<String, ThemeStyle> styleMap = existingStyles.stream()
                    .collect(Collectors.toMap(ThemeStyle::getThemeDataName, s -> s));

            for (ThemeStyleDataDTO item : entry.getValue()) {
                ThemeStyle existing = styleMap.get(item.getThemeDataName());
                if (existing != null) {
                    // 프론트에서 전달받은 JSON 문자열을 그대로 저장
                    existing.updateThemeData(item.getThemeData());

                    // JPA가 영속성 관리 중이지만 명시적 저장 (optional)
                    themeStyleRepository.save(existing);
                }
            }
        }
    }



}
