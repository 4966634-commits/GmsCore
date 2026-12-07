package com.google.android.gms.internal.wear_companion;

import androidx.activity.ComponentActivity;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.NotificationAccessSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhdk extends NotificationAccessSetupStep {
    private final zzfkk zza;
    private boolean zzb;
    private boolean zzc;
    private StepCompletionProvider zzd;
    private StreamDisposable zze;
    private final zzbpg zzf;
    private final ValueStream zzg;

    public zzhdk(zzfkk notificationAccessManager) {
        Intrinsics.checkNotNullParameter(notificationAccessManager, "notificationAccessManager");
        this.zza = notificationAccessManager;
        zzbpg zzbpgVar = new zzbpg(NotificationAccessSetupStep.Status.NotStarted.INSTANCE);
        this.zzf = zzbpgVar;
        this.zzg = zzbpgVar.zzc();
    }

    public static /* synthetic */ Unit zza(zzhdk zzhdkVar, final boolean z) {
        Object failed = z ? NotificationAccessSetupStep.Status.Success.INSTANCE : new NotificationAccessSetupStep.Status.Failed(NotificationAccessSetupStep.Error.DENIED);
        zzhdl.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhdh
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z2 = z;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 28);
                sb.append("notification access result: ");
                sb.append(z2);
                return sb.toString();
            }
        });
        zzhdkVar.zzf.zzb(failed);
        StreamDisposable streamDisposable = null;
        if (z) {
            zzhdkVar.zzb = true;
            if (zzhdkVar.zzc) {
                zzhdl.zza.zzi(zzhdi.zza);
                StepCompletionProvider stepCompletionProvider = zzhdkVar.zzd;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                stepCompletionProvider.finish();
            }
        }
        StreamDisposable streamDisposable2 = zzhdkVar.zze;
        if (streamDisposable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessGrantedStreamDisposal");
        } else {
            streamDisposable = streamDisposable2;
        }
        streamDisposable.dispose();
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.setup.NotificationAccessSetupStep
    public final void finish() {
        this.zzc = true;
        if (this.zzb) {
            zzhdl.zza.zzi(zzhdf.zza);
            StepCompletionProvider stepCompletionProvider = this.zzd;
            if (stepCompletionProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                stepCompletionProvider = null;
            }
            stepCompletionProvider.finish();
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.NotificationAccessSetupStep
    public final ValueStream<NotificationAccessSetupStep.Status> getStatus() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return !this.zza.zza();
    }

    @Override // com.google.android.libraries.wear.companion.setup.NotificationAccessSetupStep
    public final boolean navigateBack() {
        if (this.zzf.zza() instanceof NotificationAccessSetupStep.Status.InProgress) {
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

    @Override // com.google.android.libraries.wear.companion.setup.NotificationAccessSetupStep
    public final void requestNotificationAccess() {
        this.zzf.zzb(NotificationAccessSetupStep.Status.InProgress.INSTANCE);
        zzhdl.zza.zzi(zzhdj.zza);
        this.zze = this.zza.zzb().subscribe(new zzhde(this));
    }

    @Override // com.google.android.libraries.wear.companion.setup.NotificationAccessSetupStep
    public final void skip() {
        zzhdl.zza.zzi(zzhdg.zza);
        StepCompletionProvider stepCompletionProvider = this.zzd;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    public final String toString() {
        zzbpg zzbpgVar = this.zzf;
        boolean zIsAvailable = isAvailable();
        Object objZza = zzbpgVar.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 47 + String.valueOf(objZza).length() + 1);
        sb.append("NotificationAccessSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.libraries.wear.companion.setup.NotificationAccessSetupStep
    public final void requestNotificationAccess(ComponentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.zzf.zzb(NotificationAccessSetupStep.Status.InProgress.INSTANCE);
        zzhdl.zza.zzi(zzhdj.zza);
        this.zze = this.zza.zzb().subscribe(new zzhde(this));
    }
}
