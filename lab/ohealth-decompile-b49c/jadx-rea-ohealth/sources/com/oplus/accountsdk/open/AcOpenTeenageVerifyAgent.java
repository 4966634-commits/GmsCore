package com.oplus.accountsdk.open;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.account.config.AcOpenAccountConfig;
import com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.base.sdk.teenageauth.AcTeenagerVerifyResult;
import com.oplus.accountsdk.open.callback.AcOpenVerifyTeenageResultReceiver;
import com.oplus.aiunit.vision.lc;
import com.oplus.aiunit.vision.o9;
import com.oplus.aiunit.vision.ta;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;

@Keep
/* loaded from: classes11.dex */
public class AcOpenTeenageVerifyAgent implements ta {
    private static final String TAG = "AcOpenTeenageVerifyAgent";

    @Override // com.oplus.aiunit.vision.ta
    public void startTeenageVerifyForResult(Context context, String str, String str2, @NonNull o9<AcApiResponse<AcTeenagerVerifyResult>> o9Var) {
        AcOpenAccountConfig config = AcOpenAccountManager.getInstance().getConfig();
        if (config == null) {
            AcLogUtil.i(TAG, "config == null");
            ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_SDK_CONFIG;
            o9Var.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null));
            return;
        }
        Intent intentE = lc.e(context, "com.usercenter.action.activity.SDK_CORE_VERIFY_TEENAGE", AcBaseTraceHelper.d(config.getAppI()), "verify_teenage");
        intentE.putExtra("key_need_check_login_status", true);
        intentE.putExtra("sceneId", str2);
        intentE.putExtra(AcResultHelper.KEY_SDK_RESULT_RECEIVER, new AcOpenVerifyTeenageResultReceiver(new Handler(Looper.getMainLooper()), o9Var));
        try {
            context.startActivity(intentE);
        } catch (Exception e) {
            AcLogUtil.e(TAG, "startActivity error " + e.getLocalizedMessage());
            o9Var.call(new AcApiResponse<>(ResponseEnum.ERROR_JUMP_UNKNOWN.getCode(), ResponseEnum.ERROR_JUMP_UNKNOWN.getRemark(), null));
        }
    }
}
