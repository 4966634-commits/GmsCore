package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.Ts43JsInterface;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzdny extends com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzd {
    public static final zzdnv zza = new zzdnv(null);
    private static final String[] zze = zzbni.zza(zzdgx.zze(), "[Ts43DismissOnlyCallback]");
    private final SendChannel zzb;
    private final CoroutineScope zzc;
    private final Ts43JsInterface zzd;

    public zzdny(SendChannel eventChannel, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(eventChannel, "eventChannel");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.zzb = eventChannel;
        this.zzc = coroutineScope;
        this.zzd = new zzdnx(this);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzi
    public final /* synthetic */ Object zzb() {
        return this.zzd;
    }
}
