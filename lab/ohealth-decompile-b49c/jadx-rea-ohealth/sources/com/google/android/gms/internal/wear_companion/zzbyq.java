package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.core.content.IntentCompat;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzbyq extends BroadcastReceiver {
    final /* synthetic */ String zza;
    final /* synthetic */ ProducerScope zzb;

    public zzbyq(String str, ProducerScope producerScope) {
        this.zza = str;
        this.zzb = producerScope;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String str = zzbyw.zzh;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("ACTION_BOND_STATE_CHANGED received.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        BluetoothDevice bluetoothDevice = (BluetoothDevice) IntentCompat.getParcelableExtra(intent, "android.bluetooth.device.extra.DEVICE", BluetoothDevice.class);
        if (bluetoothDevice != null) {
            if (Intrinsics.areEqual(bluetoothDevice.getAddress(), this.zza)) {
                Object objTrySendBlocking = ChannelsKt.trySendBlocking(this.zzb, new zzbyc(intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10), intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", 10)));
                if (objTrySendBlocking instanceof ChannelResult.Failed) {
                    ChannelResult.m6382exceptionOrNullimpl(objTrySendBlocking);
                    String str2 = zzbyw.zzh;
                    if (Log.isLoggable(str2, 5)) {
                        Iterator<String> it2 = StringsKt.chunked("Failed to send bond state change", 4064 - str2.length()).iterator();
                        while (it2.hasNext()) {
                            Log.w(str2, it2.next());
                        }
                    }
                }
            }
        }
    }
}
