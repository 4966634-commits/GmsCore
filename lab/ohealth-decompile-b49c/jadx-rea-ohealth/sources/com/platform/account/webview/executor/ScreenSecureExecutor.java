package com.platform.account.webview.executor;

import android.view.Window;
import androidx.annotation.Keep;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.aiunit.vision.bt9;
import com.oplus.aiunit.vision.fg0;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.ug0;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;

@mia(method = Constants.JsbConstants.METHOD_FORBID_SCREENSHOT, product = Constants.JsbConstants.PRODUCT_VIP)
@Keep
/* loaded from: classes12.dex */
public class ScreenSecureExecutor extends BaseJsApiExecutor {
    private static final String TAG = "ScreenSecureExecutor";

    private static boolean isDebug(ls9 ls9Var) {
        if (!(ls9Var instanceof bt9)) {
            lm.c(TAG, "fragment is not instance of IModule, do not intercept");
            return false;
        }
        String mBusinessModule = ((bt9) ls9Var).getMBusinessModule();
        if (ug0.a(mBusinessModule) != null) {
            return ug0.a(mBusinessModule).isDebug();
        }
        lm.c(TAG, "appConfig is null, do not intercept");
        return false;
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        if (isDebug(ls9Var) || fg0.d(ls9Var.getActivity()).booleanValue()) {
            lm.c(TAG, "skip secure flag because app is debug");
            invokeSuccess(js9Var);
            return;
        }
        boolean zB = aVar.b("isForbid", false);
        Window window = ls9Var.getActivity().getWindow();
        if (zB) {
            window.addFlags(8192);
        } else {
            window.clearFlags(8192);
        }
        invokeSuccess(js9Var);
    }
}
