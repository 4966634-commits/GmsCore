package com.heytap.device.data.sporthealth.receive;

import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.protocol.fitness.FitnessProto$SPO2ManualResponse;
import com.heytap.health.protocol.fitness.FitnessProto$Spo2Data;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwj;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.gz0;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.vki;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public class w implements o {
    public static /* synthetic */ void a(MessageEvent messageEvent, String str, vki vkiVar) {
        try {
            FitnessProto$Spo2Data from = FitnessProto$Spo2Data.parseFrom(messageEvent.getData());
            boolean zA = fwj.a(from, str);
            f2b.o("MsgProcessor", "Save manual spo2 result=" + zA);
            gz0.s().K(new MessageEvent(5, 25, FitnessProto$SPO2ManualResponse.newBuilder().setStartTime(from.getStartTime()).setCode(zA ? 100000 : ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE).build().toByteArray()));
        } catch (InvalidProtocolBufferException e) {
            f2b.o("MsgProcessor", "Spo2 parse manual spo2 data fail=" + e);
        }
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    public List<o.a> U9() {
        return Collections.singletonList(o.a.a(5, 25));
    }

    public final void b(final String str, final MessageEvent messageEvent) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.kwj
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) {
                com.heytap.device.data.sporthealth.receive.w.a(messageEvent, str, vkiVar);
            }
        }).y(mqh.d()).v();
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        f2b.o("MsgProcessor", "On receive manual spo2 data");
        b(str, messageEvent);
    }
}
