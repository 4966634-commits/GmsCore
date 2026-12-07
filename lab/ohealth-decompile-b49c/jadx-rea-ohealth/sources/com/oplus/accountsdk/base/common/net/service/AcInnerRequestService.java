package com.oplus.accountsdk.base.common.net.service;

import androidx.annotation.Keep;
import com.oplus.account.netrequest.annotation.AcIgnoreIntercept;
import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import com.oplus.accountsdk.base.common.net.data.AcGetInitHostResponse;
import com.oplus.aiunit.vision.bo2;
import com.oplus.aiunit.vision.nj;
import com.oplus.aiunit.vision.q9;
import com.oplus.aiunit.vision.x1e;

@Keep
/* loaded from: classes11.dex */
public interface AcInnerRequestService {
    @x1e("/config/domain-config")
    @AcIgnoreIntercept({nj.class})
    @AcNeedEncrypt(version = "v1")
    bo2<q9<AcGetInitHostResponse, Object>> requestInitHostConfig();
}
