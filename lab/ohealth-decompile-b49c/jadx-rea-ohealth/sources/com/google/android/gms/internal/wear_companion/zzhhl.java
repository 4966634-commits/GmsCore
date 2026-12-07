package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.ContactsPermissionSetupStep;
import com.google.android.libraries.wear.companion.setup.PermissionSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhhl extends ContactsPermissionSetupStep {
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zza;
    private final zzbpg zzb;
    private StepCompletionProvider zzc;
    private StreamDisposable zzd;
    private final ValueStream zze;

    public zzhhl(com.google.android.libraries.wear.companion.optin.permissions.zza permissionManager) {
        Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
        this.zza = permissionManager;
        zzbpg zzbpgVar = new zzbpg(PermissionSetupStep.Status.NotStarted.INSTANCE);
        this.zzb = zzbpgVar;
        this.zze = zzbpgVar.zzc();
    }

    public static /* synthetic */ Unit zza(zzhhl zzhhlVar, final boolean z) {
        zzhhm.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhhj
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z2 = z;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 28);
                sb.append("Contacts permission result: ");
                sb.append(z2);
                return sb.toString();
            }
        });
        zzhhlVar.zzb.zzb(z ? PermissionSetupStep.Status.Success.INSTANCE : new PermissionSetupStep.Status.Failed(PermissionSetupStep.Error.DENIED));
        return Unit.INSTANCE;
    }

    private final void zzb() {
        StreamDisposable streamDisposable = this.zzd;
        if (streamDisposable == null || streamDisposable.isDisposed()) {
            return;
        }
        StreamDisposable streamDisposable2 = this.zzd;
        if (streamDisposable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessGrantedStreamDisposable");
            streamDisposable2 = null;
        }
        streamDisposable2.dispose();
    }

    @Override // com.google.android.libraries.wear.companion.setup.PermissionSetupStep
    public final void finish() {
        zzb();
        StepCompletionProvider stepCompletionProvider = this.zzc;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.PermissionSetupStep
    public final ValueStream<PermissionSetupStep.Status> getStatus() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return !this.zza.zza();
    }

    @Override // com.google.android.libraries.wear.companion.setup.PermissionSetupStep
    public final boolean navigateBack() {
        if (this.zzb.zza() instanceof PermissionSetupStep.Status.InProgress) {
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
        zzb();
        return true;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzc = stepCompletionProvider;
    }

    @Override // com.google.android.libraries.wear.companion.setup.PermissionSetupStep
    public final void requestPermission() {
        zzbpg zzbpgVar = this.zzb;
        Object objZza = zzbpgVar.zza();
        PermissionSetupStep.Status.InProgress inProgress = PermissionSetupStep.Status.InProgress.INSTANCE;
        if (Intrinsics.areEqual(objZza, inProgress)) {
            throw new IllegalStateException("Attempting to request permission while request is in progress.");
        }
        zzbpgVar.zzb(inProgress);
        this.zzd = this.zza.zzb().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhhk
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzhhl.zza(this.zza, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.setup.PermissionSetupStep
    public final void skip() {
        zzb();
        StepCompletionProvider stepCompletionProvider = this.zzc;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    public final String toString() {
        boolean zIsAvailable = isAvailable();
        Object objZza = this.zzb.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 47 + String.valueOf(objZza).length() + 1);
        sb.append("ContactsPermissionSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
