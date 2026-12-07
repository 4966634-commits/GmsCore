package com.google.android.gms.internal.wear_companion;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzdnu extends com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzb {
    public static final zzdns zza = new zzdns(null);
    private static final String[] zzd = zzbni.zza(zzdgx.zze(), "[SamsungWebViewCallback]");
    private static final com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzr zze = new com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzr(CollectionsKt.listOf((Object[]) new Long[]{30L, 60L, 300L, 300L, 600L, 1800L, 1800L, 2400L}));
    private final SendChannel zzb;
    private final CoroutineScope zzc;
    private final zzdnt zzf;

    public zzdnu(SendChannel eventChannel, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(eventChannel, "eventChannel");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.zzb = eventChannel;
        this.zzc = coroutineScope;
        this.zzf = new zzdnt(this);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzi
    public final /* synthetic */ Object zzb() {
        return this.zzf;
    }
}
