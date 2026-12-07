package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.esim.provisioning.common.steps.ConfirmDownloadSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzdim extends ConfirmDownloadSetupStep {
    public static final zzdik zza = new zzdik(null);
    private static final String[] zzo = zzbni.zza(zzdgx.zzd(), "[ConfirmDownloadSetupStep]");
    private final /* synthetic */ zzdgw zzb;
    private final String zzc;
    private final zzdey zzd;
    private final zzdjc zze;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzf;
    private final zzbpj zzg;
    private final zzius zzh;
    private final zzhab zzi;
    private final CoroutineScope zzj;
    private final zzbpg zzk;
    private StepCompletionProvider zzl;
    private zzbpi zzm;
    private final ValueStream zzn;

    public zzdim(String nodeId, zzdey esimCommunicator, zzdjc provisioningState, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfig, zzbmi mainCoroutineDispatcher, zzbpj zzbpjVar, zzius cwEsimBuilder, zzhab stepCounterFactory) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(esimCommunicator, "esimCommunicator");
        Intrinsics.checkNotNullParameter(provisioningState, "provisioningState");
        Intrinsics.checkNotNullParameter(carrierConfig, "carrierConfig");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(cwEsimBuilder, "cwEsimBuilder");
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        this.zzb = new zzdgw(cwEsimBuilder);
        this.zzc = nodeId;
        this.zzd = esimCommunicator;
        this.zze = provisioningState;
        this.zzf = carrierConfig;
        this.zzg = zzbpjVar;
        this.zzh = cwEsimBuilder;
        this.zzi = stepCounterFactory;
        this.zzj = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza());
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzk = zzbpgVar;
        this.zzn = zzbpgVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.common.steps.ConfirmDownloadSetupStep
    public final void finish() {
        StepCompletionProvider stepCompletionProvider = null;
        if (this.zze instanceof zzdja) {
            ConfirmDownloadSetupStep.Status status = (ConfirmDownloadSetupStep.Status) this.zzk.zza();
            if ((status != null ? status.getState() : null) == ConfirmDownloadSetupStep.State.IN_PROGRESS) {
                throw new IllegalStateException("Profile check in progress");
            }
        } else {
            ConfirmDownloadSetupStep.Status status2 = (ConfirmDownloadSetupStep.Status) this.zzk.zza();
            if ((status2 != null ? status2.getState() : null) != ConfirmDownloadSetupStep.State.AVAILABLE) {
                throw new IllegalStateException("Profile unavailable");
            }
        }
        StepCompletionProvider stepCompletionProvider2 = this.zzl;
        if (stepCompletionProvider2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider2 = null;
        }
        if (stepCompletionProvider2.isValid()) {
            StepCompletionProvider stepCompletionProvider3 = this.zzl;
            if (stepCompletionProvider3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            } else {
                stepCompletionProvider = stepCompletionProvider3;
            }
            stepCompletionProvider.finish();
            return;
        }
        String[] strArr = zzo;
        if (Log.isLoggable(strArr[0], 6)) {
            for (String str : StringsKt.chunked("StepCompletionProvider is already invalidated", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.common.steps.ConfirmDownloadSetupStep
    public final ValueStream<ConfirmDownloadSetupStep.Status> getStatus() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        zzdjc zzdjcVar = this.zze;
        return !(zzdjcVar instanceof zzdja) || (((zzdja) zzdjcVar).zzb() instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zza);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzl = stepCompletionProvider;
        zzbpj zzbpjVar = this.zzg;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzb, this.zzb.zza(), 0L, 4, null);
        }
        this.zzm = zzbpjVar != null ? zzbpjVar.zze(zzdgv.zzm, this.zzb.zza()) : null;
        BuildersKt__Builders_commonKt.launch$default(this.zzj, null, null, new zzdil(this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        zzbpj zzbpjVar = this.zzg;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzc, this.zzb.zza(), 0L, 4, null);
        }
        zzbpi zzbpiVar = this.zzm;
        if (zzbpiVar != null) {
            zzbpiVar.zza();
        }
    }

    public final String toString() {
        zzbpg zzbpgVar = this.zzk;
        boolean zIsAvailable = isAvailable();
        Object objZza = zzbpgVar.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 44 + String.valueOf(objZza).length() + 1);
        sb.append("ConfirmDownloadSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
