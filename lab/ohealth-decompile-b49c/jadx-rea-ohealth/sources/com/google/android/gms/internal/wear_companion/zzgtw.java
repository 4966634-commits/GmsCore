package com.google.android.gms.internal.wear_companion;

import androidx.annotation.GuardedBy;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.china.ChinaPersistentServiceStep;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzgtw extends ChinaPersistentServiceStep {
    private final zzcgs zza;
    private final zzgzz zzb;
    private final Object zzc;
    private final CoroutineScope zzd;

    @GuardedBy("stepStateChangeLock")
    private final zzbpg zze;
    private final ValueStream zzf;

    @GuardedBy("stepStateChangeLock")
    private StepCompletionProvider zzg;

    public zzgtw(zzcgs chinaPersistentServiceStarter, CoroutineDispatcher mainDispatcher, zzgzz setupStateInternal) {
        Intrinsics.checkNotNullParameter(chinaPersistentServiceStarter, "chinaPersistentServiceStarter");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        this.zza = chinaPersistentServiceStarter;
        this.zzb = setupStateInternal;
        this.zzc = new Object();
        this.zzd = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        zzbpg zzbpgVar = new zzbpg(ChinaPersistentServiceStep.Status.NotStarted.INSTANCE);
        this.zze = zzbpgVar;
        this.zzf = zzbpgVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.china.ChinaPersistentServiceStep
    public final void finish() {
        zzgtx.zza.zzg(zzgtq.zza);
        synchronized (this.zzc) {
            try {
                if (!(this.zze.zza() instanceof ChinaPersistentServiceStep.Status.Success)) {
                    throw new IllegalStateException("Step not in success state yet, cannot be finished");
                }
                StepCompletionProvider stepCompletionProvider = this.zzg;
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

    @Override // com.google.android.libraries.wear.companion.setup.steps.china.ChinaPersistentServiceStep
    public final ValueStream<ChinaPersistentServiceStep.Status> getStatus() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        boolean z;
        synchronized (this.zzc) {
            z = this.zze.zza() instanceof ChinaPersistentServiceStep.Status.Success;
        }
        return !z && this.zza.zza();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.china.ChinaPersistentServiceStep
    public final boolean navigateBack() {
        boolean z;
        synchronized (this.zzc) {
            try {
                z = false;
                if (!(this.zze.zza() instanceof ChinaPersistentServiceStep.Status.InProgress)) {
                    StepCompletionProvider stepCompletionProvider = this.zzg;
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
        synchronized (this.zzc) {
            this.zzg = stepCompletionProvider;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.china.ChinaPersistentServiceStep
    public final void skip() {
        zzgtx.zza.zzg(zzgtr.zza);
        synchronized (this.zzc) {
            try {
                zzbpg zzbpgVar = this.zze;
                if (zzbpgVar.zza() instanceof ChinaPersistentServiceStep.Status.InProgress) {
                    throw new IllegalStateException("Step already in progress");
                }
                zzbpgVar.zzb(ChinaPersistentServiceStep.Status.NotStarted.INSTANCE);
                StepCompletionProvider stepCompletionProvider = this.zzg;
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

    @Override // com.google.android.libraries.wear.companion.setup.steps.china.ChinaPersistentServiceStep
    public final void start() {
        zzgtx.zza.zzg(zzgts.zza);
        synchronized (this.zzc) {
            zzbpg zzbpgVar = this.zze;
            if (zzbpgVar.zza() instanceof ChinaPersistentServiceStep.Status.InProgress) {
                throw new IllegalStateException("Step already in progress");
            }
            if (zzbpgVar.zza() instanceof ChinaPersistentServiceStep.Status.Success) {
                throw new IllegalStateException("Step already succeeded");
            }
            zzbpgVar.zzb(ChinaPersistentServiceStep.Status.InProgress.INSTANCE);
            Unit unit = Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzd, null, null, new zzgtv(this, null), 3, null);
    }

    public final String toString() {
        ChinaPersistentServiceStep.Status status;
        Object obj = this.zzc;
        boolean zIsAvailable = isAvailable();
        synchronized (obj) {
            status = (ChinaPersistentServiceStep.Status) this.zze.zza();
        }
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 46 + String.valueOf(status).length() + 1);
        sb.append("ChinaPersistentServiceStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(status);
        sb.append(")");
        return sb.toString();
    }
}
