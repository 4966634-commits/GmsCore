package com.oplus.accountsdk.open.callback;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.reflect.TypeToken;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.base.sdk.verifysystembasic.callback.VerifySysCallBack;
import com.oplus.accountsdk.base.sdk.verifysystembasic.data.AcVerifyResultData;
import com.oplus.accountsdk.open.callback.AcOpenVerifyResultReceiver;
import com.oplus.aiunit.vision.ib;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;

/* loaded from: classes11.dex */
public class AcOpenVerifyResultReceiver extends AcOpenSingleResultReceiver {
    private static final String TAG = "AcOpenVerifyReceiver";
    private final VerifySysCallBack responseCallback;

    public AcOpenVerifyResultReceiver(@NonNull Context context, @NonNull VerifySysCallBack verifySysCallBack) {
        super(context);
        this.responseCallback = verifySysCallBack;
    }

    public static /* synthetic */ void a(AcOpenVerifyResultReceiver acOpenVerifyResultReceiver) {
        acOpenVerifyResultReceiver.getClass();
        acOpenVerifyResultReceiver.callbackError(ResponseEnum.VERIFY_RESULT_CODE_FAILED.getCode(), "verify data parse failed");
    }

    public static /* synthetic */ void b(AcOpenVerifyResultReceiver acOpenVerifyResultReceiver) {
        acOpenVerifyResultReceiver.getClass();
        acOpenVerifyResultReceiver.callbackError(ResponseEnum.VERIFY_RESULT_CODE_FAILED.getCode(), "ticket is null");
    }

    private void callbackError(int i, String str) {
        if (this.responseCallback == null) {
            AcLogUtil.w(TAG, "callbackError: callback is null");
            return;
        }
        AcVerifyResultData acVerifyResultData = new AcVerifyResultData();
        acVerifyResultData.setCode(i);
        acVerifyResultData.setMsg(str);
        this.responseCallback.callBack(acVerifyResultData);
    }

    public static /* synthetic */ void d(AcOpenVerifyResultReceiver acOpenVerifyResultReceiver, String str) {
        acOpenVerifyResultReceiver.getClass();
        acOpenVerifyResultReceiver.callbackError(ResponseEnum.VERIFY_RESULT_CODE_FAILED.getCode(), str);
    }

    public static /* synthetic */ void e(AcOpenVerifyResultReceiver acOpenVerifyResultReceiver) {
        acOpenVerifyResultReceiver.getClass();
        acOpenVerifyResultReceiver.callbackError(ResponseEnum.VERIFY_RESULT_CODE_FAILED.getCode(), "result parse failed");
    }

    public static /* synthetic */ void f(AcOpenVerifyResultReceiver acOpenVerifyResultReceiver) {
        acOpenVerifyResultReceiver.getClass();
        ResponseEnum responseEnum = ResponseEnum.VERIFY_RESULT_CODE_CANCEL;
        acOpenVerifyResultReceiver.callbackError(responseEnum.getCode(), responseEnum.getRemark());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleVerifyResult(AcVerifyResultData acVerifyResultData) {
        if (this.responseCallback == null) {
            AcLogUtil.w(TAG, "handleVerifyResult: callback is null");
        } else if (acVerifyResultData != null) {
            AcLogUtil.i(TAG, "handleVerifyResult: verify success");
            this.responseCallback.callBack(acVerifyResultData);
        } else {
            AcLogUtil.e(TAG, "handleVerifyResult: parse verify data failed");
            callbackError(ResponseEnum.VERIFY_RESULT_CODE_FAILED.getCode(), "verify data parse failed");
        }
    }

    @Override // com.oplus.accountsdk.open.callback.AcOpenSingleResultReceiver
    @NonNull
    public String getLogTag() {
        return TAG;
    }

    @Override // com.oplus.accountsdk.open.callback.AcOpenSingleResultReceiver
    @Nullable
    public Runnable handleResultOnce(int i, Bundle bundle) {
        AcLogUtil.i(TAG, "onReceiveResult, resultCode=" + i);
        if (i == 0) {
            return new Runnable() { // from class: com.oplus.aiunit.vision.nh
                @Override // java.lang.Runnable
                public final void run() {
                    AcOpenVerifyResultReceiver.f(this.i);
                }
            };
        }
        AcApiResponse acApiResponse = (AcApiResponse) ib.b(bundle != null ? bundle.getString("data") : null, new TypeToken<AcApiResponse<String>>() { // from class: com.oplus.accountsdk.open.callback.AcOpenVerifyResultReceiver.1
        });
        if (acApiResponse == null) {
            AcLogUtil.e(TAG, "handleResultOnce: parse AcApiResponse failed");
            return new Runnable() { // from class: com.oplus.aiunit.vision.oh
                @Override // java.lang.Runnable
                public final void run() {
                    AcOpenVerifyResultReceiver.e(this.i);
                }
            };
        }
        if (!acApiResponse.isSuccess()) {
            final String remark = TextUtils.isEmpty(acApiResponse.getMsg()) ? ResponseEnum.VERIFY_RESULT_CODE_FAILED.getRemark() : acApiResponse.getMsg();
            AcLogUtil.e(TAG, "handleResultOnce: api error, code=" + acApiResponse.getCode() + ", msg=" + remark);
            return new Runnable() { // from class: com.oplus.aiunit.vision.ph
                @Override // java.lang.Runnable
                public final void run() {
                    AcOpenVerifyResultReceiver.d(this.i, remark);
                }
            };
        }
        String str = (String) acApiResponse.getData();
        final AcVerifyResultData acVerifyResultData = (AcVerifyResultData) ib.c(str, AcVerifyResultData.class);
        if (acVerifyResultData == null) {
            AcLogUtil.e(TAG, "handleResultOnce: verify payload null or parse failed, dataEmpty=" + TextUtils.isEmpty(str));
            return new Runnable() { // from class: com.oplus.aiunit.vision.qh
                @Override // java.lang.Runnable
                public final void run() {
                    AcOpenVerifyResultReceiver.a(this.i);
                }
            };
        }
        if (TextUtils.isEmpty(acVerifyResultData.getTicket())) {
            AcLogUtil.e(TAG, "handleResultOnce: ticket is empty");
            return new Runnable() { // from class: com.oplus.aiunit.vision.rh
                @Override // java.lang.Runnable
                public final void run() {
                    AcOpenVerifyResultReceiver.b(this.i);
                }
            };
        }
        acVerifyResultData.setCode(ResponseEnum.SUCCESS.getCode());
        return new Runnable() { // from class: com.oplus.aiunit.vision.sh
            @Override // java.lang.Runnable
            public final void run() {
                this.i.handleVerifyResult(acVerifyResultData);
            }
        };
    }
}
