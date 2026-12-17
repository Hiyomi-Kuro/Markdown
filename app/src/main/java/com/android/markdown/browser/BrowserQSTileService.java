package com.android.markdown.browser;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;

public class BrowserQSTileService extends TileService {
    private static final String TILE_LABEL = "Browser";
    private static final String TILE_SUBTITLE = "Markdown Browser";

    @Override
    public void onStartListening() {
        super.onStartListening();

        Tile tile = getQsTile();
        if (tile == null) {
            return;
        }

        tile.setLabel(TILE_LABEL);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            tile.setSubtitle(TILE_SUBTITLE);
        }
        tile.setState(Tile.STATE_ACTIVE);
        tile.updateTile();
    }

    @Override
    public void onClick() {
        super.onClick();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N && isLocked()) {
            unlockAndRun(this::openBrowserHome);
            return;
        }

        openBrowserHome();
    }

    private void openBrowserHome() {
        Intent intent = new Intent();
        intent.setClassName(this, "md.obsidian.MainActivity");
        intent.putExtra("open_browser", true);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            PendingIntent pendingIntent = PendingIntent.getActivity(
                    this,
                    0,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );
            startActivityAndCollapse(pendingIntent);
            return;
        }

        startActivityAndCollapse(intent);
    }
}
