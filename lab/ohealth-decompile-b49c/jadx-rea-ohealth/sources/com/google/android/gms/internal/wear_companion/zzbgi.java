package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.dzq;
import com.oplus.aiunit.vision.gsr;
import java.util.List;
import java.util.Optional;

/* loaded from: classes3.dex */
public final class zzbgi implements zzbgf {
    private final dzq zza;
    private final com.google.android.clockwork.common.crossstackloggerlib.loggerimpl.zza zzb;

    public zzbgi(dzq dzqVar, gsr gsrVar, List list, com.google.android.clockwork.common.crossstackloggerlib.loggerimpl.zza zzaVar) {
        this.zza = dzqVar;
        this.zzb = zzaVar;
        dzqVar.a(gsrVar, list, zzaVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zza(zzbgt zzbgtVar, String str, String str2) {
        zzc(zzbgtVar, new zzbgh(null, str), "");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zzb(zzbgt zzbgtVar, String str) {
        zzc(zzbgtVar, new zzbgh(null, str), "");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zzc(zzbgt zzbgtVar, zzbgh zzbghVar, String str) {
        this.zza.b(this.zzb, zzbgtVar, zzbghVar.zza(), zzbghVar.zzb(), str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zzd(zzbgt zzbgtVar, zzbgh zzbghVar) {
        zzc(zzbgtVar, zzbghVar, "");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zze(String str) {
        this.zza.c(this.zzb, str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final Optional zzf() {
        return this.zza.d(this.zzb);
    }
}
