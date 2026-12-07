package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdii implements zzjsm {
    private final zzjss zza;

    private zzdii(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdii zzc(zzjss zzjssVar) {
        return new zzdii(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfdb zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        zzfdb zzfdbVarZza = zzfdb.zza(context);
        Intrinsics.checkNotNullExpressionValue(zzfdbVarZza, "getInstance(...)");
        zzjsr.zzb(zzfdbVarZza);
        return zzfdbVarZza;
    }
}
