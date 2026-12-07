package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzjmt {
    private static final zzjmt zza = new zzjmt(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzjmt(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzjmt zza() {
        return zza;
    }

    public static zzjmt zzb() {
        return new zzjmt(0, new int[8], new Object[8], true);
    }

    public static zzjmt zzc(zzjmt zzjmtVar, zzjmt zzjmtVar2) {
        int i = zzjmtVar.zzb + zzjmtVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzjmtVar.zzc, i);
        System.arraycopy(zzjmtVar2.zzc, 0, iArrCopyOf, zzjmtVar.zzb, zzjmtVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzjmtVar.zzd, i);
        System.arraycopy(zzjmtVar2.zzd, 0, objArrCopyOf, zzjmtVar.zzb, zzjmtVar2.zzb);
        return new zzjmt(i, iArrCopyOf, objArrCopyOf, true);
    }

    private final void zzm(int i) {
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
        if (obj == null || !(obj instanceof zzjmt)) {
            return false;
        }
        zzjmt zzjmtVar = (zzjmt) obj;
        int i = this.zzb;
        if (i == zzjmtVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzjmtVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzjmtVar.zzd;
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

    public final void zzd() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zze() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzf(zzjni zzjniVar) throws IOException {
        if (zzjnh.zza != zzjnh.zzb) {
            for (int i = 0; i < this.zzb; i++) {
                zzjniVar.zzv(this.zzc[i] >>> 3, this.zzd[i]);
            }
            return;
        }
        int i2 = this.zzb;
        while (true) {
            i2--;
            if (i2 < 0) {
                return;
            } else {
                zzjniVar.zzv(this.zzc[i2] >>> 3, this.zzd[i2]);
            }
        }
    }

    public final void zzg(zzjni zzjniVar) throws IOException {
        if (this.zzb == 0) {
            return;
        }
        int i = zzjnh.zza;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2];
            Object obj = this.zzd[i2];
            int i4 = i3 & 7;
            int i5 = i3 >>> 3;
            if (i4 == 0) {
                zzjniVar.zzc(i5, ((Long) obj).longValue());
            } else if (i4 == 1) {
                zzjniVar.zzj(i5, ((Long) obj).longValue());
            } else if (i4 == 2) {
                zzjniVar.zzn(i5, (zzjhx) obj);
            } else if (i4 == 3) {
                zzjniVar.zzt(i5);
                ((zzjmt) obj).zzg(zzjniVar);
                zzjniVar.zzu(i5);
            } else {
                if (i4 != 5) {
                    throw new RuntimeException(new zzjki("Protocol message tag had invalid wire type."));
                }
                zzjniVar.zzk(i5, ((Integer) obj).intValue());
            }
        }
    }

    public final int zzh() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iZzA = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2] >>> 3;
            zzjhx zzjhxVar = (zzjhx) this.zzd[i2];
            int iZzA2 = zzjii.zzA(8);
            int iZzA3 = zzjii.zzA(16) + zzjii.zzA(i3);
            int iZzA4 = zzjii.zzA(24);
            int iZzc = zzjhxVar.zzc();
            iZzA += iZzA2 + iZzA2 + iZzA3 + iZzA4 + zzjii.zzA(iZzc) + iZzc;
        }
        this.zze = iZzA;
        return iZzA;
    }

    public final int zzi() {
        int iZzA;
        int iZzB;
        int iZzA2;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.zzd[i3]).getClass();
                    iZzA2 = zzjii.zzA(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    zzjhx zzjhxVar = (zzjhx) this.zzd[i3];
                    int iZzA3 = zzjii.zzA(i7);
                    int iZzc = zzjhxVar.zzc();
                    iZzA2 = iZzA3 + zzjii.zzA(iZzc) + iZzc;
                } else if (i6 == 3) {
                    int iZzA4 = zzjii.zzA(i5 << 3);
                    iZzA = iZzA4 + iZzA4;
                    iZzB = ((zzjmt) this.zzd[i3]).zzi();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(new zzjki("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.zzd[i3]).getClass();
                    iZzA2 = zzjii.zzA(i5 << 3) + 4;
                }
                i2 += iZzA2;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.zzd[i3]).longValue();
                iZzA = zzjii.zzA(i8);
                iZzB = zzjii.zzB(jLongValue);
            }
            iZzA2 = iZzA + iZzB;
            i2 += iZzA2;
        }
        this.zze = i2;
        return i2;
    }

    public final void zzj(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzjli.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    public final void zzk(int i, Object obj) {
        zze();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    public final zzjmt zzl(zzjmt zzjmtVar) {
        if (zzjmtVar.equals(zza)) {
            return this;
        }
        zze();
        int i = this.zzb + zzjmtVar.zzb;
        zzm(i);
        System.arraycopy(zzjmtVar.zzc, 0, this.zzc, this.zzb, zzjmtVar.zzb);
        System.arraycopy(zzjmtVar.zzd, 0, this.zzd, this.zzb, zzjmtVar.zzb);
        this.zzb = i;
        return this;
    }

    private zzjmt() {
        this(0, new int[8], new Object[8], true);
    }
}
