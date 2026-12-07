package com.heytap.health.watch.music.storage;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.wearable.music.proto.StorageCapacityProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jnc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

@Route(path = "/music/storage")
/* loaded from: classes2.dex */
public class StorageCapacityHandler extends DMIMessageHandler {
    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(String str, MessageEvent messageEvent) {
        if (messageEvent.getCommandId() == 29) {
            try {
                StorageCapacityProto.StorageCapacityInfo from = StorageCapacityProto.StorageCapacityInfo.parseFrom(messageEvent.getData());
                f2b.c("StorageCapacityHandler", "device storage capacity = " + from.getStorageCapacity());
                jnc.G(str).l.postValue(Integer.valueOf(from.getStorageCapacity()));
            } catch (Exception e) {
                f2b.w("StorageCapacityHandler", "StorageCapacityHandler onMessageReceived CMD_ID_STORAGE_CAPACITY_VALUE InvalidProtocolBufferException", e);
            }
        }
    }
}
