package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzdow extends com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zze {
    public static final zzdou zza = new zzdou(null);
    private static final String[] zzd = zzbni.zza(zzdgx.zze(), "[VerizonWebViewCallback]");
    private static final com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzs zze = new com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzs(TimeUnit.MINUTES.toSeconds(3), null);
    private final SendChannel zzb;
    private final CoroutineScope zzc;
    private final zzdov zzf;

    public zzdow(SendChannel eventChannel, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(eventChannel, "eventChannel");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.zzb = eventChannel;
        this.zzc = coroutineScope;
        this.zzf = new zzdov(this);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzi
    public final /* synthetic */ Object zzb() {
        return this.zzf;
    }
}
