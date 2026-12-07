package com.heytap.log.kit.init;

import android.content.Context;
import android.os.Bundle;
import com.heytap.mspsdk.MspSdk;
import com.heytap.mspsdk.core.crash.e;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.log.MspLog;
import com.oplus.aiunit.vision.uv4;
import com.oplus.aiunit.vision.vla;

/* loaded from: classes2.dex */
public class SalvageManager {
    private static final String TAG = "SalvageManager";

    public class a implements e {
        public final /* synthetic */ uv4 a;

        public a(uv4 uv4Var) {
            this.a = uv4Var;
        }

        @Override // com.heytap.mspsdk.core.crash.e
        public void a(String str, int i, String str2) {
            this.a.a(Boolean.TRUE);
        }

        @Override // com.heytap.mspsdk.core.crash.e
        public void b(int i, int i2, String str, int i3, String str2) {
            this.a.a(Boolean.FALSE);
        }
    }

    public static boolean activeNotifyLogFileReady(Context context, String str) {
        return vla.a(context, str);
    }

    public static boolean activeReportTask(Context context, String str) {
        return vla.b(context, str);
    }

    public static boolean activeSalvageTask(Context context, String str) {
        return vla.c(context, str);
    }

    public static void changeSdkModeWithMspCrash(Context context, uv4<Boolean> uv4Var) {
        a aVar = new a(uv4Var);
        MspSdk.addMspProcessCrashListener(context, "com.heytap.htms:kit_hlog", aVar);
        MspSdk.addMspProcessCrashListener(context, "com.heytap.htms", aVar);
    }

    public static int getKitVersionCode(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo("com.heytap.htms", 128).metaData;
            if (bundle != null) {
                return bundle.getInt("kit_hlog_vercode");
            }
            return -1;
        } catch (Throwable th) {
            MspLog.e(TAG, th);
            return -1;
        }
    }

    public static void init(Context context) {
        vla.g(context);
    }

    public static boolean isSupportHLogKit(Context context) {
        return vla.h(context);
    }

    public static boolean mspCanSupportService(Context context) {
        return vla.i(context);
    }

    public static void queryConfig(Context context, String str) throws MspSdkException {
        vla.j(context, str);
    }

    public static void raiseUploadTask(Context context, String str, String str2) throws MspSdkException {
        vla.k(context, str, str2);
    }

    public static void syncSalvageTask(Context context, String str) throws MspSdkException {
        vla.l(context, str);
    }
}
