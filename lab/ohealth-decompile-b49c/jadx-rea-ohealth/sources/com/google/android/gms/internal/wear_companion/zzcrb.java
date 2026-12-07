package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.NodeClient;
import com.google.android.gms.wearable.Wearable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcrb implements zzjsm {
    private final zzcqw zza;
    private final zzjss zzb;

    private zzcrb(zzcqw zzcqwVar, zzjss zzjssVar) {
        this.zza = zzcqwVar;
        this.zzb = zzjssVar;
    }

    public static zzcrb zzc(zzcqw zzcqwVar, zzjss zzjssVar) {
        return new zzcrb(zzcqwVar, zzjssVar);
    }

    public static NodeClient zzd(zzcqw zzcqwVar, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NodeClient nodeClient = Wearable.getNodeClient(context);
        Intrinsics.checkNotNullExpressionValue(nodeClient, "getNodeClient(...)");
        zzjsr.zzb(nodeClient);
        return nodeClient;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final NodeClient zzb() {
        return zzd(this.zza, (Context) this.zzb.zzb());
    }
}
