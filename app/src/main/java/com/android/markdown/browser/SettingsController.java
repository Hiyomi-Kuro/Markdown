package com.android.markdown.browser;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

final class SettingsController {
    private final BrowserScreen activity;

    SettingsController(BrowserScreen activity) {
        this.activity = activity;
    }

    void show() {
        if (activity.settingsDialog != null && activity.settingsDialog.isShowing()) {
            return;
        }

        activity.settingsContentView = new ScrollView(activity);
        activity.settingsContentView.setFillViewport(true);
        LinearLayout content = new LinearLayout(activity);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(0, activity.dp(4), 0, activity.dp(16));
        activity.settingsContentView.addView(content, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        addAppearanceSection(content);
        addUserAgentSection(content);
        addDefaultBrowserSection(content);
        addLanguageSection(content);
        addPrivacySection(content);
        activity.bookmarksList = activity.addListSection(
                content, activity.uiText("书签", "Bookmarks"), activity.dp(26));
        activity.historyList = activity.addListSection(
                content, activity.uiText("最近历史记录", "Recent history"), activity.dp(24));
        activity.refreshBrowserLists();

        activity.settingsPanelRoot = activity.createPanelRoot(
                activity.uiText("设置", "Settings"), activity.settingsContentView, activity::dismissSettings);
        activity.settingsDialog = new AlertDialog.Builder(activity)
                .setView(activity.settingsPanelRoot)
                .create();
        activity.settingsDialog.setOnDismissListener(dialog -> clearViewState());
        activity.settingsDialog.show();
        activity.applySettingsTheme();
    }

    private void clearViewState() {
        activity.settingsDialog = null;
        activity.settingsContentView = null;
        activity.settingsPanelRoot = null;
        activity.bookmarksList = null;
        activity.historyList = null;
        activity.recordHistorySwitch = null;
        activity.restoreTabsSwitch = null;
        activity.resumeTabsButton = null;
        activity.resumeTabsStatusView = null;
        activity.themeModeGroup = null;
        activity.appThemeButton = null;
        activity.systemThemeButton = null;
        activity.lightThemeButton = null;
        activity.darkThemeButton = null;
        activity.userAgentModeGroup = null;
        activity.mobileUserAgentButton = null;
        activity.desktopUserAgentButton = null;
        activity.defaultBrowserStatusView = null;
        activity.setDefaultBrowserButton = null;
    }

    private void addAppearanceSection(LinearLayout root) {
        TextView title = activity.createSectionTitle(activity.uiText("外观", "Appearance"), 0);
        root.addView(title, title.getLayoutParams());

        activity.themeModeGroup = new RadioGroup(activity);
        activity.themeModeGroup.setOrientation(RadioGroup.VERTICAL);
        activity.appThemeButton = createRadioButton(activity.uiText(
                "跟随应用", "Follow app"));
        activity.systemThemeButton = createRadioButton(activity.uiText("跟随系统", "Follow system"));
        activity.lightThemeButton = createRadioButton(activity.uiText("浅色", "Light"));
        activity.darkThemeButton = createRadioButton(activity.uiText("深色", "Dark"));
        activity.themeModeGroup.addView(activity.appThemeButton);
        activity.themeModeGroup.addView(activity.systemThemeButton);
        activity.themeModeGroup.addView(activity.lightThemeButton);
        activity.themeModeGroup.addView(activity.darkThemeButton);
        root.addView(activity.themeModeGroup, buttonParams(activity.dp(8)));

        TextView themeHint = new TextView(activity);
        themeHint.setText(activity.uiText(
                "跟随应用会使用笔记工作区当前的主题；独立打开浏览器时使用上次同步的主题。",
                "Follow app uses the note workspace theme; a standalone browser uses the last synced theme."));
        themeHint.setTextSize(12);
        themeHint.setTag(BrowserActivity.TAG_MUTED_TEXT);
        LinearLayout.LayoutParams themeHintParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        themeHintParams.topMargin = activity.dp(4);
        root.addView(themeHint, themeHintParams);

        activity.syncThemeSelection();
        activity.themeModeGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (activity.updatingThemeSelection) {
                return;
            }
            String selectedMode = BrowserActivity.THEME_APP;
            if (checkedId == activity.systemThemeButton.getId()) {
                selectedMode = BrowserActivity.THEME_SYSTEM;
            } else if (checkedId == activity.lightThemeButton.getId()) {
                selectedMode = BrowserActivity.THEME_LIGHT;
            } else if (checkedId == activity.darkThemeButton.getId()) {
                selectedMode = BrowserActivity.THEME_DARK;
            }
            activity.getSharedPreferences(BrowserActivity.UI_PREFS_NAME, Context.MODE_PRIVATE)
                    .edit()
                    .putString(BrowserActivity.KEY_THEME_MODE, selectedMode)
                    .apply();
            boolean dark = activity.shouldUseDarkTheme();
            activity.appliedDarkTheme = dark;
            activity.applyBrowserTheme();
            activity.applySettingsTheme();
        });
    }

    private void addUserAgentSection(LinearLayout root) {
        root.addView(activity.createSectionTitle(
                activity.isChineseUi() ? "网页" : "Web pages", activity.dp(24)));
        TextView label = new TextView(activity);
        label.setText(activity.isChineseUi() ? "用户代理" : "User agent");
        label.setTextSize(15);
        label.setTypeface(Typeface.DEFAULT_BOLD);
        label.setTag(BrowserActivity.TAG_MUTED_TEXT);
        root.addView(label, buttonParams(activity.dp(8)));

        activity.userAgentModeGroup = new RadioGroup(activity);
        activity.userAgentModeGroup.setOrientation(RadioGroup.VERTICAL);
        activity.mobileUserAgentButton = createRadioButton(
                activity.uiText("移动版 (Android)", "Mobile (Android)"));
        activity.desktopUserAgentButton = createRadioButton(
                activity.uiText("桌面版 (Chrome)", "Desktop (Chrome)"));
        activity.userAgentModeGroup.addView(activity.mobileUserAgentButton);
        activity.userAgentModeGroup.addView(activity.desktopUserAgentButton);
        root.addView(activity.userAgentModeGroup, buttonParams(activity.dp(4)));
        activity.syncUserAgentSelection();
        activity.userAgentModeGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (activity.updatingUserAgentSelection) return;
            String selected = checkedId == activity.desktopUserAgentButton.getId()
                    ? BrowserActivity.UA_MODE_DESKTOP : BrowserActivity.UA_MODE_MOBILE;
            activity.requestUserAgentModeChange(selected);
        });
    }

    private void addDefaultBrowserSection(LinearLayout root) {
        root.addView(activity.createSectionTitle(
                activity.isChineseUi() ? "默认浏览器" : "Default browser", activity.dp(24)));
        activity.defaultBrowserStatusView = new TextView(activity);
        activity.defaultBrowserStatusView.setTextSize(15);
        activity.defaultBrowserStatusView.setTag(BrowserActivity.TAG_MUTED_TEXT);
        root.addView(activity.defaultBrowserStatusView, buttonParams(activity.dp(8)));
        activity.setDefaultBrowserButton = createButton(
                activity.isChineseUi() ? "设为默认浏览器" : "Set as default browser");
        activity.setDefaultBrowserButton.setContentDescription(activity.isChineseUi()
                ? "打开 Android 系统界面以设置默认浏览器"
                : "Open Android system UI to set the default browser");
        activity.setDefaultBrowserButton.setOnClickListener(v -> activity.requestDefaultBrowserRole());
        root.addView(activity.setDefaultBrowserButton, buttonParams(activity.dp(8)));
        activity.refreshDefaultBrowserStatus();
    }

    private void addLanguageSection(LinearLayout root) {
        root.addView(activity.createSectionTitle(
                activity.isChineseUi() ? "语言" : "Language", activity.dp(24)));

        RadioGroup languageGroup = new RadioGroup(activity);
        languageGroup.setOrientation(RadioGroup.VERTICAL);
        RadioButton chineseButton = createRadioButton("简体中文");
        RadioButton englishButton = createRadioButton("English");
        languageGroup.addView(chineseButton);
        languageGroup.addView(englishButton);
        root.addView(languageGroup, buttonParams(activity.dp(8)));
        languageGroup.check(activity.isChineseUi() ? chineseButton.getId() : englishButton.getId());
        languageGroup.setOnCheckedChangeListener((group, checkedId) -> {
            String selected = checkedId == englishButton.getId()
                    ? BrowserActivity.UI_LANGUAGE_EN : BrowserActivity.UI_LANGUAGE_ZH_CN;
            if (selected.equals(activity.getUiLanguage())) {
                return;
            }
            activity.getSharedPreferences(BrowserActivity.UI_PREFS_NAME, Context.MODE_PRIVATE)
                    .edit()
                    .putString(BrowserActivity.KEY_UI_LANGUAGE, selected)
                    .apply();
            Toast.makeText(activity,
                    BrowserActivity.UI_LANGUAGE_ZH_CN.equals(selected)
                            ? "语言已切换为简体中文"
                            : "Language changed to English",
                    Toast.LENGTH_SHORT).show();
        });
    }

    private void addPrivacySection(LinearLayout root) {
        root.addView(activity.createSectionTitle(
                activity.uiText("隐私 / 数据", "Privacy / Data"), activity.dp(26)));

        addButton(root, activity.uiText("清除历史记录", "Clear history"), activity::confirmClearHistory, true);
        addButton(root, activity.uiText("清除最近历史记录", "Clear recent history"),
                activity::showClearRecentHistoryOptions, true);
        addButton(root, activity.uiText("清除书签", "Clear bookmarks"), activity::confirmClearBookmarks, true);
        addButton(root, activity.uiText("导出书签 JSON", "Export bookmarks JSON"), activity::confirmExportBookmarks);
        addButton(root, activity.uiText("导出书签 HTML", "Export bookmarks HTML"),
                activity::confirmExportBookmarksHtml);
        addButton(root, activity.uiText("导入书签 JSON", "Import bookmarks JSON"),
                activity::startBookmarkImportDocument);
        addButton(root, activity.uiText("导入书签 HTML", "Import bookmarks HTML"),
                activity::startBookmarkHtmlImportDocument);

        root.addView(activity.createSectionTitle(activity.uiText("浏览", "Browsing"), activity.dp(24)));
        activity.recordHistorySwitch = activity.createPanelSwitch();
        activity.recordHistorySwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            boolean previous = !isChecked;
            if (!BrowserStore.setHistoryRecordingEnabled(activity, isChecked)) {
                Toast.makeText(activity, "Could not save history setting.", Toast.LENGTH_LONG).show();
                activity.setRecordHistorySwitchChecked(previous);
                return;
            }
            if (!isChecked) {
                BrowserStore.setRestoreTabsEnabled(activity, false);
            }
            activity.updateRecordHistorySwitchText(isChecked);
            activity.updateRestoreTabsSwitch();
            activity.updateResumeTabsEntry();
        });
        activity.updateRecordHistorySwitch();
        root.addView(activity.recordHistorySwitch, buttonParams(activity.dp(10)));

        activity.restoreTabsSwitch = activity.createPanelSwitch();
        activity.restoreTabsSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            boolean previous = !isChecked;
            if (isChecked && !BrowserStore.isHistoryRecordingEnabled(activity)) {
                Toast.makeText(activity, "Turn on Record history before restoring tabs.", Toast.LENGTH_SHORT).show();
                activity.setRestoreTabsSwitchChecked(false);
                return;
            }
            if (!BrowserStore.setRestoreTabsEnabled(activity, isChecked)) {
                Toast.makeText(activity, "Could not save restore setting.", Toast.LENGTH_LONG).show();
                activity.setRestoreTabsSwitchChecked(previous);
                return;
            }
            activity.updateRestoreTabsSwitchText(isChecked);
            activity.updateResumeTabsEntry();
            if (!isChecked) {
                Toast.makeText(activity, "Previous tabs cleared.", Toast.LENGTH_SHORT).show();
            }
        });
        activity.updateRestoreTabsSwitch();
        root.addView(activity.restoreTabsSwitch, buttonParams(activity.dp(10)));

        activity.resumeTabsButton = createButton(activity.uiText("恢复上次标签页", "Resume previous tabs"));
        activity.resumeTabsButton.setOnClickListener(v -> activity.resumePreviousTabs());
        root.addView(activity.resumeTabsButton, buttonParams(activity.dp(10)));

        activity.resumeTabsStatusView = new TextView(activity);
        activity.resumeTabsStatusView.setTextSize(13);
        activity.resumeTabsStatusView.setTag(BrowserActivity.TAG_MUTED_TEXT);
        LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        statusParams.topMargin = activity.dp(4);
        root.addView(activity.resumeTabsStatusView, statusParams);
        activity.updateResumeTabsEntry();
    }

    private void addButton(LinearLayout root, String label, Runnable action) {
        addButton(root, label, action, false);
    }

    private void addButton(LinearLayout root, String label, Runnable action, boolean danger) {
        Button button = danger
                ? activity.createDangerPanelButton(label)
                : createButton(label);
        button.setOnClickListener(v -> action.run());
        root.addView(button, buttonParams(activity.dp(10)));
    }

    private RadioButton createRadioButton(String label) {
        return activity.createPanelRadioButton(label);
    }

    private Button createButton(String text) {
        Button button = activity.createPanelButton(text);
        button.setGravity(Gravity.CENTER);
        return button;
    }

    private LinearLayout.LayoutParams buttonParams(int topMargin) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = topMargin;
        return params;
    }
}
