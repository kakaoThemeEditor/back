package com.themeEditor.themeEditor.domain.ThemeStyle;

import com.themeEditor.themeEditor.domain.ThemeStyle.dto.ThemeStyleDTO;
import com.themeEditor.themeEditor.domain.ThemeStyle.dto.ThemeStyleResponseDTO;
import com.themeEditor.themeEditor.domain.ThemeStyle.dto.ThemeStyleUpdateDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/themeStyle")
@RequiredArgsConstructor
public class ThemeStyleController {

    private final ThemeStyleService themeStyleService;

    @PostMapping("/getStyle")
    public ResponseEntity<ThemeStyleResponseDTO> getStyleTheme(@RequestBody ThemeStyleDTO dto) {
        ThemeStyleResponseDTO response = themeStyleService.getStylesByPage(dto);
        return ResponseEntity.ok(response);
    }
    @PostMapping("/update")
    public ResponseEntity<Void> updateThemeStyle(@RequestBody ThemeStyleUpdateDTO dto) {
        themeStyleService.updateStyles(dto);
        return ResponseEntity.ok().build();
    }

}
