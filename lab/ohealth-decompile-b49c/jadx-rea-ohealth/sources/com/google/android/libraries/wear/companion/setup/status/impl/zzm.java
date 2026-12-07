package com.google.android.libraries.wear.companion.setup.status.impl;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzbmi;
import com.google.android.gms.internal.wear_companion.zzdsr;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes4.dex */
public final class zzm implements zzdsr {
    private final Context zza;
    private final zzbmi zzb;
    private final zzg zzc;

    public zzm(Context context, zzbmi mainCoroutineDispatcher, zzg setupStatusModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(setupStatusModel, "setupStatusModel");
        this.zza = context;
        this.zzb = mainCoroutineDispatcher;
        this.zzc = setupStatusModel;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        zzn.zza.zzg(zzj.zza);
        FlowKt.launchIn(FlowKt.onEach(this.zzc.zzb(), new zzl(this, null)), CoroutineScopeKt.CoroutineScope(this.zzb.zza()));
    }
}
