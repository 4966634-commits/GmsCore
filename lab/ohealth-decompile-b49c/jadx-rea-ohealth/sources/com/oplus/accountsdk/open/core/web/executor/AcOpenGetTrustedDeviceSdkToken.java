package com.oplus.accountsdk.open.core.web.executor;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTrustedDeviceSdkToken;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.me;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.z4h;
import com.oplus.aiunit.vision.zj;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

@mia(method = AcOpenGetTrustedDeviceSdkToken.TAG, product = Constants.PRODUCT)
@Keep
/* loaded from: classes11.dex */
public class AcOpenGetTrustedDeviceSdkToken extends BaseJsApiExecutor {
    private static final String TAG = "getTrustedDeviceSdkToken";

    public static /* synthetic */ void a(AcOpenGetTrustedDeviceSdkToken acOpenGetTrustedDeviceSdkToken, ls9 ls9Var, AcOpenCoreSourceInfo acOpenCoreSourceInfo, js9 js9Var) {
        acOpenGetTrustedDeviceSdkToken.getClass();
        try {
            String strA = z4h.a(ls9Var.getActivity().getApplication());
            if (!TextUtils.isEmpty(strA)) {
                AcLogUtil.i(TAG, "AcOpenGetTrustedDeviceSdkToken handleJsApi invoke traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
                if (strA.getBytes(StandardCharsets.UTF_8).length > 1048576) {
                    acOpenGetTrustedDeviceSdkToken.invokeFailed(js9Var, "skip");
                } else {
                    lm.f(TAG, "sdk onSuccess back");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("result", strA);
                    acOpenGetTrustedDeviceSdkToken.invokeSuccess(js9Var, jSONObject);
                }
            }
            lm.f(TAG, "sdk onFail back");
            acOpenGetTrustedDeviceSdkToken.invokeFailed(js9Var);
        } catch (Throwable unused) {
            lm.f(TAG, "sdk onFail back");
            acOpenGetTrustedDeviceSdkToken.invokeFailed(js9Var);
        }
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(final ls9 ls9Var, a aVar, final js9 js9Var) {
        lm.f(TAG, "start init");
        final AcOpenCoreSourceInfo acOpenCoreSourceInfoA = me.a(ls9Var);
        zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.pe
            @Override // java.lang.Runnable
            public final void run() {
                AcOpenGetTrustedDeviceSdkToken.a(this.i, ls9Var, acOpenCoreSourceInfoA, js9Var);
            }
        });
    }
}
