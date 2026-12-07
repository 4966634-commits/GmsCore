package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.CalendarPermissionSetupStep;
import com.google.android.libraries.wear.companion.setup.PermissionSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhhh extends CalendarPermissionSetupStep {
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zza;
    private final zzgnx zzb;
    private StepCompletionProvider zzc;
    private final zzbpg zzd;
    private StreamDisposable zze;
    private final ValueStream zzf;

    public zzhhh(com.google.android.libraries.wear.companion.optin.permissions.zza permissionManager, zzgnx setupLogger) {
        Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        this.zza = permissionManager;
        this.zzb = setupLogger;
        zzbpg zzbpgVar = new zzbpg(PermissionSetupStep.Status.NotStarted.INSTANCE);
        this.zzd = zzbpgVar;
        this.zzf = zzbpgVar.zzc();
    }

    public static /* synthetic */ Unit zza(zzhhh zzhhhVar, final boolean z) {
        zzhhh zzhhhVar2;
        Object failed;
        zzhhi.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhhf
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z2 = z;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 28);
                sb.append("Calendar permission result: ");
                sb.append(z2);
                return sb.toString();
            }
        });
        if (z) {
            failed = PermissionSetupStep.Status.Success.INSTANCE;
            zzhhhVar2 = zzhhhVar;
        } else {
            zzhhhVar2 = zzhhhVar;
            zzhhhVar.zzb.zze(zzhhhVar2, zzbpm.zzH, false);
            failed = new PermissionSetupStep.Status.Failed(PermissionSetupStep.Error.DENIED);
        }
        zzhhhVar2.zzd.zzb(failed);
        return Unit.INSTANCE;
    }

    private final void zzb(zzbpn zzbpnVar, Exception exc) throws Exception {
        this.zzb.zze(this, zzbpnVar, true);
        throw exc;
    }

    private final void zzc() {
        StreamDisposable streamDisposable = this.zze;
        if (streamDisposable == null || streamDisposable.isDisposed()) {
            return;
        }
        StreamDisposable streamDisposable2 = this.zze;
        if (streamDisposable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessGrantedStreamDisposable");
            streamDisposable2 = null;
        }
        streamDisposable2.dispose();
    }

    @Override // com.google.android.libraries.wear.companion.setup.PermissionSetupStep
    public final void finish() throws Exception {
        try {
            zzc();
            StepCompletionProvider stepCompletionProvider = this.zzc;
            if (stepCompletionProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                stepCompletionProvider = null;
            }
            stepCompletionProvider.finish();
        } catch (RuntimeException e) {
            zzb(zzbpm.zzF, e);
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.PermissionSetupStep
    public final ValueStream<PermissionSetupStep.Status> getStatus() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return !this.zza.zza();
    }

    @Override // com.google.android.libraries.wear.companion.setup.PermissionSetupStep
    public final boolean navigateBack() {
        if (this.zzd.zza() instanceof PermissionSetupStep.Status.InProgress) {
            return false;
        }
        StepCompletionProvider stepCompletionProvider = this.zzc;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        if (!stepCompletionProvider.navigateBack()) {
            return false;
        }
        zzc();
        return true;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzc = stepCompletionProvider;
    }

    @Override // com.google.android.libraries.wear.companion.setup.PermissionSetupStep
    public final void requestPermission() {
        zzbpg zzbpgVar = this.zzd;
        Object objZza = zzbpgVar.zza();
        PermissionSetupStep.Status.InProgress inProgress = PermissionSetupStep.Status.InProgress.INSTANCE;
        if (Intrinsics.areEqual(objZza, inProgress)) {
            this.zzb.zze(this, zzbpm.zzx, true);
            throw new IllegalStateException("Attempting to request permission while request is in progress.");
        }
        zzbpgVar.zzb(inProgress);
        this.zze = this.zza.zzb().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhhg
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzhhh.zza(this.zza, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.setup.PermissionSetupStep
    public final void skip() throws Exception {
        try {
            zzc();
            this.zzb.zzc(this, zzbpo.zzb, zzbpp.zzc);
            StepCompletionProvider stepCompletionProvider = this.zzc;
            if (stepCompletionProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                stepCompletionProvider = null;
            }
            stepCompletionProvider.finish();
        } catch (RuntimeException e) {
            zzb(zzbpm.zzF, e);
        }
    }

    public final String toString() {
        boolean zIsAvailable = isAvailable();
        Object objZza = this.zzd.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 47 + String.valueOf(objZza).length() + 1);
        sb.append("CalendarPermissionSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
