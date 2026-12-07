package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.libraries.wear.companion.watch.Watch;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzgow extends zzgot {
    private final zzhxi zza;
    private final zzgzz zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgow(zzhab stepCounterFactory, zzbpj eventLogger, Context appContext, zzhxi watchApi, zzgzz setupStateInternal, CoroutineDispatcher mainDispatcher, zzdrl featureFlags) {
        super(stepCounterFactory, eventLogger, zzgox.zza, appContext, true, mainDispatcher, featureFlags);
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zza = watchApi;
        this.zzb = setupStateInternal;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgot
    public final /* synthetic */ Watch zzj() {
        zzbzc zzbzcVarZzao = this.zzb.zzao();
        if (zzbzcVarZzao != null) {
            return this.zza.zzh(zzbzcVarZzao.zza(), false);
        }
        return null;
    }
}
