package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes3.dex */
public final class zzjwi {
    static final int zza = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    private static final Object zzj = new Object();
    final AtomicLong zzb;
    final int zzc;
    long zzd;
    final int zze;
    AtomicReferenceArray zzf;
    final int zzg;
    AtomicReferenceArray zzh;
    final AtomicLong zzi;

    public zzjwi(int i) {
        AtomicLong atomicLong = new AtomicLong();
        this.zzb = atomicLong;
        this.zzi = new AtomicLong();
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i) - 1));
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(iNumberOfLeadingZeros + 1);
        this.zzf = atomicReferenceArray;
        int i2 = iNumberOfLeadingZeros - 1;
        this.zze = i2;
        this.zzc = Math.min(iNumberOfLeadingZeros / 4, zza);
        this.zzh = atomicReferenceArray;
        this.zzg = i2;
        this.zzd = iNumberOfLeadingZeros - 2;
        atomicLong.lazySet(0L);
    }

    private final boolean zze(AtomicReferenceArray atomicReferenceArray, Object obj, long j, int i) {
        atomicReferenceArray.lazySet(i, obj);
        this.zzb.lazySet(j + 1);
        return true;
    }

    public final boolean zza(Object obj) {
        AtomicLong atomicLong = this.zzb;
        AtomicReferenceArray atomicReferenceArray = this.zzf;
        long j = atomicLong.get();
        long j2 = this.zzd;
        int i = this.zze;
        int i2 = ((int) j) & i;
        if (j < j2) {
            zze(atomicReferenceArray, obj, j, i2);
            return true;
        }
        long j3 = this.zzc + j;
        if (atomicReferenceArray.get(((int) j3) & i) == null) {
            this.zzd = j3 - 1;
            zze(atomicReferenceArray, obj, j, i2);
            return true;
        }
        long j4 = 1 + j;
        if (atomicReferenceArray.get(((int) j4) & i) == null) {
            zze(atomicReferenceArray, obj, j, i2);
            return true;
        }
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.zzf = atomicReferenceArray2;
        this.zzd = (j + i) - 1;
        atomicReferenceArray2.lazySet(i2, obj);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i2, zzj);
        atomicLong.lazySet(j4);
        return true;
    }

    public final Object zzb() {
        AtomicLong atomicLong = this.zzi;
        AtomicReferenceArray atomicReferenceArray = this.zzh;
        long j = atomicLong.get();
        int i = this.zzg;
        int i2 = ((int) j) & i;
        Object obj = atomicReferenceArray.get(i2);
        Object obj2 = zzj;
        if (obj != null) {
            if (obj != obj2) {
                atomicReferenceArray.lazySet(i2, null);
                atomicLong.lazySet(j + 1);
                return obj;
            }
        } else if (obj2 != null) {
            return null;
        }
        int i3 = i + 1;
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i3);
        atomicReferenceArray.lazySet(i3, null);
        this.zzh = atomicReferenceArray2;
        Object obj3 = atomicReferenceArray2.get(i2);
        if (obj3 != null) {
            atomicReferenceArray2.lazySet(i2, null);
            atomicLong.lazySet(j + 1);
        }
        return obj3;
    }

    public final void zzc() {
        while (true) {
            if (zzb() == null && zzd()) {
                return;
            }
        }
    }

    public final boolean zzd() {
        return this.zzb.get() == this.zzi.get();
    }
}
