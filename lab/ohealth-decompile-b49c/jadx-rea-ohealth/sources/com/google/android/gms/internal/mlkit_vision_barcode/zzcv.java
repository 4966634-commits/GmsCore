package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.l8r;
import com.oplus.aiunit.vision.q8r;
import java.util.Set;

/* loaded from: classes3.dex */
public abstract class zzcv extends zzcn implements Set {
    private transient zzcs zza;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return l8r.b(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return l8r.a(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzcn, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: zzd */
    public abstract q8r iterator();

    public final zzcs zzf() {
        zzcs zzcsVar = this.zza;
        if (zzcsVar != null) {
            return zzcsVar;
        }
        zzcs zzcsVarZzg = zzg();
        this.zza = zzcsVarZzg;
        return zzcsVarZzg;
    }

    public zzcs zzg() {
        Object[] array = toArray();
        int i = zzcs.zzd;
        return zzcs.zzg(array, array.length);
    }
}
