package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcyf implements zzjsm {
    private final zzjss zza;

    private zzcyf(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcyf zzc(zzjss zzjssVar) {
        return new zzcyf(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzbfx zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        return new zzbgd(context.getContentResolver(), zzbfv.zzb, zzcyd.zza);
    }
}
