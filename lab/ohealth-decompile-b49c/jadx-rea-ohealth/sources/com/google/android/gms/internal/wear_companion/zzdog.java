package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzdog extends com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzd {
    public static final zzdnz zza = new zzdnz(null);
    private static final String[] zzf = zzbni.zza(zzdgx.zze(), "[Ts43JsWebViewCallbackImpl]");
    private final SendChannel zzb;
    private final CoroutineScope zzc;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzd;
    private final Ts43JsInterface zze;

    public zzdog(SendChannel eventChannel, CoroutineScope coroutineScope, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfigurations) {
        Intrinsics.checkNotNullParameter(eventChannel, "eventChannel");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(carrierConfigurations, "carrierConfigurations");
        this.zzb = eventChannel;
        this.zzc = coroutineScope;
        this.zzd = carrierConfigurations;
        this.zze = new zzdof(this);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzi
    public final /* synthetic */ Object zzb() {
        return this.zze;
    }
}
