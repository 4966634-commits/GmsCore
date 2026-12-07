package com.oplus.account.netrequest.service;

import androidx.annotation.Keep;
import com.oplus.account.netrequest.annotation.AcIgnoreIntercept;
import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import com.oplus.account.netrequest.bean.AcGetInitHostResponse;
import com.oplus.aiunit.vision.bo2;
import com.oplus.aiunit.vision.i9;
import com.oplus.aiunit.vision.q9;
import com.oplus.aiunit.vision.x1e;

@Keep
/* loaded from: classes4.dex */
public interface AcInnerRequestService {
    @x1e("/config/domain-config")
    @AcIgnoreIntercept({i9.class})
    @AcNeedEncrypt(version = "v1")
    bo2<q9<AcGetInitHostResponse, Object>> requestInitHostConfig();
}
