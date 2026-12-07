package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzeiw {
    private final Flow zza;

    public zzeiw(Context context, CoroutineDispatcher dispatcher, zzejm platformControllersRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(platformControllersRepository, "platformControllersRepository");
        this.zza = zzekc.zza.zza(FlowKt.distinctUntilChanged(new zzeiv(FlowKt.flowOn(platformControllersRepository.zza(), dispatcher))), new zzejx(null), new zzeis(context, null));
    }

    public final Flow zza() {
        return this.zza;
    }
}
