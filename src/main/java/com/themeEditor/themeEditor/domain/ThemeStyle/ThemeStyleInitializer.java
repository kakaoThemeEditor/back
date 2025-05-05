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
                    "-ios-background-image": "maintabBgImage.png",
                     "background-color": "",
                     "-ios-friends-normal-icon-image": "maintabIcoFriends.png",
                     "-ios-friends-selected-icon-image": "maintabIcoFriendsSelected.png",
                     "-ios-chats-normal-icon-image": "maintabIcoChats.png",
                     "-ios-chats-selected-icon-image": "maintabIcoChatsSelected.png",
                     "-ios-openchats-normal-icon-image": "string",
                     "-ios-openchats-selected-icon-image": "string",
                     "-ios-shopping-normal-icon-image": "maintabIcoShopping.png",
                     "-ios-shopping-selected-icon-image": "maintabIcoShoppingSelected.png",
                     "-ios-more-normal-icon-image": "maintabIcoMore.png",
                     "-ios-more-selected-icon-image": "maintabIcoMoreSelected.png"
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
                    "-ios-background-image": "profileImg01.png"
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
                    "-ios-image": "findBtnAddFriend.png"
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
                    "-ios-background-image": "mainBgImage.png",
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
                    "-ios-background-image": "passcodeBgImage.png"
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
                        "-ios-bullet-first-image": "passcodeImgCode01.png",
                        "-ios-bullet-second-image": "passcodeImgCode02.png",
                        "-ios-bullet-third-image": "passcodeImgCode03.png",
                        "-ios-bullet-fourth-image": "passcodeImgCode04.png",
                        "-ios-bullet-selected-first-image": "passcodeImgCode01Selected.png",
                        "-ios-bullet-selected-second-image": "passcodeImgCode02Selected.png",
                        "-ios-bullet-selected-third-image": "passcodeImgCode03Selected.png",
                        "-ios-bullet-selected-fourth-image": "passcodeImgCode04Selected.png",
                        "-ios-keypad-background-color":  "#fff2f2",
                        "-ios-keypad-text-normal-color": "#664242",
                        "-ios-keypad-number-highlighted-image": "passcodeKeypadPressed.png"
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
                    "-ios-background-image": "chatroomBgImage.png"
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
                    "-ios-background-image": "chatroomBubbleSend01.png 17px 17px",
                    "-ios-selected-background-image": "chatroomBubbleSend01Selected.png 17px 17px",
                    "-ios-title-edgeinsets": "10px 11px 7px 17px",
                    "-ios-group-background-image": "chatroomBubbleSend01Selected.png 17px 17px",
                    "-ios-group-selected-background-image": "chatroomBubbleSend02Selected.png 17px 17px",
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
                    "-ios-background-image": "chatroomBubbleReceive01.png 22px 17px",
                    "-ios-selected-background-image": "chatroomBubbleReceive01Selected.png 22px 17px",
                    "-ios-title-edgeinsets": "10px 17px 7px 11px",
                    "-ios-group-background-image": "chatroomBubbleReceive02.png 22px 17px",
                    "-ios-group-selected-background-image": "chatroomBubbleReceive02Selected.png 22px 17px",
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