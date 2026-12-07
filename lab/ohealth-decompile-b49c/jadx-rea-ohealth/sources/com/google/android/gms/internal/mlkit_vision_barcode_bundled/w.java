package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.imr;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class w implements Iterator {
    public final ArrayDeque i;
    public zzdd j;

    public /* synthetic */ w(zzdf zzdfVar, imr imrVar) {
        if (!(zzdfVar instanceof zzgd)) {
            this.i = null;
            this.j = (zzdd) zzdfVar;
            return;
        }
        zzgd zzgdVar = (zzgd) zzdfVar;
        ArrayDeque arrayDeque = new ArrayDeque(zzgdVar.zzf());
        this.i = arrayDeque;
        arrayDeque.push(zzgdVar);
        this.j = b(zzgdVar.zzd);
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final zzdd next() {
        zzdd zzddVarB;
        zzdd zzddVar = this.j;
        if (zzddVar == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.i;
            zzddVarB = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            zzddVarB = b(((zzgd) this.i.pop()).zze);
        } while (zzddVarB.zzd() == 0);
        this.j = zzddVarB;
        return zzddVar;
    }

    public final zzdd b(zzdf zzdfVar) {
        while (zzdfVar instanceof zzgd) {
            zzgd zzgdVar = (zzgd) zzdfVar;
            this.i.push(zzgdVar);
            zzdfVar = zzgdVar.zzd;
        }
        return (zzdd) zzdfVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.j != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
