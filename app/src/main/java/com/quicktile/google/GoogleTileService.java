
package com.quicktile.google;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;

public class GoogleTileService extends TileService {

    @Override
    public void onClick() {
        super.onClick();

        // Open Google app's search interface
        Intent intent = new Intent(Intent.ACTION_WEB_SEARCH);

        intent.setPackage(
            "com.google.android.googlequicksearchbox"
        );

        // Request an empty search so the user can start typing
        intent.putExtra("query", "");
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

        if (intent.resolveActivity(getPackageManager()) == null) {
            return;
        }

        if (Build.VERSION.SDK_INT >= 34) {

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

        // Reset Quick Settings tile
        Tile tile = getQsTile();

        if (tile != null) {
            tile.setState(Tile.STATE_INACTIVE);
            tile.updateTile();
        }
    }
}
