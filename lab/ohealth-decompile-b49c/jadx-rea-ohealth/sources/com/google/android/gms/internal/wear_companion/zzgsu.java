package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.DisableBatteryOptimizationSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgsu extends DisableBatteryOptimizationSetupStep {
    private final zzfkk zza;
    private boolean zzb;
    private boolean zzc;
    private StepCompletionProvider zzd;
    private StreamDisposable zze;
    private final zzbpg zzf;
    private final ValueStream zzg;

    public zzgsu(zzfkk disableBatteryOptimizationManager) {
        Intrinsics.checkNotNullParameter(disableBatteryOptimizationManager, "disableBatteryOptimizationManager");
        this.zza = disableBatteryOptimizationManager;
        zzbpg zzbpgVar = new zzbpg(DisableBatteryOptimizationSetupStep.Status.NotStarted.INSTANCE);
        this.zzf = zzbpgVar;
        this.zzg = zzbpgVar.zzc();
    }

    public static /* synthetic */ Unit zza(zzgsu zzgsuVar, final boolean z) {
        Object failed = z ? DisableBatteryOptimizationSetupStep.Status.Success.INSTANCE : new DisableBatteryOptimizationSetupStep.Status.Failed(DisableBatteryOptimizationSetupStep.Error.DENIED);
        zzgsv.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgsr
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z2 = z;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 31);
                sb.append("battery optimization disabled: ");
                sb.append(z2);
                return sb.toString();
            }
        });
        zzgsuVar.zzf.zzb(failed);
        StreamDisposable streamDisposable = null;
        if (z) {
            zzgsuVar.zzb = true;
            if (zzgsuVar.zzc) {
                zzgsv.zza.zzi(zzgss.zza);
                StepCompletionProvider stepCompletionProvider = zzgsuVar.zzd;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                stepCompletionProvider.finish();
            }
        }
        StreamDisposable streamDisposable2 = zzgsuVar.zze;
        if (streamDisposable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessGrantedStreamDisposable");
        } else {
            streamDisposable = streamDisposable2;
        }
        streamDisposable.dispose();
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.setup.DisableBatteryOptimizationSetupStep
    public final void finish() {
        this.zzc = true;
        if (this.zzb) {
            zzgsv.zza.zzi(zzgsp.zza);
            StepCompletionProvider stepCompletionProvider = this.zzd;
            if (stepCompletionProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                stepCompletionProvider = null;
            }
            stepCompletionProvider.finish();
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.DisableBatteryOptimizationSetupStep
    public final ValueStream<DisableBatteryOptimizationSetupStep.Status> getStatus() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.setup.DisableBatteryOptimizationSetupStep
    public final boolean navigateBack() {
        if (this.zzf.zza() instanceof DisableBatteryOptimizationSetupStep.Status.InProgress) {
            return false;
        }
        StepCompletionProvider stepCompletionProvider = this.zzd;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        return stepCompletionProvider.navigateBack();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzd = stepCompletionProvider;
    }

    @Override // com.google.android.libraries.wear.companion.setup.DisableBatteryOptimizationSetupStep
    public final void requestDisableBatteryOptimization() {
        zzgsv.zza.zze(zzgst.zza);
        this.zzf.zzb(DisableBatteryOptimizationSetupStep.Status.InProgress.INSTANCE);
        zzgsv.zza.zzi(zzgsn.zza);
        this.zze = this.zza.zzb().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzgso
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzgsu.zza(this.zza, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.setup.DisableBatteryOptimizationSetupStep
    public final void skip() {
        zzgsv.zza.zzi(zzgsq.zza);
        StepCompletionProvider stepCompletionProvider = this.zzd;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    public final String toString() {
        Object objZza = this.zzf.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(objZza).length() + 61);
        sb.append("DisableBatteryOptimizationSetupStep(available=false, status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
