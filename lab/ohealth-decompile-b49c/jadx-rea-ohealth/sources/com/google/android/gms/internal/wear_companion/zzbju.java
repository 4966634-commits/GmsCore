package com.google.android.gms.internal.wear_companion;

import androidx.annotation.WorkerThread;
import com.google.android.gms.wearable.DataItemAsset;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzbju implements zzbjc {
    final /* synthetic */ zzbkc zza;
    private final DataItemAsset zzb;

    public zzbju(zzbkc zzbkcVar, DataItemAsset dataItemAsset) {
        Intrinsics.checkNotNullParameter(dataItemAsset, "dataItemAsset");
        this.zza = zzbkcVar;
        Object objFreeze = dataItemAsset.freeze();
        Intrinsics.checkNotNullExpressionValue(objFreeze, "freeze(...)");
        this.zzb = (DataItemAsset) objFreeze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjc
    public final DataItemAsset zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjc
    @WorkerThread
    public final Object zzb(Continuation continuation) throws IOException {
        return this.zza.zzj(this.zzb, continuation);
    }
}
