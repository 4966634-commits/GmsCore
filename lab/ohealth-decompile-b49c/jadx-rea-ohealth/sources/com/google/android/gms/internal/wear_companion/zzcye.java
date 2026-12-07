package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcye implements zzjsm {
    private final zzjss zza;

    private zzcye(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcye zzc(zzjss zzjssVar) {
        return new zzcye(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzbfb zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        return new zzbfz(context.getContentResolver(), true);
    }
}
