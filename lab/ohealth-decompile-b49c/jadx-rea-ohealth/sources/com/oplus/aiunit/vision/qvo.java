package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import java.util.UUID;

/* loaded from: classes2.dex */
public class qvo {
    public static Proto.WatchFaceMessage a(String str, int i) {
        return Proto.WatchFaceMessage.newBuilder().setHeader(Proto.MessageHeader.newBuilder().setActionAnchor(str).setCommandId(i).setProtocolVersion(1).setIsAck(true).build()).build();
    }

    public static Proto.WatchFaceMessage b(int i, Proto.MessageEnhanceBody messageEnhanceBody) {
        Proto.WatchFaceMessage.Builder header = Proto.WatchFaceMessage.newBuilder().setHeader(Proto.MessageHeader.newBuilder().setActionAnchor(d()).setCommandId(i).setProtocolVersion(1).setIsAck(false).build());
        if (messageEnhanceBody != null) {
            header.setEnhanceBody(messageEnhanceBody);
        }
        return header.build();
    }

    public static Proto.WatchFaceMessage c(int i, Proto.MessageBody messageBody) {
        Proto.WatchFaceMessage.Builder header = Proto.WatchFaceMessage.newBuilder().setHeader(Proto.MessageHeader.newBuilder().setActionAnchor(d()).setCommandId(i).setIsAck(false).build());
        if (messageBody != null) {
            header.setBody(messageBody);
        }
        return header.build();
    }

    public static String d() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}
