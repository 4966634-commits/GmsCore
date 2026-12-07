package com.oplus.accountsdk.open;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.account.ticket.AcTicketParam;
import com.oplus.accountsdk.base.account.ticket.api.bean.AcTicketResponse;
import com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.bk;
import com.oplus.aiunit.vision.qg;
import com.oplus.aiunit.vision.ua;
import com.oplus.aiunit.vision.zj;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;

@Keep
/* loaded from: classes11.dex */
public class AcOpenTicketManager implements ua {
    private static final String TAG = "AcOpenTicketManager";
    private static final bk sTicketApi = new bk();

    @Override // com.oplus.aiunit.vision.ua
    @NonNull
    @WorkerThread
    public AcApiResponse<AcTicketResponse> generateTicket(@NonNull Context context, @NonNull AcTicketParam acTicketParam) {
        String strD = AcBaseTraceHelper.d(acTicketParam.getAppK());
        AcLogUtil.i(TAG, "generateTicket start", strD);
        if (AcOpenAccountManager.getInstance().getConfig() == null) {
            AcLogUtil.i(TAG, "generateTicket config == null");
            return new AcApiResponse<>(ResponseEnum.ERROR_NOT_SDK_CONFIG, null);
        }
        if (zj.a().d()) {
            AcLogUtil.e(TAG, "generateTicket error: main thread", strD);
            return new AcApiResponse<>(ResponseEnum.ERROR_RUN_IN_MAIN_THREAD, null);
        }
        AcApiResponse<AcTicketResponse> acApiResponseA = sTicketApi.a(qg.a(context), acTicketParam, strD);
        if (acApiResponseA.isSuccess() && acApiResponseA.getData() != null) {
            acApiResponseA.getData().setAccountBranchIsOp(AcOpenAccountManager.getInstance().isOverseaOnePlus());
        }
        AcLogUtil.i(TAG, "generateTicket end, code=" + acApiResponseA.getCode(), strD);
        return acApiResponseA;
    }
}
