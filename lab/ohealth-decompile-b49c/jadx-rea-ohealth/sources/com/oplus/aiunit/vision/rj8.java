package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import java.util.List;

/* loaded from: classes8.dex */
public class rj8 {
    public static final String[] a;
    public static final String[] b;
    public static final String c;
    public static final String[] d;

    static {
        int i = Build.VERSION.SDK_INT;
        c = i >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE";
        if (i >= 34) {
            a = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
            b = new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
            d = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
        } else if (i >= 33) {
            a = new String[]{"android.permission.READ_MEDIA_IMAGES"};
            b = new String[]{"android.permission.READ_MEDIA_VIDEO"};
            d = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
        } else {
            a = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
            b = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
            d = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
        }
    }

    public static void a(List<String> list, List<String> list2) {
        if (Build.VERSION.SDK_INT >= 33) {
            if (list2.contains("android.permission.READ_MEDIA_IMAGES") && b("android.permission.READ_MEDIA_IMAGES") >= 100) {
                list2.remove("android.permission.READ_MEDIA_IMAGES");
                list.add("android.permission.READ_MEDIA_IMAGES");
            }
            if (!list2.contains("android.permission.READ_MEDIA_VIDEO") || b("android.permission.READ_MEDIA_VIDEO") < 100) {
                return;
            }
            list2.remove("android.permission.READ_MEDIA_VIDEO");
            list.add("android.permission.READ_MEDIA_VIDEO");
        }
    }

    public static int b(String str) {
        Context contextA = jf8.a();
        int i = Build.VERSION.SDK_INT;
        if (i == 33 && ContextCompat.checkSelfPermission(contextA, str) == 0) {
            return 1000;
        }
        if (i < 34) {
            return (i >= 33 || ContextCompat.checkSelfPermission(contextA, "android.permission.READ_EXTERNAL_STORAGE") != 0) ? 0 : 1000;
        }
        if (TextUtils.equals("android.permission.READ_MEDIA_IMAGES", str) && ContextCompat.checkSelfPermission(contextA, "android.permission.READ_MEDIA_IMAGES") == 0) {
            return 1000;
        }
        if (TextUtils.equals("android.permission.READ_MEDIA_VIDEO", str) && ContextCompat.checkSelfPermission(contextA, "android.permission.READ_MEDIA_VIDEO") == 0) {
            return 1000;
        }
        return ContextCompat.checkSelfPermission(contextA, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0 ? 100 : 0;
    }
}
