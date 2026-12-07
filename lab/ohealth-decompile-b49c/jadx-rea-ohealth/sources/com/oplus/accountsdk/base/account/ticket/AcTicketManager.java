package com.oplus.accountsdk.base.account.ticket;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.account.ticket.api.bean.AcTicketResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.ua;
import com.oplus.aiunit.vision.ui;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;

@Keep
/* loaded from: classes11.dex */
public class AcTicketManager {
    private static final String TAG = "AcTicketManager";
    private static volatile ua sIdAgent;
    private static volatile ua sOpenAgent;

    private AcTicketManager() {
    }

    @NonNull
    @WorkerThread
    public static AcApiResponse<AcTicketResponse> generateTicket(@NonNull Context context, @NonNull AcTicketParam acTicketParam) {
        return generateTicket(context, acTicketParam, false);
    }

    private static synchronized ua getAgent(boolean z) {
        try {
            AcLogUtil.d(TAG, "getAgent isOpen=" + z);
            if (z) {
                if (sOpenAgent == null) {
                    sOpenAgent = (ua) ui.a("com.oplus.accountsdk.open.AcOpenTicketManager", ua.class);
                }
                return sOpenAgent;
            }
            if (sIdAgent == null) {
                sIdAgent = (ua) ui.a("com.oplus.accountsdk.service.account.ticket.AcIdTicketManager", ua.class);
            }
            return sIdAgent;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NonNull
    @WorkerThread
    public static AcApiResponse<AcTicketResponse> generateTicket(@NonNull Context context, @NonNull AcTicketParam acTicketParam, boolean z) {
        AcLogUtil.i(TAG, "generateTicket start, isOpen=" + z);
        ua agent = getAgent(z);
        if (agent != null) {
            return agent.generateTicket(context, acTicketParam);
        }
        AcLogUtil.e(TAG, "agent is null, isOpen=" + z);
        return new AcApiResponse<>(ResponseEnum.ERROR_NOT_TICKET_AGENT, null);
    }
}
