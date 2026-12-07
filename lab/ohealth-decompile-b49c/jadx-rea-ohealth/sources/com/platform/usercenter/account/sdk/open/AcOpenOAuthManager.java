package com.platform.usercenter.account.sdk.open;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.AcOpenAccountManager;
import com.oplus.aiunit.vision.ab;
import com.oplus.aiunit.vision.ib;
import com.oplus.aiunit.vision.o9;
import com.oplus.aiunit.vision.oc;
import com.platform.usercenter.account.ams.api.AcOauthCallback;
import com.platform.usercenter.account.ams.api.IAcOAuthAgent;
import com.platform.usercenter.account.ams.bean.AcOauthApiResponse;
import com.platform.usercenter.account.ams.bean.AcOauthMaskInfoRequest;
import com.platform.usercenter.account.ams.bean.AcOauthRequest;
import com.platform.usercenter.account.ams.bean.AcOauthResult;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.sdk.open.AcOpenOAuthManager;
import java.lang.ref.WeakReference;
import java.util.Map;

@Keep
/* loaded from: classes12.dex */
public class AcOpenOAuthManager implements IAcOAuthAgent {
    private static final String TAG = "AcOpenOAuthManager";

    public static /* synthetic */ void a(AcOauthCallback acOauthCallback, AcApiResponse acApiResponse) {
        int code = acApiResponse.getCode();
        if (code == 0) {
            code = ResponseEnum.CANCEL.getCode();
        }
        String msg = acApiResponse.getMsg();
        if (TextUtils.isEmpty(msg)) {
            ResponseEnum responseEnum = ResponseEnum.SUCCESS;
            msg = code == responseEnum.getCode() ? responseEnum.getRemark() : ResponseEnum.CANCEL.getRemark();
        }
        String str = (String) acApiResponse.getData();
        acOauthCallback.call(new AcOauthApiResponse(code, msg, (code != ResponseEnum.SUCCESS.getCode() || TextUtils.isEmpty(str)) ? null : (AcOauthResult) ib.c(str, AcOauthResult.class)));
    }

    @Override // com.platform.usercenter.account.ams.api.IAcOAuthAgent
    public void auth(@NonNull Context context, @NonNull AcOauthRequest acOauthRequest, @NonNull final AcOauthCallback<AcOauthApiResponse<AcOauthResult>> acOauthCallback) {
        if (AcOpenAccountManager.getInstance().getConfig() == null) {
            AcLogUtil.i(TAG, "config == null");
            ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_SDK_CONFIG;
            acOauthCallback.call(new AcOauthApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null));
            return;
        }
        if (!(context instanceof Activity)) {
            AcLogUtil.e(TAG, "startExplicitOAuth context must be Activity", true);
            ResponseEnum responseEnum2 = ResponseEnum.ERROR_JUMP_CONTEXT_ERROR;
            acOauthCallback.call(new AcOauthApiResponse<>(responseEnum2.getCode(), responseEnum2.getRemark(), null));
            return;
        }
        try {
            oc.i().m(ab.b(context.getApplicationContext(), new WeakReference(context), AcBaseTraceHelper.d(acOauthRequest.getAppKey()), acOauthRequest.getAppId(), acOauthRequest.getAppKey(), "3.0.7.1"), acOauthRequest, new o9() { // from class: com.oplus.aiunit.vision.yf
                @Override // com.oplus.aiunit.vision.o9
                public final void call(Object obj) {
                    AcOpenOAuthManager.a(acOauthCallback, (AcApiResponse) obj);
                }
            });
        } catch (Exception e) {
            AcLogUtil.e(TAG, "startExplicitOAuth requestOAuth exception:" + e.getMessage(), true);
            ResponseEnum responseEnum3 = ResponseEnum.ERROR_UNKNOWN_INNER_ERROR;
            acOauthCallback.call(new AcOauthApiResponse<>(responseEnum3.getCode(), responseEnum3.getRemark(), null));
        }
    }

    @Override // com.platform.usercenter.account.ams.api.IAcOAuthAgent
    public void getMaskInfo(Context context, AcOauthMaskInfoRequest acOauthMaskInfoRequest, AcOauthCallback<AcOauthApiResponse<Map<String, String>>> acOauthCallback) {
        AcLogUtil.e(TAG, "version not support!");
        ResponseEnum responseEnum = ResponseEnum.OAUTH_VERSION_NOT_SUPPORT;
        acOauthCallback.call(new AcOauthApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null));
    }
}
