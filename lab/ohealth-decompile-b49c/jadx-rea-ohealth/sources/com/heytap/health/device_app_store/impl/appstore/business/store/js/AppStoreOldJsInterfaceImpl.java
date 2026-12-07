package com.heytap.health.device_app_store.impl.appstore.business.store.js;

import android.webkit.WebView;
import androidx.annotation.Keep;
import com.google.gson.JsonObject;
import com.oplus.aiunit.vision.fj0;

@Keep
/* loaded from: classes10.dex */
public class AppStoreOldJsInterfaceImpl extends AbsJsInterface {
    public static final String TAG = "AppStoreOldJsInterfaceImpl";

    public AppStoreOldJsInterfaceImpl() {
        super(fj0.a);
    }

    private void goBack(JsonObject jsonObject) {
        final WebView webView = getWebView();
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.oplus.aiunit.vision.xk0
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.lambda$goBack$0(webView);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$goBack$0(WebView webView) {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            finishActivity();
        }
    }

    private void onBackPressed(JsonObject jsonObject) {
        goBack(jsonObject);
    }

    @Override // com.heytap.health.device_app_store.impl.appstore.business.store.js.AbsJsInterface
    public Object getChildInstance() {
        return this;
    }
}
