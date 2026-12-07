package com.google.android.gms.internal.wear_companion;

import java.util.Arrays;

/* loaded from: classes3.dex */
final class zzipm extends zzirf {
    private Object[] zza = new Object[8];
    private int zzb = 0;

    private final int zzh(zzipz zzipzVar) {
        for (int i = 0; i < this.zzb; i++) {
            if (this.zza[i + i].equals(zzipzVar)) {
                return i;
            }
        }
        return -1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata{");
        for (int i = 0; i < this.zzb; i++) {
            sb.append(" '");
            sb.append(zzb(i));
            sb.append("': ");
            sb.append(zzc(i));
        }
        sb.append(" }");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirf
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirf
    public final zzipz zzb(int i) {
        if (i < this.zzb) {
            return (zzipz) this.zza[i + i];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirf
    public final Object zzc(int i) {
        if (i < this.zzb) {
            return this.zza[i + i + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirf
    public final Object zzd(zzipz zzipzVar) {
        int iZzh = zzh(zzipzVar);
        if (iZzh != -1) {
            return zzipzVar.zze(this.zza[iZzh + iZzh + 1]);
        }
        return null;
    }

    public final void zze(zzipz zzipzVar, Object obj) {
        int iZzh;
        if (!zzipzVar.zzf() && (iZzh = zzh(zzipzVar)) != -1) {
            zzitq.zza(obj, "metadata value");
            this.zza[iZzh + iZzh + 1] = obj;
            return;
        }
        int i = this.zzb + 1;
        Object[] objArr = this.zza;
        int length = objArr.length;
        if (i + i > length) {
            this.zza = Arrays.copyOf(objArr, length + length);
        }
        Object[] objArr2 = this.zza;
        int i2 = this.zzb;
        zzitq.zza(zzipzVar, "metadata key");
        objArr2[i2 + i2] = zzipzVar;
        Object[] objArr3 = this.zza;
        int i3 = this.zzb;
        zzitq.zza(obj, "metadata value");
        objArr3[i3 + i3 + 1] = obj;
        this.zzb++;
    }

    public final void zzf(zzipz zzipzVar) {
        int i;
        int iZzh = zzh(zzipzVar);
        if (iZzh >= 0) {
            int i2 = iZzh + iZzh;
            int i3 = i2 + 2;
            while (true) {
                i = this.zzb;
                if (i3 >= i + i) {
                    break;
                }
                Object obj = this.zza[i3];
                if (!obj.equals(zzipzVar)) {
                    Object[] objArr = this.zza;
                    objArr[i2] = obj;
                    objArr[i2 + 1] = objArr[i3 + 1];
                    i2 += 2;
                }
                i3 += 2;
            }
            this.zzb = i - ((i3 - i2) >> 1);
            while (i2 < i3) {
                this.zza[i2] = null;
                i2++;
            }
        }
    }
}
