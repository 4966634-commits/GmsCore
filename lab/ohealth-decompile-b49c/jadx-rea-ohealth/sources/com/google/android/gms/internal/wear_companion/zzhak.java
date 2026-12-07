package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection.FactoryResetProtectionSetupStep;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzhak extends FactoryResetProtectionSetupStep {
    private final zzhao zza;
    private final zzgzz zzb;
    private final com.google.android.libraries.wear.companion.accounts.internal.zzc zzc;
    private final CoroutineScope zzd;
    private final zzbpg zze;
    private StepCompletionProvider zzf;
    private Job zzg;
    private final Object zzh;
    private final ValueStream zzi;
    private final zzdrl zzj;

    public zzhak(zzhao frpStatusManager, zzgzz setupState, CoroutineDispatcher mainDispatcher, zzdrl featureFlags, com.google.android.libraries.wear.companion.accounts.internal.zzc accountsTransferController) {
        Intrinsics.checkNotNullParameter(frpStatusManager, "frpStatusManager");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(accountsTransferController, "accountsTransferController");
        this.zza = frpStatusManager;
        this.zzb = setupState;
        this.zzj = featureFlags;
        this.zzc = accountsTransferController;
        this.zzd = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        zzbpg zzbpgVar = new zzbpg(null);
        this.zze = zzbpgVar;
        this.zzh = new Object();
        this.zzi = zzbpgVar.zzc();
    }

    private final void zze(boolean z) {
        synchronized (this.zzh) {
            try {
                ValueStream valueStream = this.zzi;
                if (!Intrinsics.areEqual(valueStream.getCurrentValue(), FactoryResetProtectionSetupStep.Status.AccountTransferNeeded.INSTANCE) && !(valueStream.getCurrentValue() instanceof FactoryResetProtectionSetupStep.Status.Failed)) {
                    throw new IllegalStateException("Status is not AccountTransferNeeded or Failed.");
                }
                this.zze.zzb(FactoryResetProtectionSetupStep.Status.AccountTransferInProgress.INSTANCE);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzd, null, null, new zzhaj(this, z, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection.FactoryResetProtectionSetupStep
    public final void finish() {
        if (!Intrinsics.areEqual(this.zzi.getCurrentValue(), FactoryResetProtectionSetupStep.Status.Success.INSTANCE)) {
            throw new IllegalStateException("Check failed.");
        }
        Job job = this.zzg;
        StepCompletionProvider stepCompletionProvider = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzg = null;
        this.zza.zzc();
        StepCompletionProvider stepCompletionProvider2 = this.zzf;
        if (stepCompletionProvider2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
        } else {
            stepCompletionProvider = stepCompletionProvider2;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection.FactoryResetProtectionSetupStep
    public final ValueStream<FactoryResetProtectionSetupStep.Status> getStatus() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        zzgzz zzgzzVar = this.zzb;
        return !zzgzzVar.isPhoneSwitching() && zzgzzVar.zzX().contains(zzakr.FACTORY_RESET_PROTECTION);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzf = stepCompletionProvider;
        Job job = this.zzg;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzg = FlowKt.launchIn(FlowKt.onEach(this.zza.zza(), new zzhaf(this, null)), this.zzd);
    }

    public final String toString() {
        zzbpg zzbpgVar = this.zze;
        boolean zIsAvailable = isAvailable();
        Object objZza = zzbpgVar.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 51 + String.valueOf(objZza).length() + 1);
        sb.append("FactoryResetProtectionSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection.FactoryResetProtectionSetupStep
    public final void transferGoogleAccount() {
        zze(false);
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection.FactoryResetProtectionSetupStep
    public final void transferSupervisedGoogleAccount() {
        zze(true);
    }
}
