package com.oplus.aiunit.vision;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;

/* loaded from: classes2.dex */
public class tz1 {
    public static boolean a() {
        try {
            String strC = r6b.c(Build.BRAND.toUpperCase());
            if (TextUtils.equals("67843bc0e7e7b09cc369beabf05e9d30", strC) || TextUtils.equals("60c89617499cd5202c71062b5f22087d", strC)) {
                return true;
            }
            return TextUtils.equals("5836b6c1f251363d1ebc8e1c2e1fb9b9", strC);
        } catch (IOException e) {
            Log.e("HLog_BrandUtil", "isOwnBrand", e);
            return false;
        }
    }
}
