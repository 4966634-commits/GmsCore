package com.oplus.aiunit.vision;

import android.content.res.Resources;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes2.dex */
public class cp0 {

    public static class a {
        public static cp0 a = new cp0();
    }

    public static cp0 c() {
        return a.a;
    }

    public InputStream a(Resources resources, String str, Proto.DeviceInfo deviceInfo) {
        try {
            String strB = b(deviceInfo);
            return resources.getAssets().open(d(resources, String.format(Locale.getDefault(), "%s_%s.json", str, strB)) ? String.format(Locale.getDefault(), "%s/%s_%s.json", "configs", str, strB) : String.format(Locale.getDefault(), "%s/%s.json", "configs", str));
        } catch (Exception e) {
            hnp.b("AssetsUtil", "[getAssetsInputStream] --> " + e.getMessage());
            return null;
        }
    }

    public final String b(Proto.DeviceInfo deviceInfo) {
        int screenWidth = deviceInfo.getScreenWidth();
        return String.format(Locale.getDefault(), "%dx%d", Integer.valueOf(deviceInfo.getScreenHeight()), Integer.valueOf(screenWidth));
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

    public cp0() {
    }
}
