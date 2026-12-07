package com.google.android.libraries.wear.companion.locale.impl;

import android.annotation.SuppressLint;
import com.google.android.gms.internal.wear_companion.zzbmi;
import com.google.android.gms.internal.wear_companion.zzdsy;
import com.google.android.gms.wearable.CapabilityClient;
import com.google.android.gms.wearable.CapabilityInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes4.dex */
public final class zzf implements CapabilityClient.OnCapabilityChangedListener {
    private final zzdsy zza;
    private final zzbmi zzb;

    public zzf(zzdsy localeUpdater, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(localeUpdater, "localeUpdater");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = localeUpdater;
        this.zzb = mainCoroutineDispatcher;
    }

    @Override // com.google.android.gms.wearable.CapabilityClient.OnCapabilityChangedListener, com.google.android.gms.wearable.CapabilityApi.CapabilityListener
    public final void onCapabilityChanged(CapabilityInfo capabilityInfo) {
        Intrinsics.checkNotNullParameter(capabilityInfo, "capabilityInfo");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zze(this, null), 3, null);
    }
}
