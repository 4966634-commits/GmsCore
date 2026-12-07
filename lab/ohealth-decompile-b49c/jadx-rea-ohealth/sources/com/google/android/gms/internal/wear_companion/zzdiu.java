package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.util.Log;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.esim.provisioning.common.steps.DownloadProfileSetupStep;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.CompletionStatus;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzdiu extends DownloadProfileSetupStep {
    public static final zzdiq zza = new zzdiq(null);
    private static final String[] zzr = zzbni.zza(zzdgx.zzd(), "[DownloadProfileSetupStep]");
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
    private final Object zzl;
    private Function1 zzm;
    private StepCompletionProvider zzn;
    private Job zzo;
    private zzbpi zzp;
    private final ValueStream zzq;

    public zzdiu(String nodeId, zzdey esimCommunicator, zzdjc provisioningState, zzbmi mainCoroutineDispatcher, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfigurationProvider, zzbpj zzbpjVar, zzius cwEsimBuilder, zzhab stepCounterFactory) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(esimCommunicator, "esimCommunicator");
        Intrinsics.checkNotNullParameter(provisioningState, "provisioningState");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(carrierConfigurationProvider, "carrierConfigurationProvider");
        Intrinsics.checkNotNullParameter(cwEsimBuilder, "cwEsimBuilder");
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        this.zzb = new zzdgw(cwEsimBuilder);
        this.zzc = nodeId;
        this.zzd = esimCommunicator;
        this.zze = provisioningState;
        this.zzf = carrierConfigurationProvider;
        this.zzg = zzbpjVar;
        this.zzh = cwEsimBuilder;
        this.zzi = stepCounterFactory;
        this.zzj = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza());
        zzbpg zzbpgVar = new zzbpg(new DownloadProfileSetupStep.Status(DownloadProfileSetupStep.State.NOT_STARTED, null, false, 6, null));
        this.zzk = zzbpgVar;
        this.zzl = new Object();
        this.zzq = zzbpgVar.zzc();
    }

    public static final /* synthetic */ boolean zzi(zzdiu zzdiuVar) {
        zzdjc zzdjcVar = zzdiuVar.zze;
        return (zzdjcVar instanceof zzdjb) || (zzdjcVar instanceof zzdiy) || (zzdjcVar instanceof zzdja);
    }

    public static final /* synthetic */ boolean zzj(zzdiu zzdiuVar) {
        zzdiv zzdivVarZza = zzdiuVar.zze.zza();
        zzdivVarZza.zzd(true);
        zzdivVarZza.zzb("");
        StepCompletionProvider stepCompletionProvider = zzdiuVar.zzn;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        return stepCompletionProvider.navigateBack();
    }

    private final void zzm() {
        Job job = this.zzo;
        if (job != null) {
            Intrinsics.checkNotNull(job);
            if (job.isActive()) {
                String[] strArr = zzr;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str : StringsKt.chunked("Download not proceed because we already start downloading the profile.", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.w(strArr[0], sb.toString());
                    }
                    return;
                }
                return;
            }
        }
        this.zzo = BuildersKt__Builders_commonKt.launch$default(this.zzj, null, null, new zzdit(this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.common.steps.DownloadProfileSetupStep
    public final void finish() {
        DownloadProfileSetupStep.Status status = (DownloadProfileSetupStep.Status) this.zzk.zza();
        StepCompletionProvider stepCompletionProvider = null;
        DownloadProfileSetupStep.State state = status != null ? status.getState() : null;
        if (state == DownloadProfileSetupStep.State.IN_PROGRESS || state == DownloadProfileSetupStep.State.NOT_STARTED) {
            throw new IllegalStateException("Cannot finish setup when download is in progress.");
        }
        synchronized (this.zzl) {
            try {
                Function1 function1 = this.zzm;
                if (function1 != null) {
                    this.zzd.zzc(this.zzc, function1);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        StepCompletionProvider stepCompletionProvider2 = this.zzn;
        if (stepCompletionProvider2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider2 = null;
        }
        if (stepCompletionProvider2.isValid()) {
            StepCompletionProvider stepCompletionProvider3 = this.zzn;
            if (stepCompletionProvider3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            } else {
                stepCompletionProvider = stepCompletionProvider3;
            }
            stepCompletionProvider.finish();
            return;
        }
        String[] strArr = zzr;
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

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.common.steps.DownloadProfileSetupStep
    public final String getCarrierName() {
        return this.zze.zza().zze();
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.common.steps.DownloadProfileSetupStep
    public final Uri getCarrierSupportContactNumber() {
        return this.zzf.zzg();
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.common.steps.DownloadProfileSetupStep
    public final String getCarrierSupportUrl() {
        return this.zzf.zzh();
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.common.steps.DownloadProfileSetupStep
    public final ValueStream<DownloadProfileSetupStep.Status> getStatus() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        zzdjc zzdjcVar = this.zze;
        if (!(zzdjcVar instanceof zzdiy) || ((zzdiy) zzdjcVar).zza().zze() != null) {
            return !(zzdjcVar instanceof zzdja) || (((zzdja) zzdjcVar).zzb() instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zza);
        }
        String[] strArr = zzr;
        if (Log.isLoggable(strArr[0], 6)) {
            for (String str : StringsKt.chunked("Download step not available for default SM-DP flow, null carrier name", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString());
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzn = stepCompletionProvider;
        zzbpj zzbpjVar = this.zzg;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzb, this.zzb.zza(), 0L, 4, null);
        }
        this.zzp = zzbpjVar != null ? zzbpjVar.zze(zzdgv.zzn, this.zzb.zza()) : null;
        zzm();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        zzbpj zzbpjVar = this.zzg;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzc, this.zzb.zza(), 0L, 4, null);
        }
        zzbpi zzbpiVar = this.zzp;
        if (zzbpiVar != null) {
            zzbpiVar.zza();
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.common.steps.DownloadProfileSetupStep
    public final void retry() {
        zzm();
    }

    public final String toString() {
        zzbpg zzbpgVar = this.zzk;
        boolean zIsAvailable = isAvailable();
        Object objZza = zzbpgVar.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 44 + String.valueOf(objZza).length() + 1);
        sb.append("DownloadProfileSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }

    public final void zza(CompletionStatus completionStatus) {
        Intrinsics.checkNotNullParameter(completionStatus, "completionStatus");
        this.zzb.zzb(completionStatus);
    }
}
