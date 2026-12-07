package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzitd {
    public static final /* synthetic */ int zza = 0;
    private static final Comparator zzb = new zzisv();
    private static final Comparator zzc = new zzisw();
    private static final zzitd zzd = new zzitd(new zzitb(Collections.EMPTY_LIST));
    private final zzitb zze;

    private zzitd(zzitb zzitbVar) {
        this.zze = zzitbVar;
    }

    public static zzitd zza() {
        return zzd;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzitd) && ((zzitd) obj).zze.equals(this.zze);
    }

    public final int hashCode() {
        return ~this.zze.hashCode();
    }

    public final String toString() {
        return this.zze.toString();
    }

    public final Map zzb() {
        return this.zze;
    }

    public final boolean zzc() {
        return this.zze.isEmpty();
    }

    public final zzitd zzd(zzitd zzitdVar) {
        zzitb zzitbVar = zzitdVar.zze;
        if (zzitbVar.isEmpty()) {
            return this;
        }
        zzitb zzitbVar2 = this.zze;
        return zzitbVar2.isEmpty() ? zzitdVar : new zzitd(new zzitb(zzitbVar2, zzitbVar));
    }
}
