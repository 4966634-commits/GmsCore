package com.heytap.device.data.sporthealth.receive;

import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.protocol.fitness.FitnessProto$WearRecordData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.n1e;
import com.oplus.aiunit.vision.s4e;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public class z implements o {

    public class a implements s4e.a {
        public final /* synthetic */ FitnessProto$WearRecordData a;

        public a(FitnessProto$WearRecordData fitnessProto$WearRecordData) {
            this.a = fitnessProto$WearRecordData;
        }

        @Override // com.oplus.aiunit.vision.s4e.a
        public String a(int i) {
            return n1e.a(this.a.getData(i));
        }
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    public List<o.a> U9() {
        return Collections.singletonList(o.a.a(5, 64));
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        try {
            FitnessProto$WearRecordData from = FitnessProto$WearRecordData.parseFrom(messageEvent.getData());
            if (from == null || from.getDataCount() == 0) {
                f2b.o("MsgProcessor", "Wear record data size is 0");
            } else {
                s4e.a("MsgProcessor", "watch wear record", from.getDataCount(), 1, new a(from));
            }
        } catch (InvalidProtocolBufferException e) {
            f2b.o("MsgProcessor", "Parse wear record data error=" + e);
        }
    }
}
