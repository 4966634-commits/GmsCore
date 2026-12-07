package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43V6JsInterface;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzdok extends com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzc {
    public static final zzdoh zza = new zzdoh(null);
    private static final String[] zze = zzbni.zza(zzdgx.zze(), "[Ts43V6DismissOnlyCallback]");
    private final SendChannel zzb;
    private final CoroutineScope zzc;
    private final Ts43V6JsInterface zzd;

    public zzdok(SendChannel eventChannel, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(eventChannel, "eventChannel");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.zzb = eventChannel;
        this.zzc = coroutineScope;
        this.zzd = new zzdoj(this);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzi
    public final /* synthetic */ Object zzb() {
        return this.zzd;
    }
}
