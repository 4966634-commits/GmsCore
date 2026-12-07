package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.tmr;
import com.oplus.aiunit.vision.vkr;
import java.util.ArrayDeque;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class v {
    public final ArrayDeque a = new ArrayDeque();

    public /* synthetic */ v(vkr vkrVar) {
    }

    public static /* bridge */ /* synthetic */ zzdf a(v vVar, zzdf zzdfVar, zzdf zzdfVar2) {
        vVar.b(zzdfVar);
        vVar.b(zzdfVar2);
        zzdf zzgdVar = (zzdf) vVar.a.pop();
        while (!vVar.a.isEmpty()) {
            zzgdVar = new zzgd((zzdf) vVar.a.pop(), zzgdVar);
        }
        return zzgdVar;
    }

    public static final int c(int i) {
        int iBinarySearch = Arrays.binarySearch(zzgd.zza, i);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }

    public final void b(zzdf zzdfVar) {
        tmr tmrVar;
        if (!zzdfVar.zzh()) {
            if (!(zzdfVar instanceof zzgd)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(zzdfVar.getClass())));
            }
            zzgd zzgdVar = (zzgd) zzdfVar;
            b(zzgdVar.zzd);
            b(zzgdVar.zze);
            return;
        }
        int iC = c(zzdfVar.zzd());
        ArrayDeque arrayDeque = this.a;
        int iZzc = zzgd.zzc(iC + 1);
        if (arrayDeque.isEmpty() || ((zzdf) this.a.peek()).zzd() >= iZzc) {
            this.a.push(zzdfVar);
            return;
        }
        int iZzc2 = zzgd.zzc(iC);
        zzdf zzgdVar2 = (zzdf) this.a.pop();
        while (true) {
            tmrVar = null;
            if (this.a.isEmpty() || ((zzdf) this.a.peek()).zzd() >= iZzc2) {
                break;
            } else {
                zzgdVar2 = new zzgd((zzdf) this.a.pop(), zzgdVar2);
            }
        }
        zzgd zzgdVar3 = new zzgd(zzgdVar2, zzdfVar);
        while (!this.a.isEmpty()) {
            int iC2 = c(zzgdVar3.zzd()) + 1;
            ArrayDeque arrayDeque2 = this.a;
            if (((zzdf) arrayDeque2.peek()).zzd() >= zzgd.zzc(iC2)) {
                break;
            } else {
                zzgdVar3 = new zzgd((zzdf) this.a.pop(), zzgdVar3);
            }
        }
        this.a.push(zzgdVar3);
    }
}
