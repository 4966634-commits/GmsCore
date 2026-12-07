package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$MsgBody;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$MsgHeader;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$ServiceId;
import com.oplus.aiunit.vision.jp4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes10.dex */
public abstract class a7 {
    public WatchAppProto$AppCommandMsg a(@NonNull i7 i7Var) {
        WatchAppProto$MsgHeader watchAppProto$MsgHeaderBuild = WatchAppProto$MsgHeader.newBuilder().setActionAnchor(i7Var.getActionAnchor()).setProtocolVersion(i7Var.getProtocolVersion()).setCommandId(i7Var.getCommandId()).setBodyMd5(i7Var.getBodyMd5()).build();
        WatchAppProto$MsgBody msgRequestBody = i7Var.getMsgRequestBody();
        return msgRequestBody == null ? WatchAppProto$AppCommandMsg.newBuilder().setHeader(watchAppProto$MsgHeaderBuild).build() : WatchAppProto$AppCommandMsg.newBuilder().setHeader(watchAppProto$MsgHeaderBuild).setBody(msgRequestBody).build();
    }

    public void b(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg, jp4.b bVar) {
        try {
            cro.a("AbsMsgSendClient", "[sendMessage] -->  send msg = " + watchAppProto$AppCommandMsg.toString());
            lo4.devicePrimary.messageApi.d(new MessageEvent(WatchAppProto$ServiceId.SID_APP_STORE_VALUE, watchAppProto$AppCommandMsg.getHeader().getCommandId(), watchAppProto$AppCommandMsg.toByteArray()), bVar);
        } catch (Exception e) {
            cro.b("AbsMsgSendClient", "[sendMessage] --> " + e.getMessage());
        }
    }

    public <T extends i7> void c(@NonNull T t, ft9 ft9Var) {
        d(a(t), ft9Var);
    }

    public abstract void d(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg, ft9 ft9Var);
}
