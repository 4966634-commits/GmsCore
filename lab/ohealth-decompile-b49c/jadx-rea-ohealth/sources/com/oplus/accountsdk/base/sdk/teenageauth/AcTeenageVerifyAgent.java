package com.oplus.accountsdk.base.sdk.teenageauth;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.common.constants.AcBaseResponseEnum;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.o9;
import com.oplus.aiunit.vision.ta;
import com.oplus.aiunit.vision.ui;

@Keep
/* loaded from: classes11.dex */
public class AcTeenageVerifyAgent {
    private static final String TAG = "AcTeenageVerifyAgent";
    private static volatile ta sIDTeenageAgent;
    private static volatile ta sOpenTeenageAgent;

    private static synchronized ta getAgent(boolean z) {
        try {
            AcLogUtil.e(TAG, "getOAuthAgent isOpen " + z);
            if (z) {
                if (sOpenTeenageAgent == null) {
                    sOpenTeenageAgent = (ta) ui.a("com.oplus.accountsdk.open.AcOpenTeenageVerifyAgent", ta.class);
                }
                return sOpenTeenageAgent;
            }
            if (sIDTeenageAgent == null) {
                sIDTeenageAgent = (ta) ui.a("com.oplus.accountsdk.service.sdk.teenageauth.AcIDTeenageVerifyAgent", ta.class);
            }
            return sIDTeenageAgent;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void startTeenageVerifyForResult(Context context, String str, String str2, @NonNull o9<AcApiResponse<AcTeenagerVerifyResult>> o9Var) {
        startTeenageVerifyForResult(context, str, str2, o9Var, false);
    }

    public static void startTeenageVerifyForResult(Context context, String str, String str2, @NonNull o9<AcApiResponse<AcTeenagerVerifyResult>> o9Var, boolean z) {
        AcLogUtil.i(TAG, "startOperateVerify");
        ta agent = getAgent(z);
        if (agent != null) {
            agent.startTeenageVerifyForResult(context, str, str2, o9Var);
            return;
        }
        AcBaseResponseEnum acBaseResponseEnum = AcBaseResponseEnum.ERROR_NOT_TEENAGE_VERIFY_AGENT;
        o9Var.call(new AcApiResponse<>(acBaseResponseEnum.getCode(), acBaseResponseEnum.getRemark(), null));
        AcLogUtil.e(TAG, "not supprot teenage verify");
    }
}
