package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.android.gms.maps.model.Tile;
import com.heytap.sports.R$raw;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class jya implements tcn {
    public static final String a = "jya";

    @Override // com.oplus.aiunit.vision.tcn
    public Tile a(int i, int i2, int i3) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(v9k.a().getResources(), ml0.o(jf8.a()) ? R$raw.sports_hide_map_night : R$raw.sports_hide_map);
        if (bitmapDecodeResource == null) {
            f2b.v(a, "LocalGoogleTileProvider getTile bitmap is null!");
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapDecodeResource.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
        return new Tile(256, 256, byteArrayOutputStream.toByteArray());
    }
}
