package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.telecom.TelecomManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcgf implements zzjsm {
    private final zzjss zza;

    private zzcgf(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcgf zzc(zzjss zzjssVar) {
        return new zzcgf(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final TelecomManager zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("telecom");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telecom.TelecomManager");
        TelecomManager telecomManager = (TelecomManager) systemService;
        zzjsr.zzb(telecomManager);
        return telecomManager;
    }
}
