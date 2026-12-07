package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.Wearable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcqy implements zzjsm {
    private final zzcqw zza;
    private final zzjss zzb;

    private zzcqy(zzcqw zzcqwVar, zzjss zzjssVar) {
        this.zza = zzcqwVar;
        this.zzb = zzjssVar;
    }

    public static zzcqy zzc(zzcqw zzcqwVar, zzjss zzjssVar) {
        return new zzcqy(zzcqwVar, zzjssVar);
    }

    public static ConnectionClient zzd(zzcqw zzcqwVar, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConnectionClient connectionClient = Wearable.getConnectionClient(context);
        Intrinsics.checkNotNullExpressionValue(connectionClient, "getConnectionClient(...)");
        zzjsr.zzb(connectionClient);
        return connectionClient;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final ConnectionClient zzb() {
        return zzd(this.zza, (Context) this.zzb.zzb());
    }
}
