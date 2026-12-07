package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbzn implements zzjsm {
    private final zzjss zza;

    private zzbzn(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbzn zzc(zzjss zzjssVar) {
        return new zzbzn(zzjssVar);
    }

    public static BluetoothAdapter zzd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BluetoothAdapter adapter = ((BluetoothManager) context.getSystemService(BluetoothManager.class)).getAdapter();
        Intrinsics.checkNotNullExpressionValue(adapter, "getAdapter(...)");
        zzjsr.zzb(adapter);
        return adapter;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final BluetoothAdapter zzb() {
        return zzd((Context) this.zza.zzb());
    }
}
