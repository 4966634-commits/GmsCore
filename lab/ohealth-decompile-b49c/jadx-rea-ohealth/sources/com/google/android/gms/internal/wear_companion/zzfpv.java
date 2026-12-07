package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.manager.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfpv implements zzdsr {
    private final a zza;
    private final zzbmi zzb;

    public zzfpv(a settingManager, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = settingManager;
        this.zzb = mainCoroutineDispatcher;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzfpu(this, null), 3, null);
    }
}
