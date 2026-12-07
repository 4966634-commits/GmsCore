package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.ConsentClient;
import com.google.android.gms.wearable.Wearable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcqz implements zzjsm {
    private final zzcqw zza;
    private final zzjss zzb;

    private zzcqz(zzcqw zzcqwVar, zzjss zzjssVar) {
        this.zza = zzcqwVar;
        this.zzb = zzjssVar;
    }

    public static zzcqz zzc(zzcqw zzcqwVar, zzjss zzjssVar) {
        return new zzcqz(zzcqwVar, zzjssVar);
    }

    public static ConsentClient zzd(zzcqw zzcqwVar, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConsentClient consentClient = Wearable.getConsentClient(context);
        Intrinsics.checkNotNullExpressionValue(consentClient, "getConsentClient(...)");
        zzjsr.zzb(consentClient);
        return consentClient;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final ConsentClient zzb() {
        return zzd(this.zza, (Context) this.zzb.zzb());
    }
}
