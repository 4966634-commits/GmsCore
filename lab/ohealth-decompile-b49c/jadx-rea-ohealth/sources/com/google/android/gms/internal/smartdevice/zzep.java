package com.google.android.gms.internal.smartdevice;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzep {
    private static final zzep zza = new zzep(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private boolean zze;

    private zzep(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = z;
    }

    public static zzep zza() {
        return zza;
    }

    public static zzep zzc(zzep zzepVar, zzep zzepVar2) {
        int i = zzepVar.zzb + zzepVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzepVar.zzc, i);
        System.arraycopy(zzepVar2.zzc, 0, iArrCopyOf, zzepVar.zzb, zzepVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzepVar.zzd, i);
        System.arraycopy(zzepVar2.zzd, 0, objArrCopyOf, zzepVar.zzb, zzepVar2.zzb);
        return new zzep(i, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzep zzd() {
        return new zzep(0, new int[8], new Object[8], true);
    }

    private final void zzi(int i) {
        int[] iArr = this.zzc;
        if (i > iArr.length) {
            int i2 = this.zzb;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i);
            this.zzd = Arrays.copyOf(this.zzd, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzep)) {
            return false;
        }
        zzep zzepVar = (zzep) obj;
        int i = this.zzb;
        if (i == zzepVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzepVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzepVar.zzd;
                    int i3 = this.zzb;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = i + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.zzd;
        int i6 = this.zzb;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final zzep zzb(zzep zzepVar) {
        if (zzepVar.equals(zza)) {
            return this;
        }
        zze();
        int i = this.zzb + zzepVar.zzb;
        zzi(i);
        System.arraycopy(zzepVar.zzc, 0, this.zzc, this.zzb, zzepVar.zzb);
        System.arraycopy(zzepVar.zzd, 0, this.zzd, this.zzb, zzepVar.zzb);
        this.zzb = i;
        return this;
    }

    public final void zze() {
        if (!this.zze) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzf() {
        if (this.zze) {
            this.zze = false;
        }
    }

    public final void zzg(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzdt.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    public final void zzh(int i, Object obj) {
        zze();
        zzi(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    private zzep() {
        this(0, new int[8], new Object[8], true);
    }
}
