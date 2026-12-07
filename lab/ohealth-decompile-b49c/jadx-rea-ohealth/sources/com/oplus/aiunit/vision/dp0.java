package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.wearable.support.watchface.common.log.SdkDebugLog;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes7.dex */
public class dp0 {
    public String a;

    public static class b {
        public static dp0 a = new dp0();
    }

    public static dp0 c() {
        return b.a;
    }

    public InputStream a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(this.a)) {
                this.a = b(context);
            }
            return context.getAssets().open(d(context, String.format(Locale.getDefault(), "%s_%s.json", str, this.a)) ? String.format(Locale.getDefault(), "%s/%s_%s.json", "configs", str, this.a) : String.format(Locale.getDefault(), "%s/%s.json", "configs", str));
        } catch (IOException e) {
            SdkDebugLog.e("AssetsUtil", "[getAssetsInputStream] --> " + e.getMessage());
            return null;
        }
    }

    public final String b(Context context) {
        int screenHeight = DensityUtil.getScreenHeight(context);
        int screenWidth = DensityUtil.getScreenWidth(context);
        return (screenHeight == 476 && screenWidth == 402) ? "476x402" : String.format(Locale.getDefault(), "%dx%d", Integer.valueOf(screenHeight), Integer.valueOf(screenWidth));
    }

    public final boolean d(Context context, String str) {
        try {
            return Arrays.asList(context.getAssets().list("configs")).contains(str);
        } catch (IOException e) {
            SdkDebugLog.e("AssetsUtil", "[isFileExists] --> " + e.getMessage());
            return false;
        }
    }

    public dp0() {
    }
}
