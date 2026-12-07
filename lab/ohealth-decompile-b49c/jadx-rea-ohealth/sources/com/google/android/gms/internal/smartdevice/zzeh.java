package com.google.android.gms.internal.smartdevice;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzeh implements Iterator {
    final /* synthetic */ zzek zza;
    private int zzb = -1;
    private boolean zzc;
    private Iterator zzd;

    public /* synthetic */ zzeh(zzek zzekVar, zzej zzejVar) {
        this.zza = zzekVar;
    }

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzc.entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.zzb + 1;
        zzek zzekVar = this.zza;
        if (i >= zzekVar.zzb) {
            return !zzekVar.zzc.isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i = this.zzb + 1;
        this.zzb = i;
        zzek zzekVar = this.zza;
        return i < zzekVar.zzb ? (zzeg) zzekVar.zza[i] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzc = false;
        this.zza.zzo();
        int i = this.zzb;
        zzek zzekVar = this.zza;
        if (i >= zzekVar.zzb) {
            zza().remove();
        } else {
            this.zzb = i - 1;
            zzekVar.zzm(i);
        }
    }
}
