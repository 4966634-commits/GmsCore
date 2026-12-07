package com.platform.account.webview.executor;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.aiunit.vision.bt9;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.mln;
import com.oplus.aiunit.vision.ug0;
import com.platform.account.webview.api.IWebLogCallback;
import com.platform.account.webview.api.config.InitConfig;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;

@mia(method = Constants.JsbConstants.METHOD_REPORT_WEB_LOG, product = Constants.JsbConstants.PRODUCT_VIP)
@Keep
/* loaded from: classes12.dex */
public class ReportWebLogExecutor extends BaseJsApiExecutor {
    private static final String TAG = "ReportWebLogExecutor";

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        String strE = aVar.e("log", "");
        long jC = aVar.c("startMillis", 0L);
        long jC2 = aVar.c("endMillis", 0L);
        if (jC == 0 || jC2 == 0) {
            lm.c(TAG, "startTimeMillis or endTimeMillis is 0");
        }
        if (TextUtils.isEmpty(strE)) {
            lm.c(TAG, "log is null or empty");
            invokeFailed(js9Var, "param is null or empty");
        } else {
            if (!(ls9Var instanceof bt9)) {
                lm.c(TAG, "fragment is not instance of IModule");
                invokeSuccess(js9Var);
                return;
            }
            InitConfig initConfigA = ug0.a(((bt9) ls9Var).getMBusinessModule());
            IWebLogCallback webLogCallback = initConfigA != null ? initConfigA.getWebLogCallback() : null;
            if (webLogCallback != null) {
                webLogCallback.addWebLog(mln.b(ls9Var.getActivity()), strE, jC, jC2, true);
            } else {
                lm.c(TAG, "webLogCallback is null");
            }
            invokeSuccess(js9Var);
        }
    }
}
