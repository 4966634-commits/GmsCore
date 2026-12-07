package com.heytap.health.telecom;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.oplus.aiunit.vision.nie;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

@Route(path = "/telecom/phonetelecom")
/* loaded from: classes11.dex */
public class PhoneTelecomHandler extends DMIMessageHandler {
    public nie i;

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void B3(tq5 tq5Var, String str, MessageEvent messageEvent) {
        this.i.f(str, messageEvent);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void J2(Context context) {
        this.i = nie.d(context);
    }
}
