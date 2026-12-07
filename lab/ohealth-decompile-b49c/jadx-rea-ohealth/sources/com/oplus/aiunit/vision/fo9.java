package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.accountsdk.base.account.beans.AcAccountToken;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;

/* loaded from: classes11.dex */
public interface fo9 {
    @WorkerThread
    AcApiResponse<AcAccountInfo> getAccountInfo();

    @WorkerThread
    AcApiResponse<AcAccountToken> getAccountToken();

    @WorkerThread
    AcApiResponse<AcAccountToken> getV1Token();

    boolean isLogin();

    void login(Context context, o9<AcApiResponse<String>> o9Var);

    void login(Context context, AcLoginParam acLoginParam, o9<AcApiResponse<String>> o9Var);

    @WorkerThread
    AcApiResponse<String> refresh();
}
