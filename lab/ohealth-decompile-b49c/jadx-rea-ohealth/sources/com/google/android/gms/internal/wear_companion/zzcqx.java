package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.ChannelClient;
import com.google.android.gms.wearable.Wearable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcqx implements zzjsm {
    private final zzcqw zza;
    private final zzjss zzb;

    private zzcqx(zzcqw zzcqwVar, zzjss zzjssVar) {
        this.zza = zzcqwVar;
        this.zzb = zzjssVar;
    }

    public static zzcqx zzc(zzcqw zzcqwVar, zzjss zzjssVar) {
        return new zzcqx(zzcqwVar, zzjssVar);
    }

    public static ChannelClient zzd(zzcqw zzcqwVar, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ChannelClient channelClient = Wearable.getChannelClient(context);
        Intrinsics.checkNotNullExpressionValue(channelClient, "getChannelClient(...)");
        zzjsr.zzb(channelClient);
        return channelClient;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final ChannelClient zzb() {
        return zzd(this.zza, (Context) this.zzb.zzb());
    }
}
