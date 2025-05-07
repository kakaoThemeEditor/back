package com.themeEditor.themeEditor.domain.ThemeStyle;

import com.themeEditor.themeEditor.domain.ThemeStyle.ThemeDataName;
import com.themeEditor.themeEditor.domain.ThemeStyle.ThemeStyle;
import com.themeEditor.themeEditor.domain.ThemeStyle.ThemeStyleType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ThemeStyleInitializer {

    public static List<ThemeStyle> initializeDefaultThemeStyles(UUID themeId) {
        List<ThemeStyle> styles = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();

        // Tabbar
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.Tabbar.name(),
                ThemeDataName.TabbarStyle_Main.name(),
                """
                {
                    "-ios-background-image": "",
                     "background-color": "",
                     "-ios-friends-normal-icon-image": "",
                     "-ios-friends-selected-icon-image": "",
                     "-ios-chats-normal-icon-image": "",
                     "-ios-chats-selected-icon-image": "",
                     "-ios-shopping-normal-icon-image": "",
                     "-ios-shopping-selected-icon-image": "",
                     "-ios-more-normal-icon-image": "",
                     "-ios-more-selected-icon-image": ""
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.Tabbar.name(),
                ThemeDataName.DefaultProfileStyle.name(),
                """
                {
                    "-ios-background-image": ""
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.Tabbar.name(),
                ThemeDataName.FeatureStyle_Primary.name(),
                """
                {
                    "-ios-text-color": "#805959"
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.Tabbar.name(),
                ThemeDataName.BottomBannerStyle.name(),
                """
                {
                    "background-color": "#664142"
                }
                """,
                now,
                now
        ));

        // AddFriend - InputBarStyle_Chat
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.AddFriend.name(),
                ThemeDataName.ButtonStyle_AddFriend.name(),
                """
                {
                    "-ios-image": ""
                }
                """,
                now,
                now
        ));

        // MainViewStyle1
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MainViewStyle1.name(),
                ThemeDataName.HeaderStyle_Main.name(),
                """
                {
                    "-ios-text-color": "#664242"
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MainViewStyle1.name(),
                ThemeDataName.MainViewStyle_Primary.name(),
                """
                {
                        "-ios-paragraph-text-color": "#805959",
                        "-ios-paragraph-highlighted-text-color": "#946c6c",
                        "-ios-normal-background-color": "#f66c6c",
                        "-ios-normal-background-alpha": "0",
                        "-ios-selected-background-color": "#664242",
                        "-ios-selected-background-alpha": "0.05"
                }
                """,
                now,
                now
        ));

        // MainViewStyle2
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MainViewStyle2.name(),
                ThemeDataName.MainViewStyle_Primary.name(),
                """
                {
                    "background-color": "#ffdede",
                    "-ios-background-image": "",
                    "-ios-text-color": "#664242",
                    "-ios-highlighted-text-color": "#946c6c",
                    "-ios-description-text-color": "#805959",
                    "-ios-description-highlighted-text-color": "#946c6c"
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MainViewStyle2.name(),
                ThemeDataName.SectionTitleStyle_Main.name(),
                """
                {
                    "border-color": "#f66c6c",
                    "border-alpha": "0.09",
                    "-ios-text-color": "#f66c6c",
                    "-ios-text-alpha": "1"
                }
                """,
                now,
                now
        ));


        // MainViewStyleSecondary
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MainViewStyleSecondary.name(),
                ThemeDataName.MainViewStyle_Secondary.name(),
                """
                {
                     "background-color": "#ffe3e3"
                }
                """,
                now,
                now
        ));

        // ChatRoom - InputBarStyle_Chat
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.ChatRoom.name(),
                ThemeDataName.InputBarStyle_Chat.name(),
                """
                {
                    "background-color": "#FFFFFF",
                    "-ios-send-normal-background-color": "#ff7f7f",
                    "-ios-send-highlighted-background-color": "#f27979",
                    "-ios-send-normal-foreground-color": "#ffffff",
                    "-ios-send-highlighted-foreground-color": "#ffdede",
                    "-ios-button-normal-foreground-color": " #e86464",
                    "-ios-button-highlighted-foreground-color": "#cb6f6f",
                    "-ios-button-text-color": "#191919",
                    "-ios-button-normal-background-color": "#000000"
                }
                """,
                now,
                now
        ));

        // PassCode - PasscodeStyle
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.PassCode.name(),
                ThemeDataName.BackgroundStyle_Passcode.name(),
                """
                {
                    "background-color": "#ffdede",
                    "-ios-background-image": ""
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.PassCode.name(),
                ThemeDataName.LabelStyle_PasscodeTitle.name(),
                """
                {
                    "-ios-text-color": "#664242"
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.PassCode.name(),
                ThemeDataName.BulletStyle_Passcode.name(),
                """
                {
                        "-ios-bullet-first-image": "",
                        "-ios-bullet-second-image": "",
                        "-ios-bullet-third-image": "",
                        "-ios-bullet-fourth-image": "",
                        "-ios-bullet-selected-first-image": "",
                        "-ios-bullet-selected-second-image": "",
                        "-ios-bullet-selected-third-image": "",
                        "-ios-bullet-selected-fourth-image": "",
                        "-ios-keypad-background-color":  "#fff2f2",
                        "-ios-keypad-text-normal-color": "#664242",
                        "-ios-keypad-number-highlighted-image": ""
                }
                """,
                now,
                now
        ));


        // MessageNotificationBar
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MessageNotificationBar.name(),
                ThemeDataName.BackgroundStyle_ChatRoom.name(),
                """
                {
                    "background-color": "#ffdede",
                    "-ios-background-image": ""
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MessageNotificationBar.name(),
                ThemeDataName.BackgroundStyle_MessageNotificationBar.name(),
                """
                {
                    "background-color": "#fcc5c5"
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MessageNotificationBar.name(),
                ThemeDataName.LabelStyle_MessageNotificationBarName.name(),
                """
                {
                    "-ios-text-color": "#604242"
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MessageNotificationBar.name(),
                ThemeDataName.LabelStyle_MessageNotificationBarMessage.name(),
                """
                {
                     "-ios-text-color": "#805959"
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MessageNotificationBar.name(),
                ThemeDataName.BackgroundStyle_DirectShareBar.name(),
                """
                {
                   "background-color": "#ffffff"
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MessageNotificationBar.name(),
                ThemeDataName.LabelStyle_DirectShareBarName.name(),
                """
                {
                    "-ios-text-color": "#b35959"
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MessageNotificationBar.name(),
                ThemeDataName.LabelStyle_DirectShareBarMessage.name(),
                """
                {
                    "-ios-text-color": "#d47b82"
                }
                """,
                now,
                now
        ));

        // MessageCellStyle
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MessageCellStyle.name(),
                ThemeDataName.MessageCellStyle_Send.name(),
                """
                {
                    "-ios-background-image": "",
                    "-ios-selected-background-image": "",
                    "-ios-title-edgeinsets": "10px 11px 7px 17px",
                    "-ios-group-background-image": "",
                    "-ios-group-selected-background-image": "",
                    "-ios-group-title-edgeinsets": "10px 11px 7px 17px",
                    "-ios-text-color": "#ffffff",
                    "-ios-selected-text-color": "#ffffff",
                    "-ios-unread-text-color": "#ff7f7f"
                }
                """,
                now,
                now
        ));
        styles.add(new ThemeStyle(
                UUID.randomUUID(),
                themeId,
                ThemeStyleType.MessageCellStyle.name(),
                ThemeDataName.MessageCellStyle_Receive.name(),
                """
                {
                    "-ios-background-image": "",
                    "-ios-selected-background-image": "",
                    "-ios-title-edgeinsets": "10px 17px 7px 11px",
                    "-ios-group-background-image": "",
                    "-ios-group-selected-background-image": "",
                    "-ios-group-title-edgeinsets": "10px 17px 7px 11px",
                    "-ios-text-color":  "#4d4d4d",
                    "-ios-selected-text-color": "#4d4d4d",
                    "-ios-unread-text-color": "#ff7f7f"
                }
                """,
                now,
                now
        ));
        return styles;
    }
}