package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothServerSocket;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final class zzfsp implements Function1 {
    final /* synthetic */ BluetoothServerSocket zza;
    final /* synthetic */ zzftd zzb;

    public zzfsp(BluetoothServerSocket bluetoothServerSocket, zzftd zzftdVar) {
        this.zza = bluetoothServerSocket;
        this.zzb = zzftdVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) throws IOException {
        this.zza.close();
        this.zzb.zzg.zzb();
        return Unit.INSTANCE;
    }
}
