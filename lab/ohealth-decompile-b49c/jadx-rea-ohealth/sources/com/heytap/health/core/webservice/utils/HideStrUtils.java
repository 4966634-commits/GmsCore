package com.heytap.health.core.webservice.utils;

import android.text.TextUtils;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes10.dex */
public class HideStrUtils {
    private static final String TAG = "HideStrUtils";

    public static final String getHideStr(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                f2b.g(TAG, "getHideStr str == null!!!");
                return "";
            }
            int length = str.length();
            int i = (int) (length / 3.0f);
            return str.substring(0, i) + "*********" + str.substring(i * 2, length);
        } catch (Exception e) {
            f2b.o(TAG, "getHideStr exception:" + e.getMessage());
            return "";
        }
    }
}
