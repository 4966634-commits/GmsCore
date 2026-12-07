package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.sdk.teenageauth.AcTeenagerVerifyResult;

/* loaded from: classes11.dex */
public interface ta {
    void startTeenageVerifyForResult(Context context, String str, String str2, @NonNull o9<AcApiResponse<AcTeenagerVerifyResult>> o9Var);
}
