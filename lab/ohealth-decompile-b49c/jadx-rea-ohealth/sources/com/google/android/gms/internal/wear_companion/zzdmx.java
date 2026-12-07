package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.CompletionStatus;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.WaitProfileDownloadSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzdmx extends WaitProfileDownloadSetupStep {
    public static final zzdmv zza = new zzdmv(null);
    private static final String[] zzp = zzbni.zza(zzdgx.zzd(), "[WaitProfileDownloadSetupStep]");
    private final /* synthetic */ zzdgw zzb;
    private final zzdks zzc;
    private final zzdja zzd;
    private final zzbmh zze;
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

    public zzdmx(zzdks odsaManager, zzdja setupState, zzbmh ioCoroutineDispatcher, zzdnn odsaLockOwner, zzbpj zzbpjVar, zzius cwEsimBuilder, zzhab stepCounterFactory) {
        Intrinsics.checkNotNullParameter(odsaManager, "odsaManager");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(odsaLockOwner, "odsaLockOwner");
        Intrinsics.checkNotNullParameter(cwEsimBuilder, "cwEsimBuilder");
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        this.zzb = new zzdgw(cwEsimBuilder);
        this.zzc = odsaManager;
        this.zzd = setupState;
        this.zze = ioCoroutineDispatcher;
        this.zzf = odsaLockOwner;
        this.zzg = zzbpjVar;
        this.zzh = cwEsimBuilder;
        this.zzi = stepCounterFactory;
        this.zzk = CoroutineScopeKt.CoroutineScope(ioCoroutineDispatcher.zza());
        zzbpg zzbpgVar = new zzbpg(WaitProfileDownloadSetupStep.Status.NOT_STARTED);
        this.zzl = zzbpgVar;
        this.zzo = zzbpgVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.WaitProfileDownloadSetupStep
    public final void finish() {
        if (this.zzl.zza() != WaitProfileDownloadSetupStep.Status.FINISHED) {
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

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.WaitProfileDownloadSetupStep
    public final ValueStream<WaitProfileDownloadSetupStep.Status> getStatus() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        zzdja zzdjaVar = this.zzd;
        return Intrinsics.areEqual(zzdjaVar.zzj(), com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzm.zza) || Intrinsics.areEqual(zzdjaVar.zzj(), com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzj.zza);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzbpj zzbpjVar = this.zzg;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzb, this.zzb.zza(), 0L, 4, null);
        }
        this.zzn = zzbpjVar != null ? zzbpjVar.zze(zzdgv.zzq, this.zzb.zza()) : null;
        String[] strArr = zzp;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            for (String str2 : StringsKt.chunked("Started", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        }
        this.zzm = stepCompletionProvider;
        if (this.zzj == null) {
            this.zzj = BuildersKt__Builders_commonKt.launch$default(this.zzk, null, null, new zzdmw(this, null), 3, null);
            return;
        }
        String str4 = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
            for (String str5 : StringsKt.chunked("WaitProfileDownloadSetupStep already started", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str6 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb2.append(str6);
                sb2.append(" ");
                sb2.append(str5);
                Log.d(strArr[0], sb2.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        CompletionStatus completionStatus = this.zzd.zzj();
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
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 48 + String.valueOf(objZza).length() + 1);
        sb.append("WaitProfileDownloadSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
