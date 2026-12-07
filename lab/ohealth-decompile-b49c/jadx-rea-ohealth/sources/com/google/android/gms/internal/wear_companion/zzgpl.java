package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgpl implements zzjsm {
    private final zzjss zza;

    private zzgpl(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzgpl zza(zzjss zzjssVar) {
        return new zzgpl(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context appContext = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Object systemService = appContext.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        zzjsr.zzb(accessibilityManager);
        return accessibilityManager;
    }
}
