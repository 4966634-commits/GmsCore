package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzcsh implements Function1 {
    static final /* synthetic */ zzcsh zza = new zzcsh();

    private /* synthetic */ zzcsh() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzc it = (com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzc) obj;
        zzcsi zzcsiVar = zzcsw.zza;
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof com.google.android.libraries.wear.companion.companiondevicemanager.internal.zza ? ((com.google.android.libraries.wear.companion.companiondevicemanager.internal.zza) it).zza() : com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd.zza;
    }
}
