package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public class cvo {
    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length != 2) {
            hnp.b("WatchFaceKeyChecker", "[checkWatchFaceKey] --> split.length !=2");
            return false;
        }
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            return true;
        }
        hnp.b("WatchFaceKeyChecker", "[checkWatchFaceKey] --> TextUtils.isEmpty(packageName)||TextUtils.isEmpty(serviceName)");
        return false;
    }

    public static ComponentName b(String str) {
        if (a(str)) {
            String[] strArrSplit = str.split("/");
            return new ComponentName(strArrSplit[0], strArrSplit[1]);
        }
        hnp.b("WatchFaceKeyChecker", "[convertWatchFaceKey] --> convertWatchFaceKey null");
        return null;
    }
}
