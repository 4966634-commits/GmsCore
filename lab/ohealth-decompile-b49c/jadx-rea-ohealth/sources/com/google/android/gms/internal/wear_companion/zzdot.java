package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzdot extends com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzc {
    public static final zzdol zza = new zzdol(null);
    private static final String[] zzf = zzbni.zza(zzdgx.zze(), "[Ts43V6JsWebViewCallbackImpl]");
    private final SendChannel zzb;
    private final CoroutineScope zzc;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzd;
    private final Ts43V6JsInterface zze;

    public zzdot(SendChannel eventChannel, CoroutineScope coroutineScope, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfigurations) {
        Intrinsics.checkNotNullParameter(eventChannel, "eventChannel");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(carrierConfigurations, "carrierConfigurations");
        this.zzb = eventChannel;
        this.zzc = coroutineScope;
        this.zzd = carrierConfigurations;
        this.zze = new zzdos(this);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzi
    public final /* synthetic */ Object zzb() {
        return this.zze;
    }
}
