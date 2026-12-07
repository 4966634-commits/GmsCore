package com.heytap.health.device_app_store.impl.connect.client;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.device_app_store.impl.connect.client.MsgReceiveClient;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.cro;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.vk0;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import org.jetbrains.annotations.NotNull;

@Route(path = "/device_app_store/WatchAppMessageReceiveClient")
/* loaded from: classes10.dex */
public class MsgReceiveClient extends DMIMessageHandler {
    public vk0 i;

    public static /* synthetic */ void j4(MessageEvent messageEvent, add addVar) {
        addVar.onNext(WatchAppProto$AppCommandMsg.parseFrom(messageEvent.getData()));
        addVar.onComplete();
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void J2(Context context) {
        this.i = vk0.e();
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(String str, MessageEvent messageEvent) {
        cro.a("WatchAppMsgReceiveClient", "[dispatchMessage] receive msg,messageEvent " + messageEvent);
        if (messageEvent == null || messageEvent.getServiceId() != 267) {
            cro.g("WatchAppMsgReceiveClient", "[onMessageReceived] --> messageEvent = null or service id is not 267");
        } else {
            l4(messageEvent);
        }
    }

    public final void l4(final MessageEvent messageEvent) {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.njc
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                MsgReceiveClient.j4(messageEvent, addVar);
            }
        }).D0(pz8.d()).h0(pz8.a()).b(o4(), n4());
    }

    public final /* synthetic */ void m4(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) throws Throwable {
        this.i.g(watchAppProto$AppCommandMsg);
    }

    @NotNull
    public final a04<Throwable> n4() {
        return new a04() { // from class: com.oplus.aiunit.vision.ojc
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                cro.g("WatchAppMsgReceiveClient", "[dispatchMessage] throwable = " + ((Throwable) obj));
            }
        };
    }

    @NotNull
    public final a04<WatchAppProto$AppCommandMsg> o4() {
        return new a04() { // from class: com.oplus.aiunit.vision.pjc
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.m4((WatchAppProto$AppCommandMsg) obj);
            }
        };
    }
}
