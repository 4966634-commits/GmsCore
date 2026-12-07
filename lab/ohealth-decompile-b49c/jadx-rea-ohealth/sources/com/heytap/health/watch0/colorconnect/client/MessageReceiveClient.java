package com.heytap.health.watch0.colorconnect.client;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.health.watch0.colorconnect.client.MessageReceiveClient;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.l5c;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.vki;
import com.oplus.aiunit.vision.xhh;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

@Route(path = "/watch_face_oplus/MessageReceiveClient")
/* loaded from: classes2.dex */
public class MessageReceiveClient extends DMIMessageHandler {
    public static /* synthetic */ void i4(MessageEvent messageEvent, vki vkiVar) {
        rnp.j().b(l5c.a(messageEvent));
        vkiVar.onSuccess(Boolean.TRUE);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void J2(Context context) {
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(String str, final MessageEvent messageEvent) {
        hnp.a("MessageReceiveClient0", "onMessageReceived0 nodeId " + str + " messageEvent " + messageEvent);
        if (((Boolean) ur5.d(str).a(new xhh())).booleanValue()) {
            lki.f(new gli() { // from class: com.oplus.aiunit.vision.n5c
                @Override // com.oplus.aiunit.vision.gli
                public final void a(vki vkiVar) {
                    MessageReceiveClient.i4(messageEvent, vkiVar);
                }
            }).y(mqh.d()).t(mqh.d()).v();
        } else {
            hnp.a("MessageReceiveClient0", "onMessageReceived0 current device is not oneplus and return");
        }
    }
}
