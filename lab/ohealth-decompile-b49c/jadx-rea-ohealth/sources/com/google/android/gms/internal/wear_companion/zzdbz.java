package com.google.android.gms.internal.wear_companion;

import androidx.annotation.WorkerThread;
import java.util.Map;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

@JvmSuppressWildcards
/* loaded from: classes3.dex */
public final class zzdbz implements zzdbw {
    public static final zzdbx zza = new zzdbx(null);
    private static final String zze;
    private final Map zzb;
    private final zzbji zzc;
    private final zzbmh zzd;

    static {
        String strZzb = zzbne.zzb("EmerNumSyncClient");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzdbz(Map dataSourceMap, zzbji dataClientWriter, zzbmh ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(dataSourceMap, "dataSourceMap");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.zzb = dataSourceMap;
        this.zzc = dataClientWriter;
        this.zzd = ioCoroutineDispatcher;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbw
    @WorkerThread
    public final void zza() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzd.zza()), null, null, new zzdby(this, null), 3, null);
    }
}
