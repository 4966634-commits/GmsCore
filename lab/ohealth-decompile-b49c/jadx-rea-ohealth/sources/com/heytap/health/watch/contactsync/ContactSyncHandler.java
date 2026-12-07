package com.heytap.health.watch.contactsync;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

@Route(path = "/contactsync/sync")
/* loaded from: classes2.dex */
public class ContactSyncHandler extends DMIMessageHandler {
    public a i;

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void J2(Context context) {
        this.i = a.t(context);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(String str, MessageEvent messageEvent) {
        this.i.D(str, messageEvent);
    }
}
