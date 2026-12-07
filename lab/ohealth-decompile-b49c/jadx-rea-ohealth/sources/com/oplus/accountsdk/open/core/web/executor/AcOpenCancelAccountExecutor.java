package com.oplus.accountsdk.open.core.web.executor;

import android.content.Intent;
import androidx.annotation.Keep;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ld;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.me;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.nd;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;

@mia(method = "CancelAccount", product = Constants.PRODUCT)
@Keep
/* loaded from: classes11.dex */
public class AcOpenCancelAccountExecutor extends BaseJsApiExecutor {
    private static final String TAG = "CancelAccountExecutor";
    public static final String TYPE_END_EXIT_ACCOUNT = "endExitAccount";
    private static final String TYPE_EXIT_ACCOUNT = "exitAccount";

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        try {
            AcOpenCoreSourceInfo acOpenCoreSourceInfoA = me.a(ls9Var);
            String strOptString = aVar.getJsonObject().optString("type");
            AcLogUtil.i(TAG, "type=" + strOptString + ",traceId" + acOpenCoreSourceInfoA.getAppTraceId(), true);
            if (!TYPE_EXIT_ACCOUNT.equalsIgnoreCase(strOptString)) {
                if (TYPE_END_EXIT_ACCOUNT.equalsIgnoreCase(strOptString)) {
                    LocalBroadcastManager.getInstance(ls9Var.getActivity()).sendBroadcast(new Intent(nd.a()));
                    return;
                }
                return;
            }
            AcLogUtil.i(TAG, "handleJsApi exitAccount ,traceId" + acOpenCoreSourceInfoA.getAppTraceId(), true);
            if (AcOpenStorageHelper.getInstance(ls9Var.getActivity()).getAcOpenAccountToken() == null) {
                invokeFailed(js9Var);
            } else {
                ld.q().s(ls9Var.getActivity(), acOpenCoreSourceInfoA.getAppTraceId());
            }
        } catch (Exception e) {
            lm.c(TAG, e.getMessage());
        }
    }
}
