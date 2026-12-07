package com.oplus.aiunit.vision;

import com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterData;
import com.heytap.wearable.music.proto.MusicProto;
import com.op.proto.BatteryInfoRequester;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes8.dex */
public class e5c {
    public static MessageEvent a(String str) {
        return new MessageEvent(1, 8, BatteryInfoRequester.BatteryInfoRequesterData.newBuilder().setDeviceBtMac(str).build().toByteArray());
    }

    public static MessageEvent b(String str, String str2) {
        int i;
        if (xim.y()) {
            f2b.c("MessageEventBuild", "current phone is linkage phone");
            i = 1;
        } else {
            i = 0;
        }
        return new MessageEvent(1, 7, DMProto$DeviceInfoRequesterData.newBuilder().setDeviceBtMac(str2).setLinkagePhone(i).setDevicePhoneNumber(str).build().toByteArray());
    }

    public static MessageEvent c(boolean z) {
        return new MessageEvent(8, 16, MusicProto.DeviceMusicControlConfig.newBuilder().setType(1).setShowControlView(z).build().toByteArray());
    }

    public static MessageEvent d() {
        return new MessageEvent(8, 16, MusicProto.DeviceMusicControlConfig.newBuilder().setType(0).build().toByteArray());
    }
}
