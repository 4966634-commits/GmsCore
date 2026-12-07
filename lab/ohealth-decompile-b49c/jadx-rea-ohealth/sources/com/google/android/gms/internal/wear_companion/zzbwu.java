package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.batching.BatchingManagerApi;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzbwu {
    public static final zzbwu zza = new zzbwu();
    private static final String zzb;

    static {
        String strZzb = zzbne.zzb("BatchingManagerExt");
        zzbni.zzb(strZzb);
        zzb = strZzb;
    }

    private zzbwu() {
    }

    public final Object zza(BatchingManagerApi batchingManagerApi, Iterable iterable, Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new zzbwt(iterable, batchingManagerApi, null), continuation);
    }
}
