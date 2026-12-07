package com.heytap.device.data.sporthealth.receive;

import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.protocol.fitness.FitnessProto$RemindPopUp;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.o1e;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public class u implements o {
    @Override // com.heytap.device.data.sporthealth.receive.o
    public List<o.a> U9() {
        return Collections.singletonList(o.a.a(5, 72));
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        try {
            f2b.o("SleepRestSettingProcessor", "OnMessageReceived remindPopUp=" + o1e.c(FitnessProto$RemindPopUp.parseFrom(messageEvent.getData())));
        } catch (InvalidProtocolBufferException e) {
            f2b.g("SleepRestSettingProcessor", "Parse sleep state msg fail=" + e);
        }
    }
}
