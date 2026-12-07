package com.heytap.health.watch.colorconnect.client;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.health.watch.colorconnect.client.MessageReceiveClient;
import com.heytap.health.watch.colorconnect.event.ColorConnectEventController;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.e6c;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.m5c;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.rvo;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.vki;
import com.oplus.aiunit.vision.wza;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;

@Route(path = "/watch_face/MessageReceiveClient")
/* loaded from: classes2.dex */
public class MessageReceiveClient extends DMIMessageHandler {
    public wza i;
    public ExecutorService j;

    public static /* synthetic */ void j4(Boolean bool) {
    }

    public static /* synthetic */ void l4(MessageEvent messageEvent, vki vkiVar) {
        onp.l().e(m5c.a(messageEvent));
        vkiVar.onSuccess(Boolean.TRUE);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void J2(Context context) {
        this.j = Executors.newSingleThreadExecutor();
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(String str, MessageEvent messageEvent) {
        Proto.WatchFaceMessage from;
        hnp.a("MessageReceiveClient", "onMessageReceived nodeId " + str + " messageEvent " + messageEvent);
        if (((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.o5c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                uv5 uv5Var = (uv5) obj;
                return Boolean.valueOf(uv5Var.J7() || uv5Var.F7());
            }
        })).booleanValue()) {
            hnp.a("MessageReceiveClient", "onMessageReceived current device is oneplus or band and return");
            return;
        }
        if (messageEvent == null) {
            f2b.g("MessageReceiveClient", "[onMessageReceived] --> messageEvent==null");
            return;
        }
        try {
            from = Proto.WatchFaceMessage.parseFrom(messageEvent.getData());
        } catch (Exception e) {
            hnp.b("MessageReceiveClient", "[onMessageReceived] --> Exception" + e.toString());
            from = null;
        }
        if (from == null) {
            hnp.b("MessageReceiveClient", "[onMessageReceived] --> message==null");
            return;
        }
        hnp.a("MessageReceiveClient", "[onMessageReceived] --> message " + from);
        if (from.getHeader().getProtocolVersion() == 0) {
            m4(from);
        } else {
            n4(messageEvent);
        }
    }

    public final void m4(Proto.WatchFaceMessage watchFaceMessage) {
        Proto.MessageHeader header = watchFaceMessage.getHeader();
        boolean isAck = header.getIsAck();
        String actionAnchor = header.getActionAnchor();
        if (isAck) {
            e6c.b().e(actionAnchor);
            return;
        }
        int commandId = header.getCommandId();
        e6c.b().h(rvo.a(actionAnchor, commandId));
        if (commandId == 3) {
            e6c.b().g();
        }
        if (commandId != 6) {
            ColorConnectEventController.getInstance().postEvent(watchFaceMessage);
            return;
        }
        if (this.i == null) {
            this.i = new wza(jf8.a());
        }
        this.i.e();
    }

    public final void n4(final MessageEvent messageEvent) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.p5c
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) {
                MessageReceiveClient.l4(messageEvent, vkiVar);
            }
        }).y(mqh.b(this.j)).t(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.q5c
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                MessageReceiveClient.j4((Boolean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.r5c
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.g("MessageReceiveClient", "handleProtocolV1 throwable " + ((Throwable) obj));
            }
        });
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void onDestroy() {
        ExecutorService executorService = this.j;
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        this.j.shutdown();
    }
}
