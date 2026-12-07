package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzfwh {
    private static final zzfwf zza = new zzfwf(null);
    private static final String[] zzd = zzbni.zza(zzfwj.zza(), "[SetupStatus]");
    private final Context zzb;
    private final CoroutineDispatcher zzc;
    private final com.google.android.libraries.wear.companion.setup.status.impl.zzg zze;

    public zzfwh(Context context, CoroutineDispatcher dispatcher, com.google.android.libraries.wear.companion.setup.status.impl.zzg setupStatusModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(setupStatusModel, "setupStatusModel");
        this.zzb = context;
        this.zzc = dispatcher;
        this.zze = setupStatusModel;
    }

    public final void zza() {
        FlowKt.launchIn(FlowKt.onEach(this.zze.zzb(), new zzfwg(this, null)), CoroutineScopeKt.CoroutineScope(this.zzc));
    }
}
