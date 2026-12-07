package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.util.Log;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.CompletionStatus;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.OdsaCompleteSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdmu extends OdsaCompleteSetupStep {
    public static final zzdmt zza = new zzdmt(null);
    private static final String[] zzo = zzbni.zza(zzdgx.zzd(), "[OdsaCompleteSetupStep]");
    private final /* synthetic */ zzdgw zzb;
    private final String zzc;
    private final zzdja zzd;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zze;
    private final Configuration zzf;
    private final zzdnn zzg;
    private final zzdcx zzh;
    private final zzbpj zzi;
    private final zzius zzj;
    private final zzhab zzk;
    private boolean zzl;
    private StepCompletionProvider zzm;
    private zzbpi zzn;

    public zzdmu(String nodeId, zzdja setupState, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfig, Configuration configuration, zzdnn odsaLockOwner, zzdcx esimProfileCacheManager, zzbpj zzbpjVar, zzius cwEsimBuilder, zzhab stepCounterFactory) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(carrierConfig, "carrierConfig");
        Intrinsics.checkNotNullParameter(odsaLockOwner, "odsaLockOwner");
        Intrinsics.checkNotNullParameter(esimProfileCacheManager, "esimProfileCacheManager");
        Intrinsics.checkNotNullParameter(cwEsimBuilder, "cwEsimBuilder");
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        this.zzb = new zzdgw(cwEsimBuilder);
        this.zzc = nodeId;
        this.zzd = setupState;
        this.zze = carrierConfig;
        this.zzf = configuration;
        this.zzg = odsaLockOwner;
        this.zzh = esimProfileCacheManager;
        this.zzi = zzbpjVar;
        this.zzj = cwEsimBuilder;
        this.zzk = stepCounterFactory;
        this.zzl = true;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.OdsaCompleteSetupStep
    public final void finishSetup() {
        this.zzl = false;
        StepCompletionProvider stepCompletionProvider = this.zzm;
        StepCompletionProvider stepCompletionProvider2 = null;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        if (stepCompletionProvider.isValid()) {
            StepCompletionProvider stepCompletionProvider3 = this.zzm;
            if (stepCompletionProvider3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            } else {
                stepCompletionProvider2 = stepCompletionProvider3;
            }
            stepCompletionProvider2.finish();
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

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.OdsaCompleteSetupStep
    public final OdsaCompleteSetupStep.CompletionInfo getCompletionInfo() {
        OdsaCompleteSetupStep.Status status;
        CompletionStatus completionStatusZzj = this.zzd.zzj();
        String message = null;
        if (completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzm) {
            status = OdsaCompleteSetupStep.Status.SUCCESS;
        } else if (completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzj) {
            status = OdsaCompleteSetupStep.Status.DOWNLOADING;
        } else if (completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zze) {
            status = OdsaCompleteSetupStep.Status.AUTHENTICATION_ERROR;
        } else if (completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzi) {
            status = OdsaCompleteSetupStep.Status.NOT_ELIGIBLE;
        } else if (completionStatusZzj instanceof CompletionStatus.WebViewError) {
            message = ((CompletionStatus.WebViewError) completionStatusZzj).getUrl();
            status = OdsaCompleteSetupStep.Status.WEBVIEW_ERROR;
        } else if (completionStatusZzj instanceof CompletionStatus.CarrierError) {
            message = ((CompletionStatus.CarrierError) completionStatusZzj).getMessage();
            status = OdsaCompleteSetupStep.Status.CARRIER_ERROR;
        } else {
            status = completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzf ? OdsaCompleteSetupStep.Status.CELLULAR_DATA_REQUIRED : completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzk ? OdsaCompleteSetupStep.Status.SERVER_FAILURE : completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzg ? OdsaCompleteSetupStep.Status.FORBIDDEN : OdsaCompleteSetupStep.Status.SUBSCRIPTION_ERROR;
        }
        OdsaCompleteSetupStep.Status status2 = status;
        String str = message;
        Configuration configuration = this.zzf;
        if (configuration != null) {
            return new OdsaCompleteSetupStep.CompletionInfo(status2, str, configuration.getRebootNeeded(), configuration.getDisplayName(), Uri.parse(configuration.getSupportNumber()), configuration.getSupportUrl());
        }
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zze;
        return new OdsaCompleteSetupStep.CompletionInfo(status2, str, zzfVar.zzw(), zzfVar.zzf(), zzfVar.zzg(), zzfVar.zzh());
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return this.zzl && !this.zzd.zzh();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzbpj zzbpjVar = this.zzi;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzb, this.zzb.zza(), 0L, 4, null);
        }
        this.zzn = zzbpjVar != null ? zzbpjVar.zze(zzdgv.zzr, this.zzb.zza()) : null;
        zzdja zzdjaVar = this.zzd;
        if (zzdjaVar.zzj() instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzh) {
            String[] strArr = zzo;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Should not arrive at this step when ODSA is not complete", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
        }
        if (!(zzdjaVar.zzj() instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzm)) {
            this.zzh.zzc(this.zzc);
        } else if (!(zzdjaVar.zzb() instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zza)) {
            this.zzh.zzb(this.zzc, 2);
        }
        this.zzm = stepCompletionProvider;
        String[] strArr2 = zzo;
        if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
            for (String str3 : StringsKt.chunked("Odsa setup completes. Release odsa lock", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.d(strArr2[0], sb2.toString());
            }
        }
        this.zzg.zzb();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        CompletionStatus completionStatus = this.zzd.zzj();
        Intrinsics.checkNotNullParameter(completionStatus, "completionStatus");
        zzdgw zzdgwVar = this.zzb;
        zzdgwVar.zzb(completionStatus);
        zzbpj zzbpjVar = this.zzi;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzc, zzdgwVar.zza(), 0L, 4, null);
        }
        zzbpi zzbpiVar = this.zzn;
        if (zzbpiVar != null) {
            zzbpiVar.zza();
        }
    }

    public final String toString() {
        OdsaCompleteSetupStep.Status status;
        OdsaCompleteSetupStep.CompletionInfo completionInfo;
        zzdja zzdjaVar = this.zzd;
        boolean zIsAvailable = isAvailable();
        CompletionStatus completionStatusZzj = zzdjaVar.zzj();
        String message = null;
        if (completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzm) {
            status = OdsaCompleteSetupStep.Status.SUCCESS;
        } else if (completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzj) {
            status = OdsaCompleteSetupStep.Status.DOWNLOADING;
        } else if (completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zze) {
            status = OdsaCompleteSetupStep.Status.AUTHENTICATION_ERROR;
        } else if (completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzi) {
            status = OdsaCompleteSetupStep.Status.NOT_ELIGIBLE;
        } else if (completionStatusZzj instanceof CompletionStatus.WebViewError) {
            message = ((CompletionStatus.WebViewError) completionStatusZzj).getUrl();
            status = OdsaCompleteSetupStep.Status.WEBVIEW_ERROR;
        } else if (completionStatusZzj instanceof CompletionStatus.CarrierError) {
            message = ((CompletionStatus.CarrierError) completionStatusZzj).getMessage();
            status = OdsaCompleteSetupStep.Status.CARRIER_ERROR;
        } else {
            status = completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzf ? OdsaCompleteSetupStep.Status.CELLULAR_DATA_REQUIRED : completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzk ? OdsaCompleteSetupStep.Status.SERVER_FAILURE : completionStatusZzj instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzg ? OdsaCompleteSetupStep.Status.FORBIDDEN : OdsaCompleteSetupStep.Status.SUBSCRIPTION_ERROR;
        }
        OdsaCompleteSetupStep.Status status2 = status;
        String str = message;
        Configuration configuration = this.zzf;
        if (configuration != null) {
            completionInfo = new OdsaCompleteSetupStep.CompletionInfo(status2, str, configuration.getRebootNeeded(), configuration.getDisplayName(), Uri.parse(configuration.getSupportNumber()), configuration.getSupportUrl());
        } else {
            com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zze;
            completionInfo = new OdsaCompleteSetupStep.CompletionInfo(status2, str, zzfVar.zzw(), zzfVar.zzf(), zzfVar.zzg(), zzfVar.zzh());
        }
        OdsaCompleteSetupStep.Status status3 = completionInfo.getStatus();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 41 + String.valueOf(status3).length() + 1);
        sb.append("OdsaCompleteSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(status3);
        sb.append(")");
        return sb.toString();
    }
}
