package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;

/* loaded from: classes3.dex */
public class zzipz {
    private final String zza;
    private final Class zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final long zze;

    public zzipz(String str, Class cls, boolean z) {
        this(str, cls, z, true);
    }

    public static zzipz zzc(String str, Class cls) {
        return new zzipz(str, cls, false, false);
    }

    public final String toString() {
        Class cls = this.zzb;
        String name = getClass().getName();
        String name2 = cls.getName();
        int length = name.length();
        int length2 = name2.length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(length + 1 + str.length() + 1 + length2 + 1);
        sb.append(name);
        sb.append("/");
        sb.append(str);
        sb.append("[");
        sb.append(name2);
        sb.append("]");
        return sb.toString();
    }

    public void zza(Iterator it, zzipy zzipyVar) {
        while (it.hasNext()) {
            zzb(it.next(), zzipyVar);
        }
    }

    public void zzb(Object obj, zzipy zzipyVar) {
        zzipyVar.zza(this.zza, obj);
    }

    public final String zzd() {
        return this.zza;
    }

    public final Object zze(Object obj) {
        return this.zzb.cast(obj);
    }

    public final boolean zzf() {
        return this.zzc;
    }

    public final void zzg(Object obj, zzipy zzipyVar) {
        if (!this.zzd || zzirz.zza() <= 20) {
            zzb(obj, zzipyVar);
        } else {
            zzipyVar.zza(this.zza, obj);
        }
    }

    public final void zzh(Iterator it, zzipy zzipyVar) {
        zzitq.zzc(this.zzc, "non repeating key");
        if (!this.zzd || zzirz.zza() <= 20) {
            zza(it, zzipyVar);
        } else {
            while (it.hasNext()) {
                zzipyVar.zza(this.zza, it.next());
            }
        }
    }

    public final long zzi() {
        return this.zze;
    }

    private zzipz(String str, Class cls, boolean z, boolean z2) {
        zzitq.zzd(str);
        this.zza = str;
        this.zzb = cls;
        this.zzc = z;
        this.zzd = z2;
        int iIdentityHashCode = System.identityHashCode(this);
        long j = 0;
        for (int i = 0; i < 5; i++) {
            j |= 1 << (iIdentityHashCode & 63);
            iIdentityHashCode >>>= 6;
        }
        this.zze = j;
    }
}
