package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.ClearcutLoggingClient;
import com.google.android.gms.wearable.Wearable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhth implements zzjsm {
    private final zzjss zza;

    private zzhth(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzhth zza(zzjss zzjssVar) {
        return new zzhth(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zza.zzb();
        zzhtg zzhtgVar = zzhtg.zza;
        Intrinsics.checkNotNullParameter(context, "context");
        ClearcutLoggingClient clearcutLoggingClient = Wearable.getClearcutLoggingClient(context);
        Intrinsics.checkNotNullExpressionValue(clearcutLoggingClient, "getClearcutLoggingClient(...)");
        zzjsr.zzb(clearcutLoggingClient);
        return clearcutLoggingClient;
    }
}
