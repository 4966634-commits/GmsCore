package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class zzbnq implements zzbns {
    private final long zza;
    private final long zzb;
    private final zzbnm[] zzc = new zzbnm[60];
    private int zzd;

    public zzbnq(long j) {
        long j2 = j * 60000;
        this.zza = j2;
        this.zzb = j2 / 60;
    }

    public static /* synthetic */ zzbnm zzc(zzbnq zzbnqVar, long j, int i) {
        return new zzbnm(zzbnqVar.zzd(j), 0L, 2, null);
    }

    private final long zzd(long j) {
        long j2 = this.zzb;
        return (((j / j2) * j2) + j2) - 1;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbns
    public final void zza(final long j, long j2) {
        int i = this.zzd;
        Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzbnp
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzbnq.zzc(this.zza, j, ((Integer) obj).intValue());
            }
        };
        zzbnm[] zzbnmVarArr = this.zzc;
        zzbnm zzbnmVar = (zzbnm) zzbnr.zza(zzbnmVarArr, i, function1);
        if (j > zzbnmVar.zza()) {
            int i2 = this.zzd + 1;
            this.zzd = i2;
            if (i2 == 60) {
                i2 = 0;
                this.zzd = 0;
            }
            zzbnmVar = (zzbnm) zzbnr.zza(zzbnmVarArr, i2, zzbno.zza);
            zzbnmVar.zzd(0L);
            zzbnmVar.zzb(zzd(j));
        }
        zzbnmVar.zzd(zzbnmVar.zzc() + j2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbns
    public final long zzb(long j) {
        long jZzd = zzd(j) - this.zza;
        int i = this.zzd;
        long jZzc = 0;
        for (int i2 = 0; i2 < 60; i2++) {
            zzbnm zzbnmVar = this.zzc[i];
            if (zzbnmVar != null) {
                if (zzbnmVar.zza() > 1 + jZzd) {
                    jZzc += zzbnmVar.zzc();
                    if (i == 0) {
                        i = 60;
                    }
                    i--;
                }
            }
        }
        return jZzc;
    }
}
