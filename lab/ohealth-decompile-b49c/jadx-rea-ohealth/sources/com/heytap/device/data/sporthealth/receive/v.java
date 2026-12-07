package com.heytap.device.data.sporthealth.receive;

import android.content.Context;
import android.content.Intent;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.protocol.fitness.FitnessProto$IntRequest;
import com.heytap.health.protocol.fitness.FitnessProto$SleepStateChangeNotify;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gz0;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.pcj;
import com.oplus.aiunit.vision.u1;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Collections;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class v implements o {
    @Override // com.heytap.device.data.sporthealth.receive.o
    public List<o.a> U9() {
        return Collections.singletonList(o.a.a(5, 32));
    }

    public final void a(FitnessProto$SleepStateChangeNotify fitnessProto$SleepStateChangeNotify) {
        Context contextA = jf8.a();
        Intent intent = new Intent("action_broadcast_device_sleep_wakeup");
        intent.putExtra("KEY_SLEEP_START_TIME", fitnessProto$SleepStateChangeNotify.getStartTime());
        intent.putExtra("KEY_SLEEP_END_TIME", fitnessProto$SleepStateChangeNotify.getEndTime());
        intent.setPackage(contextA.getPackageName());
        contextA.sendBroadcast(intent);
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        FitnessProto$SleepStateChangeNotify from = null;
        try {
            from = FitnessProto$SleepStateChangeNotify.parseFrom(messageEvent.getData());
            if (from.getState() == 0 || from.getState() == 2) {
                f2b.o("MsgProcessor", "Receive device notify wake up, then pull sleep data from device");
                ((IDataSyncService) u1.c().g(IDataSyncService.class)).b0(2, 3, 2, 6, 4, 23, 21, 15);
                a(from);
            }
            if (pcj.u()) {
                f2b.o("MsgProcessor", "On received sleep state msg, state=" + from);
                com.heytap.device.sleep.b.i().k(from);
            }
        } catch (InvalidProtocolBufferException e) {
            f2b.g("MsgProcessor", "Parse sleep state msg fail=" + e);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Receive sleep state changed msg, state=");
        sb.append(from != null ? Integer.valueOf(from.getState()) : AbstractJsonLexerKt.NULL);
        f2b.o("MsgProcessor", sb.toString());
        gz0.s().K(new MessageEvent(5, 32, FitnessProto$IntRequest.newBuilder().setValue(100000).build().toByteArray()));
    }
}
