package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothDevice;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
final /* synthetic */ class zzgji implements Function0 {
    private final /* synthetic */ BluetoothDevice zza;
    private final /* synthetic */ boolean zzb;

    public /* synthetic */ zzgji(BluetoothDevice bluetoothDevice, boolean z) {
        this.zza = bluetoothDevice;
        this.zzb = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        zzgjf zzgjfVar = zzgke.zza;
        BluetoothDevice bluetoothDevice = this.zza;
        int length = String.valueOf(bluetoothDevice).length();
        boolean z = this.zzb;
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(z).length());
        sb.append("createSetupEngineBuilder, watch: ");
        sb.append(bluetoothDevice);
        sb.append(", isPhoneSwitching: ");
        sb.append(z);
        return sb.toString();
    }
}
