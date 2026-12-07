package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzhsv implements zzhst {
    private static final zzhsu zza = new zzhsu(null);
    private static final String[] zze = zzbni.zza(zzhsx.zza(), "[SpeechModelManagerFactoryImpl]");
    private final zzbib zzb;
    private final Context zzc;
    private final CoroutineDispatcher zzd;

    public zzhsv(zzbib capabilityManager, Context context, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.zzb = capabilityManager;
        this.zzc = context;
        this.zzd = dispatcher;
    }
}
