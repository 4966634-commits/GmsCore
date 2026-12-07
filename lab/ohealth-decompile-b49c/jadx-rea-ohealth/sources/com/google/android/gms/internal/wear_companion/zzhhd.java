package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Build;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.BluetoothPermissionSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class zzhhd implements BluetoothPermissionSetupStep {
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zza;
    private final Context zzb;
    private final zzgzz zzc;
    private final zzbpg zzd;
    private StepCompletionProvider zze;
    private StreamDisposable zzf;
    private StreamDisposable zzg;
    private boolean zzh;
    private final boolean zzi;
    private final ValueStream zzj;

    public zzhhd(com.google.android.libraries.wear.companion.optin.permissions.zza permissionManager, Context context, zzgzz setupStateInternal) {
        Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        this.zza = permissionManager;
        this.zzb = context;
        this.zzc = setupStateInternal;
        zzbpg zzbpgVar = new zzbpg(BluetoothPermissionSetupStep.Status.NotStarted.INSTANCE);
        this.zzd = zzbpgVar;
        this.zzh = isAvailable();
        boolean z = false;
        if (context.getApplicationInfo().targetSdkVersion >= 31 && Build.VERSION.SDK_INT >= 31) {
            z = true;
        }
        this.zzi = z;
        this.zzj = zzbpgVar.zzc();
    }

    public static /* synthetic */ Unit zza(zzhhd zzhhdVar, final boolean z) {
        zzhhe.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhha
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z2 = z;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 30);
                sb.append("Bluetooth permission granted: ");
                sb.append(z2);
                return sb.toString();
            }
        });
        zzhhdVar.zzd.zzb(z ? BluetoothPermissionSetupStep.Status.Success.INSTANCE : new BluetoothPermissionSetupStep.Status.Failed(BluetoothPermissionSetupStep.Error.DENIED));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzb(zzhhd zzhhdVar, boolean z) {
        if (z) {
            zzhhdVar.zzd.zzb(BluetoothPermissionSetupStep.Status.Success.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private final void zzc() {
        StreamDisposable streamDisposable = this.zzf;
        if (streamDisposable != null) {
            streamDisposable.dispose();
        }
        StreamDisposable streamDisposable2 = this.zzg;
        if (streamDisposable2 != null) {
            streamDisposable2.dispose();
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.BluetoothPermissionSetupStep
    public final void finish() {
        if (!this.zza.zza()) {
            throw new IllegalStateException("Permission not granted, cannot proceed");
        }
        zzc();
        StepCompletionProvider stepCompletionProvider = this.zze;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.BluetoothPermissionSetupStep
    public final ValueStream<BluetoothPermissionSetupStep.Status> getStatus() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.setup.BluetoothPermissionSetupStep, com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        final String strValueOf;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean z = this.zzi;
        booleanRef.element = z;
        final String strValueOf2 = String.valueOf(z);
        final String strValueOf3 = "irrelevant";
        if (booleanRef.element) {
            zzgzz zzgzzVar = this.zzc;
            boolean z2 = true;
            if (zzgzzVar.zzF()) {
                int i = zzhhc.zza[zzgzzVar.getConnectionUserType().getZzb().ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (Build.VERSION.SDK_INT >= 33 && zzgzzVar.zzn() && this.zza.zza()) {
                    z2 = false;
                }
            }
            booleanRef.element = z2;
            strValueOf = String.valueOf(z2);
        } else {
            strValueOf = "irrelevant";
        }
        if (booleanRef.element) {
            boolean zZza = this.zza.zza();
            booleanRef.element = !zZza;
            strValueOf3 = String.valueOf(zZza);
        }
        zzhhe.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhhb
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z3 = booleanRef.element;
                int length = String.valueOf(z3).length();
                String str = strValueOf2;
                int length2 = String.valueOf(str).length();
                String str2 = strValueOf;
                int length3 = String.valueOf(str2).length();
                String str3 = strValueOf3;
                StringBuilder sb = new StringBuilder(length + 25 + length2 + 9 + length3 + 10 + String.valueOf(str3).length() + 1);
                sb.append("isAvailable: ");
                sb.append(z3);
                sb.append(" (supported=");
                sb.append(str);
                sb.append(", needed=");
                sb.append(str2);
                sb.append(", granted=");
                sb.append(str3);
                sb.append(")");
                return sb.toString();
            }
        });
        boolean z3 = booleanRef.element;
        this.zzh = z3;
        return z3;
    }

    @Override // com.google.android.libraries.wear.companion.setup.BluetoothPermissionSetupStep
    public final boolean navigateBack() {
        if (this.zzd.zza() instanceof BluetoothPermissionSetupStep.Status.InProgress) {
            return false;
        }
        StepCompletionProvider stepCompletionProvider = this.zze;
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
        this.zze = stepCompletionProvider;
    }

    @Override // com.google.android.libraries.wear.companion.setup.BluetoothPermissionSetupStep
    public final void requestPermission() {
        zzbpg zzbpgVar = this.zzd;
        Object objZza = zzbpgVar.zza();
        BluetoothPermissionSetupStep.Status.InProgress inProgress = BluetoothPermissionSetupStep.Status.InProgress.INSTANCE;
        if (Intrinsics.areEqual(objZza, inProgress)) {
            throw new IllegalStateException("Attempting to request permission while request is in progress.");
        }
        zzbpgVar.zzb(inProgress);
        this.zzf = this.zza.zzb().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhgx
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzhhd.zza(this.zza, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.setup.BluetoothPermissionSetupStep
    public final SingleValueStream<SuccessOrFailure> requestPermissionBySystemSetting() {
        SingleValueStream singleValueStreamZzd = this.zza.zzd();
        this.zzg = singleValueStreamZzd.subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhgy
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzhhd.zzb(this.zza, ((Boolean) obj).booleanValue());
            }
        });
        return singleValueStreamZzd.map((Function1) zzhgz.zza);
    }

    public final String toString() {
        boolean z = this.zzh;
        Object objZza = this.zzd.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 58 + String.valueOf(objZza).length() + 1);
        sb.append("BluetoothPermissionSetupStep(cached availability=");
        sb.append(z);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
