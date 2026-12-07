package com.google.android.gms.internal.wear_companion;

import java.util.ArrayDeque;
import java.util.Arrays;

/* loaded from: classes3.dex */
final class zzjlw {
    public static final /* synthetic */ zzjhx zza(zzjhx zzjhxVar, zzjhx zzjhxVar2, ArrayDeque arrayDeque) {
        zzb(zzjhxVar, arrayDeque);
        zzb(zzjhxVar2, arrayDeque);
        zzjhx zzjlyVar = (zzjhx) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            zzjlyVar = new zzjly((zzjhx) arrayDeque.pop(), zzjlyVar, null);
        }
        return zzjlyVar;
    }

    private static final void zzb(zzjhx zzjhxVar, ArrayDeque arrayDeque) {
        byte[] bArr;
        if (!zzjhxVar.zzg()) {
            if (!(zzjhxVar instanceof zzjly)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(zzjhxVar.getClass())));
            }
            zzjly zzjlyVar = (zzjly) zzjhxVar;
            zzb(zzjlyVar.zzx(), arrayDeque);
            zzb(zzjlyVar.zzy(), arrayDeque);
            return;
        }
        int iZzc = zzc(zzjhxVar.zzc(), arrayDeque);
        int iZzh = zzjly.zzh(iZzc + 1);
        if (arrayDeque.isEmpty() || ((zzjhx) arrayDeque.peek()).zzc() >= iZzh) {
            arrayDeque.push(zzjhxVar);
            return;
        }
        int iZzh2 = zzjly.zzh(iZzc);
        zzjhx zzjlyVar2 = (zzjhx) arrayDeque.pop();
        while (true) {
            bArr = null;
            if (arrayDeque.isEmpty() || ((zzjhx) arrayDeque.peek()).zzc() >= iZzh2) {
                break;
            } else {
                zzjlyVar2 = new zzjly((zzjhx) arrayDeque.pop(), zzjlyVar2, bArr);
            }
        }
        zzjly zzjlyVar3 = new zzjly(zzjlyVar2, zzjhxVar, bArr);
        while (!arrayDeque.isEmpty()) {
            if (((zzjhx) arrayDeque.peek()).zzc() >= zzjly.zzh(zzc(zzjlyVar3.zzc(), arrayDeque) + 1)) {
                break;
            } else {
                zzjlyVar3 = new zzjly((zzjhx) arrayDeque.pop(), zzjlyVar3, bArr);
            }
        }
        arrayDeque.push(zzjlyVar3);
    }

    private static final int zzc(int i, ArrayDeque arrayDeque) {
        int iBinarySearch = Arrays.binarySearch(zzjly.zza, i);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }
}
