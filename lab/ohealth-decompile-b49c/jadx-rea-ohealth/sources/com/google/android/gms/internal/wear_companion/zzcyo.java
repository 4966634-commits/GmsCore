package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.database.wear.WearDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcyo implements zzjsm {
    private final zzcyk zza;
    private final zzjss zzb;

    private zzcyo(zzcyk zzcykVar, zzjss zzjssVar) {
        this.zza = zzcykVar;
        this.zzb = zzjssVar;
    }

    public static zzcyo zzc(zzcyk zzcykVar, zzjss zzjssVar) {
        return new zzcyo(zzcykVar, zzjssVar);
    }

    public static zzfcn zzd(zzcyk zzcykVar, WearDatabase wearDatabase) {
        Intrinsics.checkNotNullParameter(wearDatabase, "wearDatabase");
        zzfcn zzfcnVarZza = wearDatabase.zza();
        zzjsr.zzb(zzfcnVarZza);
        return zzfcnVarZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfcn zzb() {
        return zzd(this.zza, (WearDatabase) this.zzb.zzb());
    }
}
