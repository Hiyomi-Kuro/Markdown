package com.android.markdown.browser;

import android.app.AlertDialog;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

final class BrowserActionsController {
    private final BrowserScreen activity;

    BrowserActionsController(BrowserScreen activity) {
        this.activity = activity;
    }

    void show() {
        if (activity.browserActionsDialog != null && activity.browserActionsDialog.isShowing()) {
            return;
        }

        ScrollView scrollView = new ScrollView(activity);
        scrollView.setFillViewport(true);
        LinearLayout content = new LinearLayout(activity);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(activity.dp(12), activity.dp(4), activity.dp(12), activity.dp(20));
        scrollView.addView(content, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        content.addView(activity.createSectionTitle(
                activity.uiText("常用", "Quick actions"), 0));
        TextView homeRow = activity.addBrowserActionRow(
                content,
                activity.isChineseUi() ? "首页" : "Home",
                BrowserActivity.ICON_HOME,
                activity::showMarkdownWorkspace
        );
        homeRow.setContentDescription("Home");
        addPageSection(content);
        addTabsSection(content);

        activity.browserActionsPanelRoot = activity.createPanelRoot(
                activity.uiText("浏览器操作", "Browser actions"), scrollView, activity::dismissBrowserActions);
        activity.browserActionsDialog = new AlertDialog.Builder(activity)
                .setView(activity.browserActionsPanelRoot)
                .create();
        activity.browserActionsDialog.setOnDismissListener(dialog -> {
            activity.browserActionsDialog = null;
            activity.browserActionsPanelRoot = null;
            activity.tabsButton = null;
        });
        activity.browserActionsDialog.show();
        activity.applyBrowserActionsTheme();
    }

    private void addPageSection(LinearLayout root) {
        root.addView(activity.createSectionTitle(activity.uiText("页面", "Page"), activity.dp(12)));
        activity.addBrowserActionRow(root, activity.uiText("复制标题", "Copy title"),
                BrowserActivity.ICON_COPY, activity::copyCurrentTitle);
        activity.addBrowserActionRow(root, activity.uiText("复制标题 + URL", "Copy title + URL"),
                BrowserActivity.ICON_LINK, activity::copyCurrentTitleAndUrl);
        activity.addBrowserActionRow(root, activity.uiText("分享标题 + URL", "Share title + URL"),
                BrowserActivity.ICON_SHARE, activity::shareCurrentTitleAndUrl);
        activity.addBrowserActionRow(root, activity.uiText("将链接保存为笔记", "Save link as note"),
                BrowserActivity.ICON_BOOKMARK, activity::saveCurrentLinkAsMarkdownNote);
        activity.addBrowserActionRow(root, activity.uiText("将选中文本保存为笔记", "Save selected text as note"),
                BrowserActivity.ICON_SELECT, activity::saveSelectedTextAsMarkdownNote);
        activity.addBrowserActionRow(root, activity.uiText("将页面摘要保存为笔记", "Save page excerpt as note"),
                BrowserActivity.ICON_PAGE, activity::savePageExcerptAsMarkdownNote);
        activity.addBrowserActionRow(root, activity.uiText("将可读文本保存为笔记", "Save readable text clip as note"),
                BrowserActivity.ICON_TEXT, activity::saveReadableTextClipAsMarkdownNote);
        activity.addBrowserActionRow(root, activity.uiText("页面信息", "Page info"),
                BrowserActivity.ICON_INFO, activity::showPageInfo);
        activity.addBrowserActionRow(root, activity.uiText("添加书签", "Add bookmark"),
                BrowserActivity.ICON_BOOKMARK, activity::addCurrentBookmark);
        activity.addBrowserActionRow(root, activity.uiText("复制链接", "Copy link"),
                BrowserActivity.ICON_LINK, activity::copyCurrentUrl);
        activity.addBrowserActionRow(root, activity.uiText("分享", "Share"),
                BrowserActivity.ICON_SHARE, activity::shareCurrentUrl);
        activity.addBrowserActionRow(root, activity.uiText("在外部打开", "Open externally"),
                BrowserActivity.ICON_EXTERNAL, activity::openCurrentUrlExternally);
    }

    private void addTabsSection(LinearLayout root) {
        root.addView(activity.createSectionTitle(activity.uiText("标签页", "Tabs"), activity.dp(20)));
        activity.tabsButton = activity.addBrowserActionRow(root,
                activity.uiText("管理标签页 (", "Manage tabs (")
                        + Math.max(1, activity.tabs.size()) + ")",
                BrowserActivity.ICON_TABS, activity::showTabsDialog);
        activity.addBrowserActionRow(root, activity.uiText("新建标签页", "New tab"),
                BrowserActivity.ICON_ADD, activity::openNewTab);
        activity.addBrowserActionRow(root, activity.uiText("关闭当前标签页", "Close current tab"),
                BrowserActivity.ICON_CLOSE, () -> activity.closeTabAt(activity.activeTabIndex));
    }
}
