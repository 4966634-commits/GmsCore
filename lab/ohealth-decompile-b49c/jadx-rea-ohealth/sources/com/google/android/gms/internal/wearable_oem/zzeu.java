package com.google.android.gms.internal.wearable_oem;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzeu {
    private static final zzeu zza = new zzeu(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzeu(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzeu zza() {
        return zza;
    }

    public static zzeu zzb() {
        return new zzeu(0, new int[8], new Object[8], true);
    }

    public static zzeu zzc(zzeu zzeuVar, zzeu zzeuVar2) {
        int i = zzeuVar.zzb + zzeuVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzeuVar.zzc, i);
        System.arraycopy(zzeuVar2.zzc, 0, iArrCopyOf, zzeuVar.zzb, zzeuVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzeuVar.zzd, i);
        System.arraycopy(zzeuVar2.zzd, 0, objArrCopyOf, zzeuVar.zzb, zzeuVar2.zzb);
        return new zzeu(i, iArrCopyOf, objArrCopyOf, true);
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
        if (obj == null || !(obj instanceof zzeu)) {
            return false;
        }
        zzeu zzeuVar = (zzeu) obj;
        int i = this.zzb;
        if (i == zzeuVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzeuVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzeuVar.zzd;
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

    public final void zzf(zzfg zzfgVar) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzfgVar.zzv(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzg(zzfg zzfgVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzfgVar.zzc(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzfgVar.zzj(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzfgVar.zzn(i4, (zzbu) obj);
                } else if (i3 == 3) {
                    zzfgVar.zzt(i4);
                    ((zzeu) obj).zzg(zzfgVar);
                    zzfgVar.zzu(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(new zzdc("Protocol message tag had invalid wire type."));
                    }
                    zzfgVar.zzk(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int zzh() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iZzv = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2] >>> 3;
            zzbu zzbuVar = (zzbu) this.zzd[i2];
            int iZzv2 = zzbz.zzv(8);
            int iZzv3 = zzbz.zzv(16) + zzbz.zzv(i3);
            int iZzv4 = zzbz.zzv(24);
            int iZzc = zzbuVar.zzc();
            iZzv += iZzv2 + iZzv2 + iZzv3 + iZzv4 + zzbz.zzv(iZzc) + iZzc;
        }
        this.zze = iZzv;
        return iZzv;
    }

    public final int zzi() {
        int iZzv;
        int iZzw;
        int iZzv2;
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
                    iZzv2 = zzbz.zzv(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    zzbu zzbuVar = (zzbu) this.zzd[i3];
                    int iZzv3 = zzbz.zzv(i7);
                    int iZzc = zzbuVar.zzc();
                    iZzv2 = iZzv3 + zzbz.zzv(iZzc) + iZzc;
                } else if (i6 == 3) {
                    int iZzv4 = zzbz.zzv(i5 << 3);
                    iZzv = iZzv4 + iZzv4;
                    iZzw = ((zzeu) this.zzd[i3]).zzi();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(new zzdc("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.zzd[i3]).getClass();
                    iZzv2 = zzbz.zzv(i5 << 3) + 4;
                }
                i2 += iZzv2;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.zzd[i3]).longValue();
                iZzv = zzbz.zzv(i8);
                iZzw = zzbz.zzw(jLongValue);
            }
            iZzv2 = iZzv + iZzw;
            i2 += iZzv2;
        }
        this.zze = i2;
        return i2;
    }

    public final void zzj(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzdz.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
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

    public final zzeu zzl(zzeu zzeuVar) {
        if (zzeuVar.equals(zza)) {
            return this;
        }
        zze();
        int i = this.zzb + zzeuVar.zzb;
        zzm(i);
        System.arraycopy(zzeuVar.zzc, 0, this.zzc, this.zzb, zzeuVar.zzb);
        System.arraycopy(zzeuVar.zzd, 0, this.zzd, this.zzb, zzeuVar.zzb);
        this.zzb = i;
        return this;
    }

    private zzeu() {
        this(0, new int[8], new Object[8], true);
    }
}
