package com.oplus.aiunit.vision;

import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import com.oplus.accountsdk.base.account.ticket.api.bean.AcTicketRequest;
import com.oplus.accountsdk.base.account.ticket.api.bean.AcTicketResponse;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import java.util.Map;

/* loaded from: classes11.dex */
public interface ak {
    @x1e("/identity/v1/ticket/generate")
    @AcNeedEncrypt
    bo2<AcSdkNetResponse<AcTicketResponse, Object>> a(@xq8 Map<String, String> map, @gy1 AcTicketRequest acTicketRequest);
}
