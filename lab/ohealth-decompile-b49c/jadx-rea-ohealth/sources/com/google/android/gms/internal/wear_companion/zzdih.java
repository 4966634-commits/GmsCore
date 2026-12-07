package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.telephony.SubscriptionManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdih implements zzjsm {
    private final zzjss zza;

    private zzdih(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdih zzc(zzjss zzjssVar) {
        return new zzdih(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final SubscriptionManager zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("telephony_subscription_service");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.SubscriptionManager");
        SubscriptionManager subscriptionManager = (SubscriptionManager) systemService;
        zzjsr.zzb(subscriptionManager);
        return subscriptionManager;
    }
}
