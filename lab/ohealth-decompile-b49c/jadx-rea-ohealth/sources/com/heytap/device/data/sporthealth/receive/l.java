package com.heytap.device.data.sporthealth.receive;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.device.data.sporthealth.receive.k;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.sportwatch.proto.GpsData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class l implements o, k.a, up4.a {
    public final Map<String, k> i = new HashMap();
    public final k j = new k(null);

    public l() {
        lo4.devicePrimary.nodeApi.h(this);
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    public List<o.a> U9() {
        return Arrays.asList(o.a.a(25, 1), o.a.a(25, 2));
    }

    @Override // com.heytap.device.data.sporthealth.receive.k.a
    public void a(k kVar) {
        if (kVar.h() != null) {
            this.i.remove(kVar.h());
            f2b.o("LocationSession", "Remove location client when release, clientId=" + kVar.h());
        }
    }

    public final synchronized void b(GpsData.GpsConfig gpsConfig) {
        d(gpsConfig.getSessionId()).r(gpsConfig);
    }

    public final synchronized void c(GpsData.GpsSwitch gpsSwitch) {
        d(gpsSwitch.getSessionId()).s(gpsSwitch);
    }

    public final k d(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.j;
        }
        k kVar = this.i.get(str);
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k(str);
        kVar2.setOnStopListener(this);
        this.i.put(str, kVar2);
        return kVar2;
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        f2b.o("LocationSession", "On receive location msg=" + messageEvent);
        int commandId = messageEvent.getCommandId();
        if (commandId == 1) {
            try {
                b(GpsData.GpsConfig.parseFrom(messageEvent.getData()));
                return;
            } catch (InvalidProtocolBufferException e) {
                f2b.o("LocationSession", "Parse config location msg error=" + e);
                return;
            }
        }
        if (commandId != 2) {
            return;
        }
        try {
            c(GpsData.GpsSwitch.parseFrom(messageEvent.getData()));
        } catch (InvalidProtocolBufferException e2) {
            f2b.o("LocationSession", "Parse request location msg error=" + e2);
        }
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NonNull Node node) {
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NonNull Node node) {
        f2b.o("LocationSession", "On Disconnect update timeout as 10s");
        Iterator<k> it = this.i.values().iterator();
        while (it.hasNext()) {
            it.next().B(10);
        }
    }
}
