package com.oplus.accountsdk.open.core.web.executor;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.constants.AcOpenResponseEnum;
import com.oplus.accountsdk.open.core.net.bean.AcOpenLoginResult;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountInfo;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;
import com.oplus.aiunit.vision.di;
import com.oplus.aiunit.vision.ee;
import com.oplus.aiunit.vision.ib;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.li;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.me;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.pd;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import java.util.Map;

@mia(method = "setToken", product = "accountExternalSdk")
@Keep
/* loaded from: classes11.dex */
public class AcOpenSetTokenExecutor extends BaseJsApiExecutor {
    private static final String TAG = "AcOpenSetTokenExecutor";
    private String scene;

    private void dispatchNativeCallbacksBestEffort(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo) {
        if (di.f(context).e(acOpenCoreSourceInfo)) {
            return;
        }
        AcLogUtil.e(TAG, "dispatchNativeCallbacksBestEffort failed after token persisted traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
    }

    private void handleResult(Context context, String str, AcOpenCoreSourceInfo acOpenCoreSourceInfo, js9 js9Var) {
        AcOpenLoginResult.AccountTokenInfo accountTokenInfo;
        String str2;
        AcOpenLoginResult acOpenLoginResult = (AcOpenLoginResult) ib.c(str, AcOpenLoginResult.class);
        if (acOpenLoginResult == null || acOpenLoginResult.accountToken == null) {
            invokeFailedAndTrace(context, js9Var, acOpenCoreSourceInfo, AcOpenResponseEnum.LOGIN_RESP_TRANSFORM_ERROR.getCode() + "", "setTokenExecutor_accountToken or loginResult= null");
            return;
        }
        AcOpenCoreNetworkUtil.getInstance(context).setUserRegion(acOpenLoginResult.countryCode);
        AcLogUtil.i(TAG, "setTokenExecutor_accountToken setRegion =" + acOpenLoginResult.countryCode + "_" + acOpenCoreSourceInfo.getAppTraceId(), true);
        String packageName = context.getPackageName();
        Map<String, String> map = acOpenLoginResult.secondaryTokenMap;
        String str3 = (map == null || (str2 = map.get(packageName)) == null) ? "" : str2;
        StringBuilder sb = new StringBuilder();
        sb.append("setTokenExecutor_accountToken_onSuccess hasSecondaryToken=");
        sb.append(!TextUtils.isEmpty(str3));
        sb.append("_");
        sb.append(acOpenCoreSourceInfo.getAppTraceId());
        AcLogUtil.i(TAG, sb.toString(), true);
        if (TextUtils.isEmpty(acOpenLoginResult.ssoid) || TextUtils.isEmpty(acOpenLoginResult.deviceId) || (accountTokenInfo = acOpenLoginResult.accountToken) == null || TextUtils.isEmpty(accountTokenInfo.idToken) || TextUtils.isEmpty(acOpenLoginResult.accountToken.accessToken) || TextUtils.isEmpty(acOpenLoginResult.accountToken.refreshToken)) {
            invokeFailedAndTrace(context, js9Var, acOpenCoreSourceInfo, AcOpenResponseEnum.LOGIN_RESP_TRANSFORM_ERROR.getCode() + "", "setTokenExecutor_accountToken_onSuccess loginResult params(ssoid,deviceId,accountToken,idToken,accessToken,refreshToken) has null");
            return;
        }
        String str4 = acOpenLoginResult.ssoid;
        AcOpenLoginResult.AccountTokenInfo accountTokenInfo2 = acOpenLoginResult.accountToken;
        AcOpenStorageHelper.getInstance(context).saveAccountToken(new AcOpenAccountToken(str4, accountTokenInfo2.idToken, accountTokenInfo2.accessToken, accountTokenInfo2.refreshToken, str3, acOpenLoginResult.primaryToken, acOpenLoginResult.refreshTicket, acOpenLoginResult.deviceId));
        pd.d(context, "1", AcBaseConstants.b.f);
        AcLogUtil.i(TAG, "setTokenExecutor_accountToken_onSuccess saveAccountToken finish" + acOpenCoreSourceInfo.getAppTraceId(), true);
        AcOpenStorageHelper.getInstance(context).saveAcOpenAccountInfo(new AcOpenAccountInfo(acOpenLoginResult.avatarUrl, acOpenLoginResult.userName, acOpenLoginResult.accountName, acOpenLoginResult.ssoid, "", "", "", "", "", acOpenLoginResult.countryCode, 0, "", System.currentTimeMillis()));
        AcLogUtil.i(TAG, "setTokenExecutor_accountToken_onSuccess saveAcOpenAccountInfo finish" + acOpenCoreSourceInfo.getAppTraceId(), true);
        Intent intent = new Intent("com.account.open.action.broadcast.login_success");
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
        reportLoginProcessEndSuccess(context, acOpenCoreSourceInfo);
        invokeSuccess(js9Var);
        dispatchNativeCallbacksBestEffort(context, acOpenCoreSourceInfo);
    }

    private void invokeFailedAndTrace(Context context, js9 js9Var, AcOpenCoreSourceInfo acOpenCoreSourceInfo, String str, String str2) {
        AcLogUtil.e(TAG, "invokeFailed code =" + str + ",msg =" + str2 + "_" + acOpenCoreSourceInfo.getAppTraceId(), true);
        invokeFailed(js9Var, str2);
        ee.v(context).A(acOpenCoreSourceInfo.getAppId(), acOpenCoreSourceInfo.getAppTraceId(), li.a(this.scene, "fail", str, str2));
    }

    private void reportLoginProcessEndSuccess(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo) {
        ee.v(context).A(acOpenCoreSourceInfo.getAppId(), acOpenCoreSourceInfo.getAppTraceId(), li.a(this.scene, "success", "", ""));
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        try {
            FragmentActivity activity = ls9Var.getActivity();
            try {
                if (activity == null || activity.getApplicationContext() == null) {
                    AcLogUtil.e(TAG, "activity or application is null");
                    invokeFailed(js9Var);
                    return;
                }
                this.scene = ls9Var.getActivity().getIntent().getStringExtra("extra_web_scene");
                AcOpenCoreSourceInfo acOpenCoreSourceInfoA = me.a(ls9Var);
                ee.v(ls9Var.getActivity()).k(acOpenCoreSourceInfoA.getAppId(), acOpenCoreSourceInfoA.getAppTraceId(), li.b(this.scene));
                AcLogUtil.i(TAG, "handleJsApi invoke traceId=" + acOpenCoreSourceInfoA.getAppTraceId(), true);
                String strE = aVar.e("loginResp", "");
                if (!TextUtils.isEmpty(strE)) {
                    handleResult(activity, strE, acOpenCoreSourceInfoA, js9Var);
                    return;
                }
                FragmentActivity activity2 = ls9Var.getActivity();
                StringBuilder sb = new StringBuilder();
                AcOpenResponseEnum acOpenResponseEnum = AcOpenResponseEnum.LOGIN_RESP_IS_EMPTY;
                sb.append(acOpenResponseEnum.getCode());
                sb.append("");
                invokeFailedAndTrace(activity2, js9Var, acOpenCoreSourceInfoA, sb.toString(), acOpenResponseEnum.getRemark());
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                AcLogUtil.e(TAG, "handleJsApi failed! exception:" + th2.getMessage(), true);
                invokeFailed(js9Var, th2.getMessage());
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
