package com.google.android.libraries.wear.companion.remoteintent.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
final class zze implements Function1 {
    final /* synthetic */ OpenRemoteIntentService zza;
    final /* synthetic */ zzg zzb;

    public zze(OpenRemoteIntentService openRemoteIntentService, zzg zzgVar) {
        this.zza = openRemoteIntentService;
        this.zzb = zzgVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        this.zza.zza().zzb("/remote_intent/result", this.zzb);
        return Unit.INSTANCE;
    }
}
