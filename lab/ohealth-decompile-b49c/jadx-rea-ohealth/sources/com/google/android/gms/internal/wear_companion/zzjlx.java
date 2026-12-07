package com.google.android.gms.internal.wear_companion;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
final class zzjlx implements Iterator {
    private final ArrayDeque zza;
    private zzjht zzb;

    public /* synthetic */ zzjlx(zzjhx zzjhxVar, byte[] bArr) {
        if (!(zzjhxVar instanceof zzjly)) {
            this.zza = null;
            this.zzb = (zzjht) zzjhxVar;
            return;
        }
        zzjly zzjlyVar = (zzjly) zzjhxVar;
        ArrayDeque arrayDeque = new ArrayDeque(zzjlyVar.zzf());
        this.zza = arrayDeque;
        arrayDeque.push(zzjlyVar);
        this.zzb = zzb(zzjlyVar.zzx());
    }

    private final zzjht zzb(zzjhx zzjhxVar) {
        while (zzjhxVar instanceof zzjly) {
            zzjly zzjlyVar = (zzjly) zzjhxVar;
            this.zza.push(zzjlyVar);
            zzjhxVar = zzjlyVar.zzx();
        }
        return (zzjht) zzjhxVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzjht next() {
        zzjht zzjhtVarZzb;
        zzjht zzjhtVar = this.zzb;
        if (zzjhtVar == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.zza;
            zzjhtVarZzb = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            zzjhtVarZzb = zzb(((zzjly) arrayDeque.pop()).zzy());
        } while (zzjhtVarZzb.zzo());
        this.zzb = zzjhtVarZzb;
        return zzjhtVar;
    }
}
