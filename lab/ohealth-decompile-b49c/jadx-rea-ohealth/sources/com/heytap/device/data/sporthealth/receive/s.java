package com.heytap.device.data.sporthealth.receive;

import android.annotation.SuppressLint;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.protocol.workout.WorkoutProto$Run3KmTime;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.n9o;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Arrays;
import java.util.List;

@SuppressLint({"CheckResult"})
/* loaded from: classes8.dex */
public class s implements o {
    @Override // com.heytap.device.data.sporthealth.receive.o
    public List<o.a> U9() {
        return Arrays.asList(o.a.a(4, 12));
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        try {
            n9o.e(WorkoutProto$Run3KmTime.parseFrom(messageEvent.getData()));
        } catch (Exception e) {
            f2b.g("Run3KmTimeProcessor", e.getMessage());
        }
    }
}
