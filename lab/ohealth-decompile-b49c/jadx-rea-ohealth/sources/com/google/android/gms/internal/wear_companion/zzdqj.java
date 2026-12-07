package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import com.google.android.libraries.wear.companion.init.configuration.EsimConfiguration;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzdqj implements com.google.android.libraries.wear.companion.esim.service.zzd {
    public static final zzdqa zza = new zzdqa(null);
    private static final String[] zzh = zzbni.zza(zzdgx.zza(), "[EsimProfileHandlingServiceManager]");
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzb;
    private final Context zzc;
    private final zzdey zzd;
    private final EsimConfiguration zze;
    private final zzbmi zzf;
    private final WatchApi zzg;

    public zzdqj(com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfigurationProvider, Context context, zzdey esimCommunicator, EsimConfiguration esimConfiguration, zzbmi mainCoroutineDispatcher, WatchApi watchApi) {
        Intrinsics.checkNotNullParameter(carrierConfigurationProvider, "carrierConfigurationProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(esimCommunicator, "esimCommunicator");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        this.zzb = carrierConfigurationProvider;
        this.zzc = context;
        this.zzd = esimCommunicator;
        this.zze = esimConfiguration;
        this.zzf = mainCoroutineDispatcher;
        this.zzg = watchApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzj(Watch watch, Continuation continuation) {
        Object objCollect = FlowKt.distinctUntilChanged(watch.getEsimModel().getActiveSubscriptionsForProvisioning().toFlow()).collect(new zzdqi(this, watch), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("EsimProfileHandlingServiceManager:");
        writer.zzb(writer.zza() + 1);
        try {
            this.zzb.zza(writer);
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.service.zzd
    @SuppressLint({"MissingPermission"})
    public final void zzb() {
        File externalFilesDir = this.zzc.getExternalFilesDir(null);
        Configuration configurationZza = zzdej.zza.zza(new File(externalFilesDir != null ? externalFilesDir.getAbsolutePath() : null, "testConfig.json"));
        if (configurationZza != null) {
            this.zzb.zzG(configurationZza);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzf.zza()), null, null, new zzdqg(this, null), 3, null);
    }
}
