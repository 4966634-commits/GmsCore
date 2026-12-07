package com.oplus.wearable.linkservice.transport.gms;

import com.google.android.gms.wearable.CapabilityInfo;
import com.google.android.gms.wearable.DataEventBuffer;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.gms.wearable.WearableListenerService;
import com.oplus.aiunit.vision.r6p;

/* loaded from: classes12.dex */
public class GMSListenerService extends WearableListenerService {
    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.CapabilityApi.CapabilityListener
    public void onCapabilityChanged(CapabilityInfo capabilityInfo) {
        super.onCapabilityChanged(capabilityInfo);
        if (capabilityInfo == null) {
            r6p.d("GMSListenerService", "onCapabilityChanged: capabilityInfo is null");
            return;
        }
        r6p.a("GMSListenerService", "onCapabilityChanged: " + capabilityInfo);
        d.f().g(capabilityInfo);
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.DataApi.DataListener
    public void onDataChanged(DataEventBuffer dataEventBuffer) {
        super.onDataChanged(dataEventBuffer);
        if (dataEventBuffer == null) {
            return;
        }
        r6p.a("GMSListenerService", "onDataChanged: " + dataEventBuffer);
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.MessageApi.MessageListener
    public void onMessageReceived(MessageEvent messageEvent) {
        super.onMessageReceived(messageEvent);
        if (messageEvent == null) {
            return;
        }
        r6p.a("GMSListenerService", "onMessageReceived: " + messageEvent);
        d.f().h(messageEvent);
    }
}
