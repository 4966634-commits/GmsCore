package com.google.android.gms.internal.wear_companion;

import androidx.annotation.GuardedBy;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenType;
import com.google.android.libraries.wear.companion.setup.LockScreenSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzhdc extends LockScreenSetupStep {
    private final zzdts zza;
    private final CoroutineDispatcher zzb;
    private final zzgzz zzc;
    private final zzgnx zzd;
    private final Object zze;

    @GuardedBy("stepStateChangeLock")
    private StepCompletionProvider zzf;
    private final zzbpg zzg;

    @GuardedBy("stepStateChangeLock")
    private final AtomicBoolean zzh;
    private Job zzi;
    private final ValueStream zzj;

    public zzhdc(zzdts lockScreenManager, CoroutineDispatcher mainDispatcher, zzgzz setupState, zzgnx setupLogger) {
        Intrinsics.checkNotNullParameter(lockScreenManager, "lockScreenManager");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        this.zza = lockScreenManager;
        this.zzb = mainDispatcher;
        this.zzc = setupState;
        this.zzd = setupLogger;
        this.zze = new Object();
        zzbpg zzbpgVar = new zzbpg(LockScreenSetupStep.Status.NotStarted.INSTANCE);
        this.zzg = zzbpgVar;
        this.zzh = new AtomicBoolean(false);
        this.zzj = zzbpgVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void cleanup() {
        Job job = this.zzi;
        if (job != null) {
            JobKt__JobKt.cancel$default(job, "cleanup", null, 2, null);
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.LockScreenSetupStep
    public final void finish() {
        if (!Intrinsics.areEqual(this.zzj.getCurrentValue(), LockScreenSetupStep.Status.Success.INSTANCE)) {
            this.zzd.zze(this, zzbpm.zzE, true);
            throw new IllegalStateException("Lock screen step did not finish yet.");
        }
        synchronized (this.zze) {
            try {
                StepCompletionProvider stepCompletionProvider = this.zzf;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                stepCompletionProvider.finish();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.LockScreenSetupStep
    public final ValueStream<LockScreenSetupStep.Status> getStatus() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        boolean z;
        synchronized (this.zze) {
            zzgzz zzgzzVar = this.zzc;
            z = false;
            if (!zzgzzVar.zzP()) {
                if (!zzgzzVar.isPhoneSwitching()) {
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // com.google.android.libraries.wear.companion.setup.LockScreenSetupStep
    public final boolean navigateBack() {
        boolean z;
        synchronized (this.zze) {
            try {
                z = false;
                if (this.zzh.get()) {
                    StepCompletionProvider stepCompletionProvider = this.zzf;
                    if (stepCompletionProvider == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                        stepCompletionProvider = null;
                    }
                    if (stepCompletionProvider.navigateBack()) {
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        synchronized (this.zze) {
            this.zzf = stepCompletionProvider;
            this.zzh.set(true);
            this.zzg.zzb(LockScreenSetupStep.Status.NotStarted.INSTANCE);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.LockScreenSetupStep
    public final void setUpLockScreen(LockScreenType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        synchronized (this.zze) {
            try {
                StepCompletionProvider stepCompletionProvider = this.zzf;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                if (!stepCompletionProvider.isValid()) {
                    this.zzd.zze(this, zzbpm.zzF, true);
                    throw new IllegalStateException("Attempted to set up the lock screen after the step has finished or skipped.");
                }
                if (!this.zzh.getAndSet(false)) {
                    this.zzd.zze(this, zzbpm.zzC, true);
                    throw new IllegalStateException("Attempted to set up the lock screen while already in progress.");
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        String peerId = this.zzc.zzaq().getPeerId();
        this.zzg.zzb(LockScreenSetupStep.Status.Started.INSTANCE);
        Job job = this.zzi;
        if (job != null) {
            JobKt__JobKt.cancel$default(job, "Cancelling old job before starting new job", null, 2, null);
        }
        this.zzi = FlowKt.launchIn(FlowKt.onEach(this.zza.zza(peerId, type), new zzhdb(this, null)), CoroutineScopeKt.CoroutineScope(this.zzb));
    }

    @Override // com.google.android.libraries.wear.companion.setup.LockScreenSetupStep
    public final void skip() {
        synchronized (this.zze) {
            try {
                if (!this.zzh.getAndSet(false)) {
                    this.zzd.zze(this, zzbpm.zzC, true);
                    throw new IllegalStateException("Lock screen configuration already in progress or step already skipped");
                }
                this.zzd.zzc(this, zzbpo.zzb, zzbpp.zzc);
                StepCompletionProvider stepCompletionProvider = this.zzf;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                stepCompletionProvider.finish();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        zzbpg zzbpgVar = this.zzg;
        boolean zIsAvailable = isAvailable();
        Object objZza = zzbpgVar.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 39 + String.valueOf(objZza).length() + 1);
        sb.append("LockScreenSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
