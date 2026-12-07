package com.oplus.wearable.linkservice.transport.connect.ipc.server;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: classes12.dex */
public class IpcBtService extends Service {
    public final IpcBtAdapterImpl i = new IpcBtAdapterImpl();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.i;
    }
}
