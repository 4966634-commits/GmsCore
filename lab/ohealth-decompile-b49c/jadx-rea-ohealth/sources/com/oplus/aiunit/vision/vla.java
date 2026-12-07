package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.log.kit.KitProxy;
import com.heytap.mspsdk.MspSdk;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.log.MspLog;
import com.opos.process.bridge.provider.BridgeDispatchException;
import com.opos.process.bridge.provider.BridgeExecuteException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class vla {
    public static final String a = "vla";

    public static boolean a(Context context, String str) throws MspSdkException {
        MspLog.d(a, "activeNotifyLogFileReady:");
        String string = "";
        vzp vzpVarF = f(context);
        int i = -1;
        try {
            new Bundle().putString("key_task_data_json", str);
            Bundle bundleA = vzpVarF.a(new Bundle());
            i = bundleA.getInt("key_code");
            string = bundleA.getString("key_msg");
        } catch (MspSdkException e) {
            MspLog.e(a, "activeNotifyLogFileReady MspSdkException", e);
        } catch (BridgeDispatchException e2) {
            MspLog.e(a, "activeNotifyLogFileReady BridgeDispatchException", e2);
        } catch (BridgeExecuteException e3) {
            MspLog.e(a, "activeNotifyLogFileReady BridgeExecuteException", e3);
        } catch (Throwable th) {
            MspLog.e(a, "activeNotifyLogFileReady Throwable", th);
        }
        if (i != 0) {
            MspLog.e(a, "activeNotifyLogFileReady fail, code:" + i + ", msg:" + string);
        }
        return i == 0;
    }

    public static boolean b(Context context, String str) throws MspSdkException {
        MspLog.d(a, "activeReportTask:");
        String string = "";
        vzp vzpVarF = f(context);
        int i = -1;
        try {
            Bundle bundle = new Bundle();
            bundle.putString("key_task_data_json", str);
            Bundle bundleB = vzpVarF.b(bundle);
            i = bundleB.getInt("key_code");
            string = bundleB.getString("key_msg");
        } catch (MspSdkException e) {
            MspLog.e(a, "activeReportTask MspSdkException", e);
        } catch (BridgeDispatchException e2) {
            MspLog.e(a, "activeReportTask BridgeDispatchException", e2);
        } catch (BridgeExecuteException e3) {
            MspLog.e(a, "activeReportTask BridgeExecuteException", e3);
        } catch (Throwable th) {
            MspLog.e(a, "activeReportTask Throwable", th);
        }
        if (i != 0) {
            MspLog.e(a, "activeReportTask fail, code:" + i + ", msg:" + string);
        }
        return i == 0;
    }

    public static boolean c(Context context, String str) throws MspSdkException {
        MspLog.d(a, "activeSalvageTask:");
        String string = "";
        vzp vzpVarF = f(context);
        int i = -1;
        try {
            Bundle bundle = new Bundle();
            bundle.putString("key_task_data_json", str);
            Bundle bundleD = vzpVarF.d(bundle);
            i = bundleD.getInt("key_code");
            string = bundleD.getString("key_msg");
        } catch (MspSdkException e) {
            MspLog.e(a, "activeSalvageTask MspSdkException", e);
        } catch (BridgeDispatchException e2) {
            MspLog.e(a, "activeSalvageTask BridgeDispatchException", e2);
        } catch (BridgeExecuteException e3) {
            MspLog.e(a, "activeSalvageTask BridgeExecuteException", e3);
        } catch (Throwable th) {
            MspLog.e(a, "activeSalvageTask Throwable", th);
        }
        if (i != 0) {
            MspLog.e(a, "activeSalvageTask fail, code:" + i + ", msg:" + string);
        }
        return i == 0;
    }

    public static Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putInt(Constants.BUNDLE_KEY_APP_MIN_VERSIONCODE, 10000);
        bundle.putString(Constants.BUNDLE_KEY_MSP_SDK_KIT_NAME, "kit_hlog");
        return bundle;
    }

    public static u5f e(Context context) throws MspSdkException {
        return (u5f) MspSdk.apiProxy(new t5f(context, d()));
    }

    public static vzp f(Context context) throws MspSdkException {
        return (vzp) MspSdk.apiProxy(new uzp(context, d()));
    }

    public static void g(Context context) {
        MspSdk.init(context);
        tla.a(context);
    }

    public static boolean h(Context context) {
        try {
            if (!TextUtils.isEmpty(new t5f(context, null).getAuthority())) {
                if (a3f.a(context)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean i(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo("com.heytap.htms", 128).metaData;
            if (bundle != null) {
                return bundle.getBoolean("hlogkit_service_channel_support");
            }
            return false;
        } catch (Throwable th) {
            MspLog.e(a, th);
            return false;
        }
    }

    public static void j(Context context, String str) throws MspSdkException {
        String str2 = a;
        MspLog.d(str2, "queryConfig:");
        if (context == null) {
            MspLog.e(str2, "queryConfig context is empty");
            return;
        }
        if (i(context)) {
            new KitProxy().g(context, str);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            MspLog.e(str2, "queryConfig business is empty");
            return;
        }
        u5f u5fVarE = e(context);
        try {
            Bundle bundle = new Bundle();
            bundle.putString("key_task_business", str);
            bundle.putLong("key_hlog_sdk_ver", ll0.m());
            bundle.putString("key_grant_target_pkg", context.getPackageName());
            Bundle bundleE = u5fVarE.e(bundle);
            int i = bundleE.getInt("key_code");
            if (i == 0) {
                tla.b(bundleE.getString("key_task_data_json"));
                return;
            }
            MspLog.e(str2, "queryConfig fail, code:" + i + ", msg:" + bundleE.getString("key_msg"));
        } catch (MspSdkException e) {
            MspLog.e(a, "queryConfig MspSdkException", e);
        } catch (BridgeDispatchException e2) {
            MspLog.e(a, "queryConfig BridgeDispatchException", e2);
        } catch (BridgeExecuteException e3) {
            MspLog.e(a, "queryConfig BridgeExecuteException", e3);
        }
    }

    public static void k(Context context, String str, String str2) throws MspSdkException {
        String str3 = a;
        MspLog.d(str3, "raiseUploadTask:");
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            MspLog.e(str3, "raiseUploadTask traceId is empty");
            return;
        }
        if (i(context)) {
            new KitProxy().h(context, str, str2);
            return;
        }
        u5f u5fVarE = e(context);
        try {
            Bundle bundle = new Bundle();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key_task_traceid", str2);
            jSONObject.put("key_task_business", str);
            MspLog.d(str3, "raiseUploadTask jsonObject : " + jSONObject.toString());
            bundle.putString("key_task_data_json", jSONObject.toString());
            Bundle bundleF = u5fVarE.f(new Bundle());
            int i = bundleF.getInt("key_code");
            if (i != 0) {
                MspLog.e(str3, "queryConfig fail, code:" + i + ", msg:" + bundleF.getString("key_msg"));
            }
        } catch (MspSdkException e) {
            MspLog.e(a, "queryConfig MspSdkException", e);
        } catch (BridgeDispatchException e2) {
            MspLog.e(a, "queryConfig BridgeDispatchException", e2);
        } catch (BridgeExecuteException e3) {
            MspLog.e(a, "queryConfig BridgeExecuteException", e3);
        } catch (Throwable unused) {
        }
    }

    public static void l(Context context, String str) throws MspSdkException {
        String str2 = a;
        MspLog.d(str2, "syncSalvageTask:");
        if (context == null) {
            MspLog.e(str2, "queryConfig context is empty");
            return;
        }
        if (i(context)) {
            new KitProxy().i(context, str);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            MspLog.e(str2, "queryConfig business is empty");
            return;
        }
        u5f u5fVarE = e(context);
        try {
            Bundle bundle = new Bundle();
            bundle.putString("key_grant_target_pkg", context.getPackageName());
            bundle.putString("key_task_business", str);
            bundle.putLong("key_hlog_sdk_ver", ll0.m());
            Bundle bundleC = u5fVarE.c(bundle);
            int i = bundleC.getInt("key_code");
            if (i == 0) {
                tla.d(bundleC.getString("key_task_data_json"));
                return;
            }
            MspLog.e(str2, "syncSalvageTask fail, code:" + i + ", msg:" + bundleC.getString("key_msg"));
        } catch (MspSdkException e) {
            MspLog.e(a, "syncSalvageTask MspSdkException", e);
        } catch (BridgeDispatchException e2) {
            MspLog.e(a, "syncSalvageTask BridgeDispatchException", e2);
        } catch (BridgeExecuteException e3) {
            MspLog.e(a, "syncSalvageTask BridgeExecuteException", e3);
        } catch (Throwable th) {
            MspLog.e(a, "syncSalvageTask Throwable", th);
        }
    }
}
