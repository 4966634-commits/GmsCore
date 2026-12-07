package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjkx implements zzjma {
    private static final zzjle zzb = new zzjku();
    private final zzjle zza;

    public zzjkx() {
        zzjjh zzjjhVarZza = zzjjh.zza();
        int i = zzjhf.zza;
        zzjkw zzjkwVar = new zzjkw(zzjjhVarZza, zzb);
        byte[] bArr = zzjkh.zzd;
        this.zza = zzjkwVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjma
    public final zzjlz zza(Class cls) {
        int i = zzjmb.zza;
        if (!zzjjo.class.isAssignableFrom(cls)) {
            int i2 = zzjhf.zza;
        }
        zzjld zzjldVarZzc = this.zza.zzc(cls);
        if (zzjldVarZzc.zza()) {
            int i3 = zzjhf.zza;
            return zzjll.zzh(zzjmb.zzF(), zzjiw.zza(), zzjldVarZzc.zzb());
        }
        int i4 = zzjhf.zza;
        zzjlm zzjlmVarZza = zzjln.zza();
        zzjkr zzjkrVarZza = zzjks.zza();
        zzjms zzjmsVarZzF = zzjmb.zzF();
        int[] iArr = zzjkv.zza;
        int iZzc = zzjldVarZzc.zzc();
        int i5 = iZzc - 1;
        if (iZzc != 0) {
            return zzjlk.zzm(cls, zzjldVarZzc, zzjlmVarZza, zzjkrVarZza, zzjmsVarZzF, iArr[i5] != 1 ? zzjiw.zza() : null, zzjlc.zza());
        }
        throw null;
    }
}
