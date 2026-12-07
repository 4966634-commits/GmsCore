package com.heytap.health.watch.music.control;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.oplus.aiunit.vision.imc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

@Route(path = "/music/control")
/* loaded from: classes2.dex */
public class MusicControlHandler extends DMIMessageHandler {
    public imc i;

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void J2(Context context) {
        this.i = imc.a();
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(String str, MessageEvent messageEvent) {
        this.i.f(str, messageEvent);
    }
}
