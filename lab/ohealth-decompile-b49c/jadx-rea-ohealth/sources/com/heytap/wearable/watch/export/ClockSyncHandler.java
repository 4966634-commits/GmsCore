package com.heytap.wearable.watch.export;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.oplus.aiunit.vision.ia3;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

@Route(path = "/interconnection/syncclock")
/* loaded from: classes7.dex */
public class ClockSyncHandler extends DMIMessageHandler {
    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void B3(tq5 tq5Var, String str, MessageEvent messageEvent) {
        ia3.a.m(messageEvent);
    }
}
