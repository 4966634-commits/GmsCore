package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes2.dex */
public class m5c {
    public static Proto.WatchFaceMessage a(MessageEvent messageEvent) {
        if (messageEvent == null) {
            hnp.b("MessageParse", "[onMessageReceived] --> messageEvent==null");
            return null;
        }
        if (messageEvent.getServiceId() != 13) {
            hnp.a("MessageParse", "[onMessageReceived] --> some other service data no need to execute");
            return null;
        }
        try {
            return Proto.WatchFaceMessage.parseFrom(messageEvent.getData());
        } catch (Exception e) {
            hnp.b("MessageParse", "[onMessageReceived] --> parse error = " + e.getMessage());
            return null;
        }
    }
}
