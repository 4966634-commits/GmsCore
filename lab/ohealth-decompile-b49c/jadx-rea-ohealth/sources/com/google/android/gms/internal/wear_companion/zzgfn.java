package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.pm.LauncherApps;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgfn implements zzjsm {
    private final zzjss zza;

    private zzgfn(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzgfn zzc(zzjss zzjssVar) {
        return new zzgfn(zzjssVar);
    }

    public static LauncherApps zzd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) LauncherApps.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        LauncherApps launcherApps = (LauncherApps) systemService;
        zzjsr.zzb(launcherApps);
        return launcherApps;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final LauncherApps zzb() {
        return zzd((Context) this.zza.zzb());
    }
}
