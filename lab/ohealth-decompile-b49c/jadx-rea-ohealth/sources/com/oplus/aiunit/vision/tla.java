package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes2.dex */
public class tla {
    public static Context a;

    public static void a(Context context) {
        a = context;
    }

    public static void b(String str) {
        Log.d("KitHelper", "kit to sdk synKitStrategyConfig : " + str);
        if (TextUtils.isEmpty(str) || a == null) {
            return;
        }
        Intent intent = new Intent("com.heytap.log.brd.action.HLOG_STRATEGY");
        intent.putExtra("kitconfig", str);
        intent.setPackage(a.getPackageName());
        a.sendBroadcast(intent);
    }

    public static void c(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null || str.length() < 10) {
            return;
        }
        Log.d("KitHelper", "++kit同步synKitTaskConfigs : " + str);
        Intent intent = new Intent("com.heytap.log.brd.action.SYNC_HLOG_TASK");
        intent.putExtra("taskconfig", str);
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
    }

    public static void d(String str) {
        if (TextUtils.isEmpty(str) || a == null || str.length() < 10) {
            return;
        }
        Log.d("KitHelper", "kit同步synKitTaskConfigs : " + str);
        Intent intent = new Intent("com.heytap.log.brd.action.SYNC_HLOG_TASK");
        intent.putExtra("taskconfig", str);
        intent.setPackage(a.getPackageName());
        a.sendBroadcast(intent);
    }
}
