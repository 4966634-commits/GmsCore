package com.platform.account.webview.executor;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import androidx.annotation.Keep;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.aiunit.vision.fg0;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.obn;
import com.oplus.aiunit.vision.ubo;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.AppInstalledExecutor;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import org.json.JSONObject;

@mia(method = Constants.JsbConstants.METHOD_PACKAGE_INSTALLED, product = Constants.JsbConstants.PRODUCT_VIP)
@Keep
/* loaded from: classes12.dex */
public class AppInstalledExecutor extends BaseJsApiExecutor {
    private static final String TAG = "AppInstalledExecutor";

    public static /* synthetic */ void a(AppInstalledExecutor appInstalledExecutor, a aVar, ls9 ls9Var, js9 js9Var) {
        appInstalledExecutor.getClass();
        appInstalledExecutor.invokeSuccess(js9Var, appInstalledExecutor.getAppInstallInfo(ls9Var.getActivity(), aVar.e("packageName", "")));
    }

    private JSONObject getAppInstallInfo(Context context, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("versionCode", fg0.b(context, str));
            jSONObject.put("packageName", str);
            jSONObject.put(XmlReader.VALUE_ENABLE, isPkgEnabled(context, str));
            return jSONObject;
        } catch (Throwable th) {
            lm.c(TAG, "getAppInstallInfo error! exception = " + th);
            return jSONObject;
        }
    }

    private boolean isPkgEnabled(Context context, String str) throws PackageManager.NameNotFoundException {
        if (!ubo.g()) {
            return true;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
            if (applicationInfo != null) {
                return applicationInfo.enabled;
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            lm.c(TAG, "isPkgEnabled error! exception = " + e);
            return false;
        }
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(final ls9 ls9Var, final a aVar, final js9 js9Var) {
        obn.b(new Runnable() { // from class: com.oplus.aiunit.vision.ii0
            @Override // java.lang.Runnable
            public final void run() {
                AppInstalledExecutor.a(this.i, aVar, ls9Var, js9Var);
            }
        });
    }
}
