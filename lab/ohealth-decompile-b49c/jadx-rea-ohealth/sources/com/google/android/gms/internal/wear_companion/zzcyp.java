package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.database.wear.WearDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcyp implements zzjsm {
    private final zzcyk zza;
    private final zzjss zzb;

    private zzcyp(zzcyk zzcykVar, zzjss zzjssVar) {
        this.zza = zzcykVar;
        this.zzb = zzjssVar;
    }

    public static zzcyp zzc(zzcyk zzcykVar, zzjss zzjssVar) {
        return new zzcyp(zzcykVar, zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzhrv zzb() {
        WearDatabase wearDatabase = (WearDatabase) this.zzb.zzb();
        Intrinsics.checkNotNullParameter(wearDatabase, "wearDatabase");
        zzhrv zzhrvVarZzd = wearDatabase.zzd();
        zzjsr.zzb(zzhrvVarZzd);
        return zzhrvVarZzd;
    }
}
