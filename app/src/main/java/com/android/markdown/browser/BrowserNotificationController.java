package com.android.markdown.browser;

import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.widget.Toast;

final class BrowserNotificationController {
    private static final int REQUEST_POST_NOTIFICATIONS = 2005;
    private static final int BROWSER_SHORTCUT_NOTIFICATION_ID = 1001;
    private static final String BROWSER_SHORTCUT_CHANNEL_ID = "browser_shortcut";
    private static final String BROWSER_NOTIFICATION_OPEN_ACTION =
            "com.android.markdown.action.OPEN_BROWSER_HOME";

    private final BrowserScreen activity;
    private boolean openObsidianAfterNotificationPermissionRequest;

    BrowserNotificationController(BrowserScreen activity) {
        this.activity = activity;
    }

    boolean onRequestPermissionsResult(int requestCode, int[] grantResults) {
        if (requestCode != REQUEST_POST_NOTIFICATIONS) {
            return false;
        }
        boolean shouldOpenObsidian = openObsidianAfterNotificationPermissionRequest;
        openObsidianAfterNotificationPermissionRequest = false;
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            showBrowserNotificationShortcut();
        } else {
            showNotificationPermissionDeniedMessage();
        }
        if (shouldOpenObsidian) {
            openObsidian();
        }
        return true;
    }

    void openObsidianAndEnsureBrowserNotification() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                && activity.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            if (openObsidianAfterNotificationPermissionRequest) {
                return;
            }
            openObsidianAfterNotificationPermissionRequest = true;
            activity.requestPermissions(
                    new String[]{Manifest.permission.POST_NOTIFICATIONS},
                    REQUEST_POST_NOTIFICATIONS
            );
            return;
        }
        showBrowserNotificationShortcut();
        openObsidian();
    }

    void showBrowserNotificationShortcut() {
        NotificationManager notificationManager =
                (NotificationManager) activity.getSystemService(BrowserActivity.NOTIFICATION_SERVICE);
        if (notificationManager == null) {
            Toast.makeText(activity, "Could not show browser notification shortcut.", Toast.LENGTH_LONG).show();
            return;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    BROWSER_SHORTCUT_CHANNEL_ID,
                    "Browser shortcut",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            notificationManager.createNotificationChannel(channel);
        }
        Intent openHomeIntent = new Intent(activity, md.obsidian.MainActivity.class);
        openHomeIntent.putExtra(md.obsidian.MainActivity.EXTRA_OPEN_BROWSER, true);
        openHomeIntent.setAction(BROWSER_NOTIFICATION_OPEN_ACTION);
        openHomeIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        int pendingIntentFlags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            pendingIntentFlags |= PendingIntent.FLAG_IMMUTABLE;
        }
        PendingIntent contentIntent = PendingIntent.getActivity(
                activity,
                0,
                openHomeIntent,
                pendingIntentFlags
        );
        Notification.Builder builder = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                ? new Notification.Builder(activity, BROWSER_SHORTCUT_CHANNEL_ID)
                : new Notification.Builder(activity);
        Notification notification = builder
                .setSmallIcon(resolveNotificationIcon())
                .setContentTitle("Markdown Browser")
                .setContentText("Tap to open browser")
                .setContentIntent(contentIntent)
                .setAutoCancel(false)
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .build();
        try {
            notificationManager.notify(BROWSER_SHORTCUT_NOTIFICATION_ID, notification);
            Toast.makeText(activity, "Browser notification shortcut shown", Toast.LENGTH_SHORT).show();
        } catch (SecurityException e) {
            showNotificationPermissionDeniedMessage();
        }
    }

    private int resolveNotificationIcon() {
        int icon = activity.getApplicationInfo().icon;
        return icon != 0 ? icon : android.R.drawable.ic_menu_view;
    }

    void showNotificationPermissionDeniedMessage() {
        Toast.makeText(
                activity,
                "Browser notification entry was not enabled. You can still use the Browser Quick Settings Tile.",
                Toast.LENGTH_LONG
        ).show();
    }

    void openObsidian() {
        if (activity.openObsidianOverride != null) {
            activity.openObsidianOverride.run();
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(activity.getPackageName(), "md.obsidian.MainActivity");
        intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
        try {
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(activity, "Could not open Obsidian.", Toast.LENGTH_SHORT).show();
        } catch (RuntimeException e) {
            Toast.makeText(activity, "Could not open Obsidian.", Toast.LENGTH_SHORT).show();
        }
    }
}
