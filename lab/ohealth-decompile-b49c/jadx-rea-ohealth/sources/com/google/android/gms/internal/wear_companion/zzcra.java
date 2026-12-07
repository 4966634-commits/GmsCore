package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.ExperienceClient;
import com.google.android.gms.wearable.Wearable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcra implements zzjsm {
    private final zzcqw zza;
    private final zzjss zzb;

    private zzcra(zzcqw zzcqwVar, zzjss zzjssVar) {
        this.zza = zzcqwVar;
        this.zzb = zzjssVar;
    }

    public static zzcra zzc(zzcqw zzcqwVar, zzjss zzjssVar) {
        return new zzcra(zzcqwVar, zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final ExperienceClient zzb() {
        Context context = (Context) this.zzb.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        ExperienceClient experienceClient = Wearable.getExperienceClient(context);
        Intrinsics.checkNotNullExpressionValue(experienceClient, "getExperienceClient(...)");
        zzjsr.zzb(experienceClient);
        return experienceClient;
    }
}
