package com.google.android.gms.internal.wear_companion;

import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.IntentSender;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.GuardedBy;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.pay.GooglePayApi;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.pay.GooglePaySetupStep;
import com.oplus.aiunit.vision.nkm;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhgv extends GooglePaySetupStep {
    private final zzgzz zza;
    private final zzfop zzb;
    private final zzdsw zzc;
    private final zzgnx zzd;
    private StepCompletionProvider zze;
    private boolean zzf;
    private PendingIntent zzg;
    private final Object zzh;

    @GuardedBy("statusLock")
    private final zzbpg zzi;
    private final ValueStream zzj;
    private ComponentActivity zzk;

    public zzhgv(zzgzz setupState, zzfop payController, zzdsw invisibleActivityProvider, zzgnx setupLogger) {
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(payController, "payController");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        this.zza = setupState;
        this.zzb = payController;
        this.zzc = invisibleActivityProvider;
        this.zzd = setupLogger;
        this.zzh = new Object();
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzi = zzbpgVar;
        this.zzj = zzbpgVar.zzc();
    }

    public static /* synthetic */ String zza(zzhgv zzhgvVar) {
        zzgzz zzgzzVar = zzhgvVar.zza;
        boolean zIsPhoneSwitching = zzgzzVar.isPhoneSwitching();
        boolean zZzL = zzgzzVar.zzL();
        boolean zZzN = zzgzzVar.zzN();
        boolean zZzq = zzgzzVar.zzq();
        boolean zZzA = zzgzzVar.zzA();
        boolean zZzT = zzgzzVar.zzT();
        PendingIntent pendingIntent = zzhgvVar.zzg;
        int length = String.valueOf(zIsPhoneSwitching).length();
        int length2 = String.valueOf(zZzL).length();
        int length3 = String.valueOf(zZzN).length();
        int length4 = length + 69 + length2 + 23 + length3 + 29 + String.valueOf(zZzq).length() + 17 + String.valueOf(zZzA).length() + 23 + String.valueOf(zZzT).length();
        String str = pendingIntent == null ? "Null" : "Non-null";
        StringBuilder sb = new StringBuilder(length4 + 16 + str.length() + 1);
        sb.append("Pay Step is not available, isPhoneSwitching: ");
        sb.append(zIsPhoneSwitching);
        sb.append(", isAccountTransferred: ");
        sb.append(zZzL);
        sb.append(", isSupervisedAccount: ");
        sb.append(zZzN);
        sb.append(",isAndroidIdAvailableForPay: ");
        sb.append(zZzq);
        sb.append(",isResumedSetup: ");
        sb.append(zZzA);
        sb.append(".hasPaySetupSucceeded: ");
        sb.append(zZzT);
        sb.append(".pendingIntent: ");
        sb.append(str);
        sb.append(".");
        return sb.toString();
    }

    public static /* synthetic */ String zzb(zzhgv zzhgvVar) {
        boolean zZzP = zzhgvVar.zza.zzP();
        StringBuilder sb = new StringBuilder(String.valueOf(zZzP).length() + 53);
        sb.append("setupPay() called, setupState.isLockScreenConfigured:");
        sb.append(zZzP);
        return sb.toString();
    }

    public static /* synthetic */ void zzc(zzhgv zzhgvVar, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        zzhgvVar.zzf();
        final int resultCode = result.getResultCode();
        final Intent data = result.getData();
        final Integer numValueOf = data != null ? Integer.valueOf(data.getIntExtra("tokenization_result_code", 0)) : null;
        if (resultCode == -1) {
            zzhgw.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhgf
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    Integer num = numValueOf;
                    new StringBuilder(String.valueOf(num).length() + 32);
                    return "finish with tokenizationResult: ".concat(String.valueOf(num));
                }
            });
            zzhgvVar.zze((numValueOf != null && numValueOf.intValue() == 17) ? GooglePaySetupStep.Status.UserSkipped.INSTANCE : GooglePaySetupStep.Status.Success.INSTANCE);
        } else {
            zzhgw.zza.zzc(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhge
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i = resultCode;
                    int length = String.valueOf(i).length();
                    Intent intent = data;
                    int length2 = String.valueOf(intent).length();
                    Integer num = numValueOf;
                    StringBuilder sb = new StringBuilder(length + 58 + length2 + 22 + String.valueOf(num).length());
                    sb.append("handlePayActivityResult() failed with resultCode: ");
                    sb.append(i);
                    sb.append(", data: ");
                    sb.append(intent);
                    sb.append(", tokenizationResult: ");
                    sb.append(num);
                    return sb.toString();
                }
            });
            zzhgvVar.zze(new GooglePaySetupStep.Status.Failed(GooglePayApi.ErrorCode.zze));
        }
    }

    private final void zze(final GooglePaySetupStep.Status status) {
        synchronized (this.zzh) {
            try {
                zzhgw.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhgt
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        GooglePaySetupStep.Status status2 = status;
                        new StringBuilder(String.valueOf(status2).length() + 11);
                        Objects.toString(status2);
                        return "setStatus: ".concat(String.valueOf(status2));
                    }
                });
                this.zzi.zzb(status);
                if (status instanceof GooglePaySetupStep.Status.Failed) {
                    int i = zzhgu.zza[((GooglePaySetupStep.Status.Failed) status).getError().ordinal()];
                    if (i == 1) {
                        this.zzd.zze(this, zzbpm.zzM, false);
                    } else if (i == 2) {
                        this.zzd.zze(this, zzbpm.zzN, false);
                    } else if (i == 3) {
                        this.zzd.zzd(zzgvh.zzn);
                    } else if (i == 4) {
                        this.zzd.zzd(zzgvh.zzm);
                    } else {
                        if (i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.zzd.zze(this, zzbpm.zzK, false);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzf() {
        zzhgw.zza.zzi(zzhgh.zza);
        ComponentActivity componentActivity = this.zzk;
        if (componentActivity != null) {
            componentActivity.finish();
        }
        this.zzk = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzg(final zzhgv zzhgvVar, ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        zzhgvVar.zzk = activity;
        ActivityResultLauncher activityResultLauncherZza = registry.zza("GooglePaySetupStep", activity, new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzhgj
            @Override // androidx.activity.result.ActivityResultCallback
            public final /* synthetic */ void onActivityResult(Object obj) {
                zzhgv.zzc(this.zza, (ActivityResult) obj);
            }
        });
        try {
            PendingIntent pendingIntent = zzhgvVar.zzg;
            Intrinsics.checkNotNull(pendingIntent);
            IntentSender intentSender = pendingIntent.getIntentSender();
            Intrinsics.checkNotNullExpressionValue(intentSender, "getIntentSender(...)");
            activityResultLauncherZza.launch(new IntentSenderRequest.Builder(intentSender).build());
        } catch (ActivityNotFoundException unused) {
            zzhgw.zza.zzc(zzhgk.zza);
            zzhgvVar.zze(new GooglePaySetupStep.Status.Failed(GooglePayApi.ErrorCode.zzb));
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void cleanup() {
        zzhgw.zza.zzi(zzhgg.zza);
        this.zzf = false;
        zzf();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.pay.GooglePaySetupStep
    public final void finish() {
        zzhgw.zza.zzi(zzhfy.zza);
        StepCompletionProvider stepCompletionProvider = this.zze;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.pay.GooglePaySetupStep
    public final ValueStream<GooglePaySetupStep.Status> getStatus() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        final zzgzz zzgzzVar = this.zza;
        zzhxk zzhxkVarZzd = zzgzzVar.zzd();
        if (zzhxkVarZzd == null) {
            return false;
        }
        nkm nkmVarZzb = this.zzb.zzb(zzhxkVarZzd.getPeerId(), zzhaa.zza(zzgzzVar));
        this.zzg = nkmVarZzb.p() ? (PendingIntent) nkmVarZzb.l() : null;
        final boolean z = (zzgzzVar.isPhoneSwitching() || !zzgzzVar.zzL() || zzgzzVar.zzN() || (!zzgzzVar.zzq() && !zzgzzVar.zzA()) || zzgzzVar.zzT() || this.zzg == null) ? false : true;
        if (!z) {
            zzgzzVar.zzt(true);
            zzhgw.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhfx
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzhgv.zza(this.zza);
                }
            });
        }
        final boolean z2 = this.zzg != null;
        if (this.zzf) {
            zzhgw.zza.zzi(zzhgl.zza);
            return z;
        }
        this.zzf = true;
        zzhgw.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhgi
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean zIsPhoneSwitching = zzgzzVar.isPhoneSwitching();
                StringBuilder sb = new StringBuilder(String.valueOf(zIsPhoneSwitching).length() + 25);
                sb.append("logging phone switching: ");
                sb.append(zIsPhoneSwitching);
                return sb.toString();
            }
        });
        zzgnx zzgnxVar = this.zzd;
        zzgnxVar.zzd(zzgzzVar.isPhoneSwitching() ? zzcok.zze : zzcok.zzf);
        zzhgw.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhgm
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean zZzL = zzgzzVar.zzL();
                StringBuilder sb = new StringBuilder(String.valueOf(zZzL).length() + 30);
                sb.append("logging account availability: ");
                sb.append(zZzL);
                return sb.toString();
            }
        });
        zzgnxVar.zzd(zzgzzVar.zzL() ? zzcok.zzg : zzcok.zzh);
        zzhgw.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhgn
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean zZzN = zzgzzVar.zzN();
                StringBuilder sb = new StringBuilder(String.valueOf(zZzN).length() + 28);
                sb.append("logging account supervised: ");
                sb.append(zZzN);
                return sb.toString();
            }
        });
        zzgnxVar.zzd(zzgzzVar.zzN() ? zzcok.zzi : zzcok.zzj);
        zzhgw.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhgo
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean zZzq = zzgzzVar.zzq();
                StringBuilder sb = new StringBuilder(String.valueOf(zZzq).length() + 33);
                sb.append("logging android id availability: ");
                sb.append(zZzq);
                return sb.toString();
            }
        });
        zzgnxVar.zzd(zzgzzVar.zzq() ? zzcok.zza : zzcok.zzb);
        zzhgw.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhgp
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z3 = z2;
                StringBuilder sb = new StringBuilder(String.valueOf(z3).length() + 34);
                sb.append("logging pending intent available: ");
                sb.append(z3);
                return sb.toString();
            }
        });
        zzgnxVar.zzd(z2 ? zzcok.zzc : zzcok.zzd);
        zzhgw.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhgq
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean zZzA = zzgzzVar.zzA();
                StringBuilder sb = new StringBuilder(String.valueOf(zZzA).length() + 30);
                sb.append("logging whether resumed OOBE: ");
                sb.append(zZzA);
                return sb.toString();
            }
        });
        zzgnxVar.zzd(zzgzzVar.zzA() ? zzcok.zzl : zzcok.zzk);
        zzhgw.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhgr
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean zZzT = zzgzzVar.zzT();
                StringBuilder sb = new StringBuilder(String.valueOf(zZzT).length() + 55);
                sb.append("logging whether gPay skipped due to already succeeded: ");
                sb.append(zZzT);
                return sb.toString();
            }
        });
        zzgnxVar.zzd(zzgzzVar.zzT() ? zzcok.zzm : zzcok.zzn);
        zzhgw.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhgs
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z3 = z;
                StringBuilder sb = new StringBuilder(String.valueOf(z3).length() + 27);
                sb.append("logging if gPay displayed: ");
                sb.append(z3);
                return sb.toString();
            }
        });
        zzgnxVar.zzd(z ? zzcok.zzp : zzcok.zzo);
        return z;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.pay.GooglePaySetupStep
    public final boolean navigateBack() {
        zzhgw.zza.zzi(zzhga.zza);
        StepCompletionProvider stepCompletionProvider = this.zze;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        return stepCompletionProvider.navigateBack();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zze = stepCompletionProvider;
        zze(GooglePaySetupStep.Status.NotStarted.INSTANCE);
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.pay.GooglePaySetupStep
    public final void setupPay() {
        zzhgw.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhgb
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzhgv.zzb(this.zza);
            }
        });
        if (this.zza.zzP()) {
            zze(GooglePaySetupStep.Status.InProgress.INSTANCE);
            this.zzc.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzhgd
                @Override // com.google.android.gms.internal.wear_companion.zzdsv
                public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                    zzhgv.zzg(this.zza, componentActivity, zzeVar);
                }
            });
        } else {
            zzhgw.zza.zze(zzhgc.zza);
            zze(new GooglePaySetupStep.Status.Failed(GooglePayApi.ErrorCode.zzd));
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.pay.GooglePaySetupStep
    public final void skip() {
        zzhgw.zza.zzi(zzhfz.zza);
        this.zzd.zzc(this, zzbpo.zzb, zzbpp.zzc);
        StepCompletionProvider stepCompletionProvider = this.zze;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    public final String toString() {
        Object obj;
        Object obj2 = this.zzh;
        boolean zIsAvailable = isAvailable();
        synchronized (obj2) {
            obj = (GooglePaySetupStep.Status) this.zzi.zza();
            if (obj == null) {
                obj = GooglePaySetupStep.Status.NotStarted.INSTANCE;
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 38 + String.valueOf(obj).length() + 1);
        sb.append("GooglePaySetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
