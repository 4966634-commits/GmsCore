package com.google.android.libraries.wear.companion.bondloss.receiver;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.OpenForTesting;
import androidx.core.content.IntentCompat;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.android.gms.internal.wear_companion.zzbhg;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.bondloss.BondLossEvent;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@OpenForTesting
/* loaded from: classes4.dex */
public final class zzf extends BroadcastReceiver {
    public static final zze zza = new zze(null);
    private static final String zze;
    private final Context zzb;
    private final WatchApi zzc;
    private long zzd;
    private final zzbhg zzf;

    static {
        String strZzb = zzbne.zzb("BondStateChangedRcvr");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzf(Context appContext, zzbhg clock, WatchApi watchApi) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        this.zzb = appContext;
        this.zzf = clock;
        this.zzc = watchApi;
        this.zzd = -1L;
    }

    private final void zza(BluetoothDevice bluetoothDevice, boolean z, int i, int i2) {
        long epochMilli = Instant.now().toEpochMilli();
        if (epochMilli - this.zzd < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            String str = zze;
            if (Log.isLoggable(str, 4)) {
                long j = this.zzd;
                StringBuilder sb = new StringBuilder(String.valueOf(epochMilli).length() + 69 + String.valueOf(j).length());
                sb.append("Ignoring duplicate unbond event at timestamp ");
                sb.append(epochMilli);
                sb.append(", previous event was at ");
                sb.append(j);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
                return;
            }
            return;
        }
        this.zzd = epochMilli;
        String str2 = zze;
        if (Log.isLoggable(str2, 4)) {
            String address = bluetoothDevice.getAddress();
            StringBuilder sb2 = new StringBuilder(String.valueOf(address).length() + 57 + String.valueOf(i).length());
            sb2.append("Unbond event detected for BT address ");
            sb2.append(address);
            sb2.append(", previousBondState=");
            sb2.append(i);
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        List listZzb = zzb();
        if (listZzb.contains(bluetoothDevice.getAddress())) {
            BondLossEvent bondLossEvent = new BondLossEvent(bluetoothDevice, i, i2 == 12, z, Instant.now().toEpochMilli());
            Context context = this.zzb;
            Intent intent = new Intent(context, (Class<?>) AppProcessBondLossReceiver.class);
            intent.setAction("com.google.android.libraries.wear.companion.bondloss.BOND_LOSS_DETECTED");
            intent.putExtra("com.google.android.libraries.wear.companion.bondloss.BOND_LOSS_EVENT_EXTRA", bondLossEvent);
            context.sendBroadcast(intent);
            return;
        }
        if (Log.isLoggable(str2, 4)) {
            String address2 = bluetoothDevice.getAddress();
            StringBuilder sb3 = new StringBuilder(String.valueOf(address2).length() + 47 + String.valueOf(listZzb).length());
            sb3.append("App is not paired to ");
            sb3.append(address2);
            sb3.append(". Only paired watches are ");
            sb3.append(listZzb);
            Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - str2.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str2, it3.next());
            }
        }
    }

    private final List zzb() {
        List listEmptyList;
        Result<List<Watch>, WatchApi.PairedWatchesError> currentValue = this.zzc.getPairedWatches().getCurrentValue();
        if (currentValue != null) {
            Object zza2 = currentValue.getZza();
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza2);
            if (objM4798errorOrNullimpl == null) {
                listEmptyList = new ArrayList();
                Iterator it = ((List) zza2).iterator();
                while (it.hasNext()) {
                    String strOrNull = ((Watch) it.next()).getMacAddress().orNull();
                    if (strOrNull != null) {
                        listEmptyList.add(strOrNull);
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList != null) {
                return listEmptyList;
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.bluetooth.device.action.BOND_STATE_CHANGED")) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) IntentCompat.getParcelableExtra(intent, "android.bluetooth.device.extra.DEVICE", BluetoothDevice.class);
            if (bluetoothDevice == null) {
                String str = zze;
                if (Log.isLoggable(str, 5)) {
                    Iterator<String> it = StringsKt.chunked("Received bond state changed event, but with null bluetooth device", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str, it.next());
                    }
                    return;
                }
                return;
            }
            int intExtra = intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", 10);
            int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10);
            if (intExtra == 12) {
                if (intExtra2 == 10) {
                    int intExtra3 = intent.getIntExtra("android.bluetooth.device.extra.REASON", -1);
                    String str2 = zze;
                    if (Log.isLoggable(str2, 5)) {
                        StringBuilder sb = new StringBuilder(String.valueOf(intExtra3).length() + 42);
                        sb.append("Bond lost! Bond loss detected, for reason ");
                        sb.append(intExtra3);
                        Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                        while (it2.hasNext()) {
                            Log.w(str2, it2.next());
                        }
                    }
                    zza(bluetoothDevice, intExtra3 == 9, 12, 10);
                    return;
                }
                intExtra = 12;
            }
            if (intExtra2 == 12) {
                String str3 = zze;
                if (Log.isLoggable(str3, 4)) {
                    Iterator<String> it3 = StringsKt.chunked("Re-Bond detected", 4064 - str3.length()).iterator();
                    while (it3.hasNext()) {
                        Log.i(str3, it3.next());
                    }
                }
                zza(bluetoothDevice, false, intExtra, 12);
            }
        }
    }
}
