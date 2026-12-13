
package com.quicktile.google;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;

public class GoogleTileService extends TileService {

    private static final String GOOGLE_PACKAGE =
            "com.google.android.googlequicksearchbox";

    @Override
    public void onClick() {
        super.onClick();

        // Get the launch intent for the Google app
        Intent intent = getPackageManager()
                .getLaunchIntentForPackage(GOOGLE_PACKAGE);

        // Launch Google if installed
        if (intent != null) {

            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {

                PendingIntent pendingIntent = PendingIntent.getActivity(
                        this,
                        0,
                        intent,
                        PendingIntent.FLAG_UPDATE_CURRENT |
                        PendingIntent.FLAG_IMMUTABLE
                );

                startActivityAndCollapse(pendingIntent);

            } else {
                startActivityAndCollapse(intent);
            }
        }

        // Reset tile state
        Tile tile = getQsTile();

        if (tile != null) {
            tile.setState(Tile.STATE_INACTIVE);
            tile.updateTile();
        }
    }
}
