package com.google.android.gms.internal.wear_companion;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zziri {
    private static final zzirl zza = new zzirg();
    private static final zzirk zzb = new zzirh();
    private final zzirl zze;
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private zzirk zzf = null;

    public /* synthetic */ zziri(zzirl zzirlVar, byte[] bArr) {
        this.zze = zzirlVar;
    }

    public final zziri zza(zzirk zzirkVar) {
        this.zzf = zzirkVar;
        return this;
    }

    public final void zzb(zzipz zzipzVar) {
        zzitq.zza(zzipzVar, "key");
        if (!zzipzVar.zzf()) {
            zzirl zzirlVar = zza;
            zzitq.zza(zzipzVar, "key");
            this.zzd.remove(zzipzVar);
            this.zzc.put(zzipzVar, zzirlVar);
            return;
        }
        zzirk zzirkVar = zzb;
        zzitq.zza(zzipzVar, "key");
        zzitq.zzb(zzipzVar.zzf(), "key must be repeating");
        this.zzc.remove(zzipzVar);
        this.zzd.put(zzipzVar, zzirkVar);
    }

    public final zzirm zzc() {
        return new zzirj(this, null);
    }

    public final /* synthetic */ Map zzd() {
        return this.zzc;
    }

    public final /* synthetic */ Map zze() {
        return this.zzd;
    }

    public final /* synthetic */ zzirl zzf() {
        return this.zze;
    }

    public final /* synthetic */ zzirk zzg() {
        return this.zzf;
    }
}
