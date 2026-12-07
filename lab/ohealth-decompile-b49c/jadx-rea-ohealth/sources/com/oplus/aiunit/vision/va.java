package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.oplus.accountsdk.base.sdk.verifysystembasic.callback.VerifySysCallBack;
import com.oplus.accountsdk.base.sdk.verifysystembasic.data.VerifyParam;

/* loaded from: classes11.dex */
public interface va {
    void startVerifyForResult(@NonNull Activity activity, @NonNull VerifyParam verifyParam, @NonNull VerifySysCallBack verifySysCallBack);
}
