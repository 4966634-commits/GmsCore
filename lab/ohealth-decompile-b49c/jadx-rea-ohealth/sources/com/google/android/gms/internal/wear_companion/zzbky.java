package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.DataClient;
import com.google.android.gms.wearable.Wearable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbky implements zzjsm {
    private final zzjss zza;

    private zzbky(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbky zza(zzjss zzjssVar) {
        return new zzbky(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        DataClient dataClient = Wearable.getDataClient(context);
        Intrinsics.checkNotNullExpressionValue(dataClient, "getDataClient(...)");
        zzjsr.zzb(dataClient);
        return dataClient;
    }
}
