package com.heytap.device.data.sporthealth.receive;

import android.content.Context;
import android.content.Intent;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.protocol.workout.WorkoutProto$MotionState;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public class n implements o {
    @Override // com.heytap.device.data.sporthealth.receive.o
    public List<o.a> U9() {
        return Collections.singletonList(o.a.a(4, 34));
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        f2b.o("MsgProcessor", "On receive device motion changed, msg=" + messageEvent);
        try {
            WorkoutProto$MotionState from = WorkoutProto$MotionState.parseFrom(messageEvent.getData());
            Intent intent = new Intent();
            intent.setAction("action_device_motion_state_changed");
            intent.putExtra("key_motion_state", from.getState());
            Context contextA = jf8.a();
            intent.setPackage(contextA.getPackageName());
            contextA.sendBroadcast(intent);
            f2b.o("MsgProcessor", "Send device motion state changed broadcast, MotionState=" + from.getState());
        } catch (InvalidProtocolBufferException unused) {
            f2b.o("MsgProcessor", "Parse motion state msg error");
        }
    }
}
