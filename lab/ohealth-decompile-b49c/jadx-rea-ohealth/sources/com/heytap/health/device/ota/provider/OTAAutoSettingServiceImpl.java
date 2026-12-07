package com.heytap.health.device.ota.provider;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.device.ota.OTAAutoSettingService;
import com.heytap.health.device.ota.bean.OTASpBean;
import com.heytap.health.device.ota.provider.OTAAutoSettingServiceImpl;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import heytap.health.device.protocol.ota.OTAProto$Settings;

@Route(path = "/deviceota/OTAAutoSettingServiceImpl")
/* loaded from: classes10.dex */
public class OTAAutoSettingServiceImpl implements OTAAutoSettingService {
    public static /* synthetic */ void R(boolean z, String str, Boolean bool) {
        f2b.o("OTAAutoSettingServiceImpl", "send auto update state: " + z);
        lo4.devicePrimary.messageApi.b(new MessageEvent(27, 15, OTAProto$Settings.newBuilder().setOtaAutoUpdate(z ? 2 : 1).build().toByteArray()));
        OTASpBean oTASpBeanNewItem = OTASpBean.newItem(str);
        oTASpBeanNewItem.setFirstUpdate(!z);
        oTASpBeanNewItem.setAutoDownload(z);
        oTASpBeanNewItem.save();
    }

    @Override // com.heytap.health.device.ota.OTAAutoSettingService
    public void Z1(final String str, final boolean z) {
        ocd.d0(Boolean.TRUE).D0(mqh.d()).d(new a04() { // from class: com.oplus.aiunit.vision.v5d
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                OTAAutoSettingServiceImpl.R(z, str, (Boolean) obj);
            }
        });
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }
}
