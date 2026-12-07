package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdij implements zzjsm {
    private final zzjss zza;

    private zzdij(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdij zzc(zzjss zzjssVar) {
        return new zzdij(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final WindowManager zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        zzjsr.zzb(windowManager);
        return windowManager;
    }
}
