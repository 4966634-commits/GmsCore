package com.oplus.aiunit.vision;

import android.app.WallpaperColors;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import com.oplus.materialsdk.uxcolor.color.MaterialStyle;

/* loaded from: classes4.dex */
public class kao {
    public static final int a = Color.parseColor("#808080");
    public static final int b = Color.parseColor("#FF000000");
    public static final int c = Color.parseColor("#FFFFFFFF");
    public static final int d = Color.parseColor("#FF39Bf56");
    public static final int e = Color.parseColor("#FF347CFF");
    public static final int f = Color.parseColor("#FF2144BF");

    public static boolean a(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            return false;
        }
        jao.a("UxWallpaperColors", "error: sourceBitmap is null or recycled!");
        return true;
    }

    public static ColorMasterData b(Context context, Bitmap bitmap, Boolean bool, MaterialStyle materialStyle) {
        if (a(bitmap)) {
            return null;
        }
        WallpaperColors.fromBitmap(bitmap);
        return new pab().b(context, bitmap, bool.booleanValue(), materialStyle);
    }
}
