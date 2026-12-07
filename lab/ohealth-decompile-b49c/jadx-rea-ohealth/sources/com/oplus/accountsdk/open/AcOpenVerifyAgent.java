package com.oplus.accountsdk.open;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.base.sdk.verifysystembasic.callback.VerifySysCallBack;
import com.oplus.accountsdk.base.sdk.verifysystembasic.data.AcVerifyResultData;
import com.oplus.accountsdk.base.sdk.verifysystembasic.data.VerifyParam;
import com.oplus.accountsdk.open.callback.AcOpenVerifyResultReceiver;
import com.oplus.aiunit.vision.lc;
import com.oplus.aiunit.vision.va;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;

@Keep
/* loaded from: classes11.dex */
public class AcOpenVerifyAgent implements va {
    private static final String TAG = "AcOpenVerifyAgent";

    public static class b {
        public static final AcOpenVerifyAgent a = new AcOpenVerifyAgent();
    }

    private AcVerifyResultData createErrorResult(ResponseEnum responseEnum, VerifyParam verifyParam) {
        AcVerifyResultData acVerifyResultData = new AcVerifyResultData();
        acVerifyResultData.setCode(responseEnum.getCode());
        acVerifyResultData.setMsg(responseEnum.getRemark());
        acVerifyResultData.setBusinessId(verifyParam.getBusinessId());
        acVerifyResultData.setRequestCode(verifyParam.getRequestCode());
        return acVerifyResultData;
    }

    public static AcOpenVerifyAgent getInstance() {
        return b.a;
    }

    @Override // com.oplus.aiunit.vision.va
    public void startVerifyForResult(@NonNull Activity activity, @NonNull VerifyParam verifyParam, @NonNull VerifySysCallBack verifySysCallBack) {
        if (AcOpenAccountManager.getInstance().getConfig() == null) {
            AcLogUtil.i(TAG, "config == null");
            verifySysCallBack.callBack(createErrorResult(ResponseEnum.ERROR_NOT_SDK_CONFIG, verifyParam));
            return;
        }
        AcOpenVerifyResultReceiver acOpenVerifyResultReceiver = new AcOpenVerifyResultReceiver(activity, verifySysCallBack);
        Intent intentE = lc.e(activity, "com.usercenter.action.activity.SDK_CORE_VERIFY", AcBaseTraceHelper.d(verifyParam.getAppI()), "account_verify");
        intentE.putExtra("sceneId", verifyParam.getBusinessId());
        intentE.putExtra("key_need_check_login_status", true);
        intentE.putExtra(AcResultHelper.KEY_SDK_RESULT_RECEIVER, acOpenVerifyResultReceiver);
        activity.startActivity(intentE);
    }

    private AcOpenVerifyAgent() {
    }
}
