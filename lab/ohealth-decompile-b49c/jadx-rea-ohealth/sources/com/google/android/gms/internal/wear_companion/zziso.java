package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import java.util.logging.Level;

/* loaded from: classes3.dex */
public final class zziso implements zzisf {
    private final String zza;
    private final zziqz zzb;
    private final Level zzc;
    private final Set zzd;
    private final zzirm zze;

    private zziso(String str, boolean z, zziqz zziqzVar, Level level, boolean z2, Set set, zzirm zzirmVar) {
        this.zza = "";
        this.zzb = zziqzVar;
        this.zzc = level;
        this.zzd = set;
        this.zze = zzirmVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzisf
    public final zzirb zza(String str) {
        return new zzisq(this.zza, str, true, this.zzb, this.zzc, this.zzd, this.zze, null);
    }

    public final zziso zzb(boolean z) {
        Set set = this.zzd;
        zzirm zzirmVar = this.zze;
        return new zziso(this.zza, true, this.zzb, Level.OFF, false, set, zzirmVar);
    }

    private zziso() {
        this("", true, zzira.NO_OP, Level.ALL, false, zzisq.zzb, zzisq.zzc);
    }

    public /* synthetic */ zziso(byte[] bArr) {
        this("", true, zzira.NO_OP, Level.ALL, false, zzisq.zzb, zzisq.zzc);
    }
}
