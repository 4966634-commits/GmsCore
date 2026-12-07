package com.platform.account.webview.executor;

import android.webkit.WebView;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.heytap.webview.extension.activity.WebExtActivity;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import org.json.JSONObject;

@mia(method = Constants.JsbConstants.METHOD_GO_BACK, product = Constants.JsbConstants.PRODUCT_VIP)
@Keep
/* loaded from: classes12.dex */
public class GoBackJsApiExecutor extends BaseJsApiExecutor {
    private static final String TAG = "GoBackJsApiExecutor";

    private void goBack(WebView webView, @Nullable ls9 ls9Var) {
        if (ls9Var == null) {
            if (webView == null || !webView.canGoBack()) {
                return;
            }
            webView.goBack();
            return;
        }
        FragmentActivity activity = ls9Var.getActivity();
        if (activity instanceof WebExtActivity) {
            ((WebExtActivity) activity).popBack();
        } else {
            activity.getOnBackPressedDispatcher().onBackPressed();
        }
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        goBack(ls9Var.getWebView(WebView.class), ls9Var);
        js9Var.b(new JSONObject());
    }
}
