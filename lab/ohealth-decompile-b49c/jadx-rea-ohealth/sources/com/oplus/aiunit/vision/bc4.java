package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;

/* loaded from: classes2.dex */
public class bc4 {
    public static int a(u51 u51Var, String str, String str2) {
        ConfigHolder configHolderE = u51Var.e();
        if (!TextUtils.isEmpty(str2) && str2.startsWith("com.heytap.wearable.enginewf.creation.album")) {
            return 9;
        }
        if (!TextUtils.isEmpty(str2) && str2.startsWith("com.heytap.wearable.enginewf.creation.livephoto")) {
            return 10;
        }
        if (!TextUtils.isEmpty(str2) && str2.startsWith("com.heytap.wearable.enginewf.creation.template")) {
            return 12;
        }
        if (TextUtils.equals(str, configHolderE.getAlbumWfUnique())) {
            return 4;
        }
        if (TextUtils.equals(str, configHolderE.getOutfitWfUnique())) {
            return 1;
        }
        if (TextUtils.equals(str, configHolderE.getHandPaintWfUnique())) {
            return 2;
        }
        if (TextUtils.equals(str, configHolderE.getClassicWfUnique())) {
            return 5;
        }
        if (TextUtils.equals(str, configHolderE.getWallpaperWfUnique())) {
            return 3;
        }
        if (TextUtils.equals(str, configHolderE.getAodWfUnique())) {
            return 6;
        }
        if (TextUtils.equals(str, configHolderE.getOmojiWfUnique())) {
            return 7;
        }
        return TextUtils.equals(str, configHolderE.getVideoWfUnique()) ? 8 : 0;
    }

    public static int b(String str) {
        return c(str, "");
    }

    public static int c(String str, String str2) {
        ConfigHolder configHolderE = onp.l().g().e();
        if (TextUtils.equals(str, configHolderE.getAlbumWfUnique())) {
            return 4;
        }
        if (TextUtils.equals(str, configHolderE.getOutfitWfUnique())) {
            return 1;
        }
        if (TextUtils.equals(str, configHolderE.getHandPaintWfUnique())) {
            return 2;
        }
        if (!TextUtils.isEmpty(str2) && str2.startsWith("com.heytap.wearable.enginewf.creation.album")) {
            return 9;
        }
        if (TextUtils.isEmpty(str2) || !str2.startsWith("com.heytap.wearable.enginewf.creation.livephoto")) {
            return (TextUtils.isEmpty(str2) || !sz3.a.s(str2)) ? 0 : 12;
        }
        return 10;
    }

    public static String d(int i) {
        ConfigHolder configHolderF = onp.l().f();
        return i != 1 ? i != 2 ? i != 4 ? "" : configHolderF.getAlbumWfUnique() : configHolderF.getHandPaintWfUnique() : configHolderF.getOutfitWfUnique();
    }

    public static boolean e(u51 u51Var, String str) {
        return f(u51Var, str, "");
    }

    public static boolean f(u51 u51Var, String str, String str2) {
        ConfigHolder configHolderE = u51Var.e();
        if (TextUtils.equals(str, configHolderE.getAlbumWfUnique()) || TextUtils.equals(str, configHolderE.getOutfitWfUnique()) || TextUtils.equals(str, configHolderE.getHandPaintWfUnique())) {
            return true;
        }
        return !TextUtils.isEmpty(str2) && sz3.a.q(str2);
    }
}
