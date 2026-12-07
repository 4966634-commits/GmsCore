package com.google.android.gms.internal.wear_companion;

import java.util.Map;

/* loaded from: classes3.dex */
final class zzjda implements Map.Entry {
    zzjda zza;
    zzjda zzb;
    zzjda zzc;
    zzjda zzd;
    zzjda zze;
    final Object zzf;
    final boolean zzg;
    Object zzh;
    int zzi;

    public zzjda(boolean z) {
        this.zzf = null;
        this.zzg = z;
        this.zze = this;
        this.zzd = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.zzf;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.zzh;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zzf;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.zzh;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.zzf;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.zzh;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.zzg) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.zzh;
        this.zzh = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzf);
        String strValueOf2 = String.valueOf(this.zzh);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb.append(strValueOf);
        sb.append(zzfjs.zzaO);
        sb.append(strValueOf2);
        return sb.toString();
    }

    public zzjda(boolean z, zzjda zzjdaVar, Object obj, zzjda zzjdaVar2, zzjda zzjdaVar3) {
        this.zza = zzjdaVar;
        this.zzf = obj;
        this.zzg = z;
        this.zzi = 1;
        this.zzd = zzjdaVar2;
        this.zze = zzjdaVar3;
        zzjdaVar3.zzd = this;
        zzjdaVar2.zze = this;
    }
}
