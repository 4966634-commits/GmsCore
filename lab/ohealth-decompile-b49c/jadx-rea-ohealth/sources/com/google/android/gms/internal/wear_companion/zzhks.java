package com.google.android.gms.internal.wear_companion;

import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep;
import java.time.Instant;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzhks extends RestoreSetupStep {
    public static final /* synthetic */ int zzb = 0;
    private static final zzhjw zzc = new zzhjw(null);
    private static final zzdbp zzr = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[RestoreSetupStep]");
    public Job zza;
    private final zzgzz zzd;
    private final CoroutineDispatcher zze;
    private final zzhkx zzf;
    private final zzgnx zzg;
    private StepCompletionProvider zzh;
    private zzhxk zzi;
    private String zzj;
    private zzbux zzk;

    @GuardedBy("this")
    private final zzbpg zzl;
    private final ValueStream zzm;
    private Deferred zzn;
    private Job zzo;
    private Job zzp;
    private final CoroutineScope zzq;
    private final zzdrl zzs;
    private final zzbhg zzt;

    public zzhks(zzgzz setupState, CoroutineDispatcher mainDispatcher, zzhkx restoreStatusMessageClient, zzgnx setupLogger, zzdrl featureFlags, zzbhg clock) {
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(restoreStatusMessageClient, "restoreStatusMessageClient");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zzd = setupState;
        this.zze = mainDispatcher;
        this.zzf = restoreStatusMessageClient;
        this.zzg = setupLogger;
        this.zzs = featureFlags;
        this.zzt = clock;
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzl = zzbpgVar;
        this.zzm = zzbpgVar.zzc();
        this.zzq = CoroutineScopeKt.CoroutineScope(mainDispatcher);
    }

    public static final /* synthetic */ void zzj(zzhks zzhksVar, zzbuw zzbuwVar) {
        if (zzbuwVar == zzbuw.zza) {
            zzgzz zzgzzVar = zzhksVar.zzd;
            final long epochMilli = Instant.now().toEpochMilli();
            zzr.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhjy
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i = zzhks.zzb;
                    long j = epochMilli;
                    StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 52);
                    sb.append("Update start time: ");
                    sb.append(j);
                    sb.append(" for restore started successfully");
                    return sb.toString();
                }
            });
            zzgzzVar.zzaa(epochMilli);
        }
    }

    private final void zzm(RestoreSetupStep.Status status, String str) {
        if (Intrinsics.areEqual(zzb(), status)) {
            return;
        }
        RestoreSetupStep.Status statusZzb = zzb();
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 21 + String.valueOf(statusZzb).length() + 12 + String.valueOf(status).length() + 1);
        sb.append(str);
        sb.append(" called when step is ");
        sb.append(statusZzb);
        sb.append(" instead of ");
        sb.append(status);
        sb.append(".");
        throw new IllegalStateException(sb.toString());
    }

    private final void zzn() {
        if (Intrinsics.areEqual(zzb(), RestoreSetupStep.Status.InProgress.INSTANCE)) {
            throw new IllegalStateException("Restore in progress");
        }
        Deferred deferred = this.zzn;
        if (deferred != null && deferred.isActive()) {
            throw new IllegalStateException("Skip in progress");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzo(RestoreSetupStep.Status status, Continuation continuation) {
        zzhkr zzhkrVar;
        SuccessOrFailure successOrFailure;
        if (continuation instanceof zzhkr) {
            zzhkrVar = (zzhkr) continuation;
            int i = zzhkrVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhkrVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhkrVar = new zzhkr(this, continuation);
            }
        }
        Object objZzb = zzhkrVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhkrVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            String str = null;
            zzang zzangVar = Intrinsics.areEqual(status, RestoreSetupStep.Status.Skipped.INSTANCE) ? zzang.SKIPPED : Intrinsics.areEqual(status, RestoreSetupStep.Status.Success.INSTANCE) ? zzang.STARTED : null;
            if (zzangVar != null) {
                zzhkx zzhkxVar = this.zzf;
                String str2 = this.zzj;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("peerNodeId");
                } else {
                    str = str2;
                }
                zzhkrVar.zza = status;
                zzhkrVar.zzd = 1;
                objZzb = zzhkx.zzb(zzhkxVar, str, zzangVar, zzhkrVar);
                if (objZzb == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            successOrFailure = SuccessOrFailure.SUCCESS;
            if (!successOrFailure.isSuccess()) {
                this.zzg.zze(this, zzbpm.zzI, true);
                status = new RestoreSetupStep.Status.Failed(RestoreSetupStep.Error.SEND_RESTORE_MESSAGE_FAILED);
            }
            zzc(status);
            return successOrFailure;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        status = (RestoreSetupStep.Status) zzhkrVar.zza;
        ResultKt.throwOnFailure(objZzb);
        successOrFailure = (SuccessOrFailure) objZzb;
        if (successOrFailure == null) {
            successOrFailure = SuccessOrFailure.SUCCESS;
        }
        if (!successOrFailure.isSuccess()) {
        }
        zzc(status);
        return successOrFailure;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzp(zzbpp zzbppVar) {
        this.zzg.zzc(this, zzbpo.zzb, zzbppVar);
        StepCompletionProvider stepCompletionProvider = this.zzh;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void cleanup() {
        Job job = this.zzp;
        if (job != null && job.isActive()) {
            zzr.zzg(zzhjx.zza);
        }
        Job job2 = this.zzp;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep
    public final void finish() {
        zzm(RestoreSetupStep.Status.Success.INSTANCE, "finish()");
        zzp(zzbpp.zzb);
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep
    public final ValueStream<RestoreSetupStep.Status> getStatus() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        if (!this.zzd.zzX().contains(zzakr.RESTORE_SUPPORTED)) {
            return false;
        }
        RestoreSetupStep.Status statusZzb = zzb();
        return ((statusZzb instanceof RestoreSetupStep.Status.Success) || (statusZzb instanceof RestoreSetupStep.Status.Skipped)) ? false : true;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzr.zzg(zzhjz.zza);
        this.zzh = stepCompletionProvider;
        zzhxk zzhxkVarZzaq = this.zzd.zzaq();
        this.zzi = zzhxkVarZzaq;
        if (zzhxkVarZzaq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watch");
            zzhxkVarZzaq = null;
        }
        this.zzj = zzhxkVarZzaq.getPeerId();
        zzhxk zzhxkVar = this.zzi;
        if (zzhxkVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watch");
            zzhxkVar = null;
        }
        this.zzk = zzhxkVar.zzc();
        CoroutineScope coroutineScope = this.zzq;
        this.zzo = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzhkc(this, null), 3, null);
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzhki(this, stepCompletionProvider, null), 3, null);
        Intrinsics.checkNotNullParameter(jobLaunch$default, "<set-?>");
        this.zza = jobLaunch$default;
        if (this.zzp == null) {
            zzbux zzbuxVar = this.zzk;
            if (zzbuxVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wearRestoreModel");
                zzbuxVar = null;
            }
            this.zzp = FlowKt.launchIn(FlowKt.onEach(zzbuxVar.zzf(), new zzhkl(this, null)), coroutineScope);
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        zzhks zzhksVar;
        if (zza().isActive()) {
            zzhksVar = this;
            this.zzg.zze(zzhksVar, zzbpm.zze, false);
            Job.DefaultImpls.cancel$default(zzhksVar.zza(), (CancellationException) null, 1, (Object) null);
        } else {
            zzhksVar = this;
        }
        Job job = zzhksVar.zzo;
        if (job == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusJob");
            job = null;
        }
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep
    public final void showRestoreUi() {
        zzm(RestoreSetupStep.Status.Initialized.INSTANCE, "showRestoreUi()");
        zzn();
        if (zzb() instanceof RestoreSetupStep.Status.PausedForWifi) {
            throw new IllegalStateException("Can't showRestoreUI while paused for wifi");
        }
        zzd(false);
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep
    public final SingleValueStream<SuccessOrFailure> skip() {
        Deferred deferredAsync$default = this.zzn;
        if (deferredAsync$default == null || !deferredAsync$default.isActive()) {
            zzn();
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(this.zzq, null, null, new zzhkm(this, null), 3, null);
            this.zzn = deferredAsync$default;
        }
        return zzcjo.zza(deferredAsync$default, this.zze);
    }

    public final String toString() {
        boolean zIsAvailable = isAvailable();
        RestoreSetupStep.Status statusZzb = zzb();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 36 + String.valueOf(statusZzb).length() + 1);
        sb.append("RestoreSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(statusZzb);
        sb.append(")");
        return sb.toString();
    }

    public final Job zza() {
        Job job = this.zza;
        if (job != null) {
            return job;
        }
        Intrinsics.throwUninitializedPropertyAccessException("restoreJob");
        return null;
    }

    public final RestoreSetupStep.Status zzb() {
        RestoreSetupStep.Status status;
        synchronized (this) {
            status = (RestoreSetupStep.Status) this.zzl.zza();
        }
        return status;
    }

    public final void zzc(RestoreSetupStep.Status status) {
        synchronized (this) {
            if (status != null) {
                try {
                    this.zzl.zzb(status);
                } catch (Throwable th) {
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @VisibleForTesting
    public final void zzd(boolean z) {
        zzc(RestoreSetupStep.Status.InProgress.INSTANCE);
        BuildersKt__Builders_commonKt.launch$default(this.zzq, null, null, new zzhkq(this, z, null), 3, null);
    }
}
