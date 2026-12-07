package com.oplus.accountsdk.base.sdk.verifysystembasic;

import android.app.Activity;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.oplus.accountsdk.base.common.constants.AcBaseResponseEnum;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.base.sdk.verifysystembasic.callback.VerifySysCallBack;
import com.oplus.accountsdk.base.sdk.verifysystembasic.data.AcVerifyResultData;
import com.oplus.accountsdk.base.sdk.verifysystembasic.data.VerifyParam;
import com.oplus.aiunit.vision.ui;
import com.oplus.aiunit.vision.va;

@Keep
/* loaded from: classes11.dex */
public class AcVerifyAgent {
    private static final String TAG = "AcVerifyAgent";
    private static volatile va sIDOVerifyAgent;
    private static volatile va sOpenVerifyAgent;

    private static synchronized va getAgent(boolean z) {
        try {
            AcLogUtil.e(TAG, "getVerifyAgent isOpen " + z);
            if (z) {
                if (sOpenVerifyAgent == null) {
                    sOpenVerifyAgent = (va) ui.a("com.oplus.accountsdk.open.AcOpenVerifyAgent", va.class);
                }
                return sOpenVerifyAgent;
            }
            if (sIDOVerifyAgent == null) {
                sIDOVerifyAgent = (va) ui.a("com.oplus.accountsdk.service.sdk.verifysystembasic.AcIDVerifyAgent", va.class);
            }
            return sIDOVerifyAgent;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void startVerifyForResult(@NonNull Activity activity, @NonNull VerifyParam verifyParam, @NonNull VerifySysCallBack verifySysCallBack) {
        startVerifyForResult(activity, verifyParam, verifySysCallBack, false);
    }

    public static void startVerifyForResult(@NonNull Activity activity, @NonNull VerifyParam verifyParam, @NonNull VerifySysCallBack verifySysCallBack, boolean z) {
        AcLogUtil.i(TAG, "startOperateVerify");
        va agent = getAgent(z);
        if (agent != null) {
            agent.startVerifyForResult(activity, verifyParam, verifySysCallBack);
            return;
        }
        AcVerifyResultData acVerifyResultData = new AcVerifyResultData();
        AcBaseResponseEnum acBaseResponseEnum = AcBaseResponseEnum.ERROR_NOT_VERIFY_AGENT;
        acVerifyResultData.setCode(acBaseResponseEnum.getCode());
        acVerifyResultData.setMsg(acBaseResponseEnum.getRemark());
        acVerifyResultData.setBusinessId(verifyParam.getBusinessId());
        verifySysCallBack.callBack(acVerifyResultData);
        AcLogUtil.e(TAG, "not supprot verify");
    }
}
