package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.CompletionStatus;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.CarrierOperationSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzdms extends CarrierOperationSetupStep {
    public static final zzdmq zza = new zzdmq(null);
    private static final String[] zzp = zzbni.zza(zzdgx.zzd(), "[CarrierOperationSetupStep]");
    private final /* synthetic */ zzdgw zzb;
    private final String zzc;
    private final zzdks zzd;
    private final zzdja zze;
    private final zzdnn zzf;
    private final zzbpj zzg;
    private final zzius zzh;
    private final zzhab zzi;
    private Job zzj;
    private final CoroutineScope zzk;
    private final zzbpg zzl;
    private StepCompletionProvider zzm;
    private zzbpi zzn;
    private final ValueStream zzo;
    private final zzdmg zzq;

    public zzdms(String nodeId, zzdks odsaManager, zzdja setupState, zzdmg activationEventChannelProvider, zzbmi mainCoroutineDispatcher, zzdnn odsaLockOwner, zzbpj zzbpjVar, zzius cwEsimBuilder, zzhab stepCounterFactory) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(odsaManager, "odsaManager");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(activationEventChannelProvider, "activationEventChannelProvider");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(odsaLockOwner, "odsaLockOwner");
        Intrinsics.checkNotNullParameter(cwEsimBuilder, "cwEsimBuilder");
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        this.zzb = new zzdgw(cwEsimBuilder);
        this.zzc = nodeId;
        this.zzd = odsaManager;
        this.zze = setupState;
        this.zzq = activationEventChannelProvider;
        this.zzf = odsaLockOwner;
        this.zzg = zzbpjVar;
        this.zzh = cwEsimBuilder;
        this.zzi = stepCounterFactory;
        this.zzk = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza());
        zzbpg zzbpgVar = new zzbpg(CarrierOperationSetupStep.Status.NOT_STARTED);
        this.zzl = zzbpgVar;
        this.zzo = zzbpgVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.CarrierOperationSetupStep
    public final void finish() {
        if (this.zzl.zza() != CarrierOperationSetupStep.Status.FINISHED) {
            throw new IllegalStateException("Carrier operation not finished");
        }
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
        String[] strArr = zzp;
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

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.CarrierOperationSetupStep
    public final ValueStream<CarrierOperationSetupStep.Status> getStatus() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        zzdja zzdjaVar = this.zze;
        return (!(zzdjaVar.zzj() instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzh) || zzdjaVar.zzh() || (zzdjaVar.zzb() instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zza)) ? false : true;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzbpj zzbpjVar = this.zzg;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzb, this.zzb.zza(), 0L, 4, null);
        }
        this.zzn = zzbpjVar != null ? zzbpjVar.zze(zzdgv.zzo, this.zzb.zza()) : null;
        this.zzm = stepCompletionProvider;
        if (this.zzj == null) {
            this.zzj = BuildersKt__Builders_commonKt.launch$default(this.zzk, null, null, new zzdmr(this, null), 3, null);
            return;
        }
        String[] strArr = zzp;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Carrier operation already started", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        this.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzl.zza);
        this.zzl.zzb(CarrierOperationSetupStep.Status.FINISHED);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        CompletionStatus completionStatus = this.zze.zzj();
        Intrinsics.checkNotNullParameter(completionStatus, "completionStatus");
        zzdgw zzdgwVar = this.zzb;
        zzdgwVar.zzb(completionStatus);
        zzbpj zzbpjVar = this.zzg;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzc, zzdgwVar.zza(), 0L, 4, null);
        }
        zzbpi zzbpiVar = this.zzn;
        if (zzbpiVar != null) {
            zzbpiVar.zza();
        }
        Job job = this.zzj;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzj = null;
    }

    public final String toString() {
        zzbpg zzbpgVar = this.zzl;
        boolean zIsAvailable = isAvailable();
        Object objZza = zzbpgVar.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 45 + String.valueOf(objZza).length() + 1);
        sb.append("CarrierOperationSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
