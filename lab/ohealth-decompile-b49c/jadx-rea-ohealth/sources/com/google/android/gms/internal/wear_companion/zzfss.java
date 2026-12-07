package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothServerSocket;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final class zzfss implements Function1 {
    final /* synthetic */ BluetoothServerSocket zza;

    public zzfss(BluetoothServerSocket bluetoothServerSocket) {
        this.zza = bluetoothServerSocket;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) throws IOException {
        this.zza.close();
        return Unit.INSTANCE;
    }
}
