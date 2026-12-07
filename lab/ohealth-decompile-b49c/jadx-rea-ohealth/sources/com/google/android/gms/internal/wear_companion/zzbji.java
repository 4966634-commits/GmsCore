package com.google.android.gms.internal.wear_companion;

import androidx.annotation.AnyThread;
import com.google.android.gms.wearable.DataMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public interface zzbji {
    static /* synthetic */ Object zzb(zzbji zzbjiVar, String str, byte[] bArr, Map map, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return zzbjiVar.zza(str, bArr, map, true, continuation);
    }

    Object zza(String str, byte[] bArr, Map map, boolean z, Continuation continuation);

    @AnyThread
    Object zzc(String str, DataMap dataMap, boolean z, Continuation continuation);

    @AnyThread
    Object zzd(zzbjh zzbjhVar, Continuation continuation);
}
