package com.google.android.gms.internal.wear_companion;

import java.util.Set;

/* loaded from: classes3.dex */
final class zziru extends zzirw {
    private final zzirf zza;
    private final zzirf zzb;
    private final int[] zzc;
    private final int zzd;

    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ zziru(zzirf zzirfVar, zzirf zzirfVar2, byte[] bArr) {
        super(null);
        this.zza = zzirfVar;
        this.zzb = zzirfVar2;
        int iZza = zzirfVar2.zza();
        zzitq.zzb(iZza <= 28, "metadata size too large");
        int[] iArr = new int[iZza];
        this.zzc = iArr;
        long j = 0;
        int i = 0;
        int i2 = 0;
        while (i < iArr.length) {
            zzipz zzipzVarZzd = zzd(i);
            long jZzi = zzipzVarZzd.zzi() | j;
            if (jZzi == j) {
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        i3 = -1;
                        break;
                    } else if (zzipzVarZzd.equals(zzd(iArr[i3] & 31))) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 != -1) {
                    iArr[i3] = zzipzVarZzd.zzf() ? iArr[i3] | (1 << (i + 4)) : i;
                } else {
                    iArr[i2] = i;
                    i2++;
                }
            }
            i++;
            j = jZzi;
        }
        this.zzd = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public final zzipz zzd(int i) {
        zzirf zzirfVar = this.zza;
        int iZza = zzirfVar.zza();
        return i >= iZza ? this.zzb.zzb(i - iZza) : zzirfVar.zzb(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public final Object zze(int i) {
        zzirf zzirfVar = this.zza;
        int iZza = zzirfVar.zza();
        return i >= iZza ? this.zzb.zzc(i - iZza) : zzirfVar.zzc(i);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirw
    public final void zza(zzirm zzirmVar, Object obj) {
        for (int i = 0; i < this.zzd; i++) {
            int i2 = this.zzc[i];
            zzipz zzipzVarZzd = zzd(i2 & 31);
            if (zzipzVarZzd.zzf()) {
                zzirmVar.zzb(zzipzVarZzd, new zzirt(this, zzipzVarZzd, i2, null), obj);
            } else {
                zzirmVar.zza(zzipzVarZzd, zzipzVarZzd.zze(zze(i2)), obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirw
    public final int zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirw
    public final Set zzc() {
        return new zzirs(this);
    }

    public final /* synthetic */ int[] zzf() {
        return this.zzc;
    }

    public final /* synthetic */ int zzg() {
        return this.zzd;
    }
}
