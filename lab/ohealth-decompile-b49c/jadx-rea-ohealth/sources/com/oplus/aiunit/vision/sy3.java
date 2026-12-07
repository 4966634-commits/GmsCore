package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;

/* loaded from: classes12.dex */
public class sy3 {
    public void a(@NonNull DeviceInfo deviceInfo) {
        r6p.a("ConnectionStateListener", "onConnected: MAC:" + d7b.a(deviceInfo.getNodeId()));
    }

    public void b(@NonNull DeviceInfo deviceInfo, int i) {
        r6p.a("ConnectionStateListener", "onConnectedFail: MAC:" + d7b.a(deviceInfo.getNodeId()) + " reason:" + i);
    }

    public void c(@NonNull DeviceInfo deviceInfo) {
        r6p.a("ConnectionStateListener", "onConnecting: MAC:" + d7b.a(deviceInfo.getNodeId()));
    }

    public void d(@NonNull DeviceInfo deviceInfo, int i) {
        r6p.a("ConnectionStateListener", "onDisconnected: MAC:" + d7b.a(deviceInfo.getNodeId()) + " reason:" + i);
    }
}
