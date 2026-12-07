package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.dzq;
import com.oplus.aiunit.vision.gsr;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/* loaded from: classes3.dex */
public final class zzbgj implements zzbgf {
    private static final String zzc = new UUID(0, 0).toString();
    private final dzq zza;
    private final com.google.android.clockwork.common.crossstackloggerlib.loggerimpl.zza zzb;

    public zzbgj(dzq dzqVar, gsr gsrVar, List list, com.google.android.clockwork.common.crossstackloggerlib.loggerimpl.zza zzaVar) {
        this.zza = dzqVar;
        this.zzb = zzaVar;
        dzqVar.a(gsrVar, list, zzaVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zza(zzbgt zzbgtVar, String str, String str2) {
        if (str == null) {
            str = zzc;
        }
        zzc(zzbgtVar, new zzbgh(null, str), str2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zzb(zzbgt zzbgtVar, String str) {
        if (str == null) {
            str = zzc;
        }
        zzc(zzbgtVar, new zzbgh(null, str), "");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zzc(zzbgt zzbgtVar, zzbgh zzbghVar, String str) {
        this.zza.b(this.zzb, zzbgtVar, zzbghVar.zza(), zzbghVar.zzb(), str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zzd(zzbgt zzbgtVar, zzbgh zzbghVar) {
        throw new UnsupportedOperationException("Operation not currently implemented for watch faces feature.");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final void zze(String str) {
        throw new UnsupportedOperationException("Operation not currently implemented for watch faces feature.");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgf
    public final Optional zzf() {
        throw new UnsupportedOperationException("Operation not currently implemented for watch faces feature.");
    }
}
