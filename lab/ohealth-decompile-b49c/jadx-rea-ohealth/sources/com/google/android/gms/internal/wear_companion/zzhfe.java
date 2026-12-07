package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
public final class zzhfe extends BroadcastReceiver {
    final /* synthetic */ zzhfn zza;
    final /* synthetic */ CancellableContinuation zzb;

    public zzhfe(zzhfn zzhfnVar, CancellableContinuation cancellableContinuation) {
        this.zza = zzhfnVar;
        this.zzb = cancellableContinuation;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        if (bluetoothDevice != null) {
            if (Intrinsics.areEqual(bluetoothDevice.getAddress(), this.zza.zza().zzb())) {
                int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10);
                zzhfn.zzo.zzi(new zzhfb(intExtra));
                if (intExtra == 10) {
                    zzhfn.zzo.zzg(zzhfc.zza);
                    this.zzb.resume((CancellableContinuation) SuccessOrFailure.SUCCESS, (Function1<? super Throwable, Unit>) zzhfd.zza);
                    context.unregisterReceiver(this);
                }
            }
        }
    }
}
