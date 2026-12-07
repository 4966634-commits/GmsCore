package com.platform.account.webview.executor;

import androidx.annotation.Keep;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.sr9;
import com.oplus.aiunit.vision.vxe;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;

@mia(method = Constants.JsbConstants.METHOD_PRINT_LOG, product = Constants.JsbConstants.PRODUCT_VIP)
@Keep
/* loaded from: classes12.dex */
public class PrintLogExecutor extends BaseJsApiExecutor {
    private static final String TAG = "PrintLogExecutor";
    private final sr9 mImpl = new vxe();

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        this.mImpl.a(ls9Var, aVar, js9Var, TAG);
    }
}
