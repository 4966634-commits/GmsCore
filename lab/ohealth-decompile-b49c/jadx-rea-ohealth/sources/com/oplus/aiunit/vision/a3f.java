package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public class a3f {
    public static boolean a(Context context) {
        int i = 0;
        for (ProviderInfo providerInfo : b(context)) {
            if (!TextUtils.isEmpty(providerInfo.authority) && (providerInfo.authority.contains("HLOG_SDK_PROVIDER") || providerInfo.authority.contains("FILEPROVIDER"))) {
                i++;
                if (i > 1) {
                    break;
                }
            }
        }
        Log.d("HLog_ProviderUtils", "Authority statusStep : " + i);
        return i > 1;
    }

    public static List<ProviderInfo> b(Context context) {
        try {
            ProviderInfo[] providerInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 8).providers;
            if (providerInfoArr != null) {
                return Collections.unmodifiableList(Arrays.asList(providerInfoArr));
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
