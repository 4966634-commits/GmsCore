package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.TelephonyClient;
import com.google.android.gms.wearable.Wearable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcru implements zzjsm {
    private final zzjss zza;

    private zzcru(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcru zza(zzjss zzjssVar) {
        return new zzcru(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        TelephonyClient telephonyClient = Wearable.getTelephonyClient(context);
        zzjsr.zzb(telephonyClient);
        return telephonyClient;
    }
}
