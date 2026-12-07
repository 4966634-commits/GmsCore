package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhsy {
    private static final zziur zza;

    static {
        zziuq zziuqVarZza = zziur.zza();
        zziuqVarZza.zza("6.1.9-eap01");
        zzjjo zzjjoVarZzR = zziuqVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zza = (zziur) zzjjoVarZzR;
    }

    public static final zziys zza(zziys zziysVar) {
        zziun zziunVarZzc;
        if (zziysVar != null) {
            zziunVarZzc = (zziun) zziysVar.zzas();
        } else {
            zziunVarZzc = zziys.zzc();
            Intrinsics.checkNotNullExpressionValue(zziunVarZzc, "newBuilder(...)");
        }
        zziunVarZzc.zzj(zza);
        zzjjo zzjjoVarZzR = zziunVarZzc.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zziys) zzjjoVarZzR;
    }
}
