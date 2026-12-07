package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes3.dex */
public final class zzfuh extends BluetoothGattCallback {
    final /* synthetic */ zzfut zza;

    public zzfuh(zzfut zzfutVar) {
        this.zza = zzfutVar;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    @SuppressLint({"MissingPermission"})
    public final void onConnectionStateChange(BluetoothGatt gatt, int i, int i2) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        zzfut zzfutVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzfutVar.zzh, null, null, new zzfue(zzfutVar, i2, gatt, i, null), 3, null);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServiceChanged(BluetoothGatt gatt) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        zzfut zzfutVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzfutVar.zzh, null, null, new zzfuf(zzfutVar, gatt, null), 3, null);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(BluetoothGatt gatt, int i) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        zzfut zzfutVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzfutVar.zzh, null, null, new zzfug(zzfutVar, gatt, i, null), 3, null);
    }
}
