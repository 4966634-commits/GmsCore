package com.oplus.aiunit.vision;

import android.content.res.Resources;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes2.dex */
public class zo0 {

    public static class a {
        public static zo0 a = new zo0();
    }

    public static zo0 c() {
        return a.a;
    }

    public InputStream a(Resources resources, String str) {
        try {
            String strReplace = str.replace("OutfitWatchFaceService", "WatchFaceServiceImpl");
            String strB = b();
            String str2 = d(resources, String.format(Locale.getDefault(), "%s_%s.json", strReplace, strB)) ? String.format(Locale.getDefault(), "%s/%s_%s.json", "configs", strReplace, strB) : String.format(Locale.getDefault(), "%s/%s.json", "configs", strReplace);
            f2b.g("AssetsUtil", "[getAssetsInputStream] --> open fileName " + str2);
            return resources.getAssets().open(str2);
        } catch (Exception e) {
            f2b.g("AssetsUtil", "[getAssetsInputStream] --> " + e.getMessage());
            return null;
        }
    }

    public final String b() {
        int iW = hto.k().w();
        return String.format(Locale.getDefault(), "%dx%d", Integer.valueOf(hto.k().v()), Integer.valueOf(iW));
    }

    public final boolean d(Resources resources, String str) throws IOException {
        try {
            String[] list = resources.getAssets().list("configs");
            if (list != null) {
                return Arrays.asList(list).contains(str);
            }
            hnp.b("AssetsUtil", "[isFileExists] --> getAssets() empty");
            return false;
        } catch (Exception e) {
            hnp.b("AssetsUtil", "[isFileExists] --> " + e.getMessage());
            return false;
        }
    }

    public zo0() {
    }
}
