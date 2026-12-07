package com.heytap.wearable.watch.weather;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.wearable.watch.weather.WeatherMessageHandler;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.hep;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.vki;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

@Route(path = "/interconnection/weather")
/* loaded from: classes7.dex */
public class WeatherMessageHandler extends DMIMessageHandler {
    public static /* synthetic */ void i4(MessageEvent messageEvent, vki vkiVar) {
        hep.C().R(messageEvent);
        vkiVar.onSuccess(Boolean.TRUE);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(String str, final MessageEvent messageEvent) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.xdp
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) {
                WeatherMessageHandler.i4(messageEvent, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).v();
    }
}
