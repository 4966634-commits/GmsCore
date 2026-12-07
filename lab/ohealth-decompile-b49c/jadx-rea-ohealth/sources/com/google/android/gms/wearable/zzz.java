package com.google.android.gms.wearable;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzz implements ServiceConnection {
    public /* synthetic */ zzz(WearableListenerService wearableListenerService, byte[] bArr) {
        Objects.requireNonNull(wearableListenerService);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
