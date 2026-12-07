package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.setup.SetupEngine;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.setup.StepType;
import com.oplus.aiunit.vision.nkm;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzfph implements zzgnw {
    private final zzgzz zza;
    private final zzfop zzb;
    private final CoroutineDispatcher zzc;
    private final zzdbp zzd;
    private boolean zze;
    private Job zzf;

    public zzfph(zzgzz setupStateInternal, zzfop payController, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(payController, "payController");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zza = setupStateInternal;
        this.zzb = payController;
        this.zzc = mainDispatcher;
        zzdbp zzdbpVarZza = com.google.android.libraries.wear.companion.setup.zza.zza();
        int iHashCode = hashCode();
        StringBuilder sb = new StringBuilder(String.valueOf(iHashCode).length() + 35);
        sb.append("[GPayPrefetchStepChangedListener](");
        sb.append(iHashCode);
        sb.append(")");
        this.zzd = zzdbpVarZza.zzb(sb.toString());
    }

    public static /* synthetic */ String zzg(SetupEngine.SetupStepChange setupStepChange, zzfph zzfphVar) {
        boolean z = zzfphVar.zze;
        StringBuilder sb = new StringBuilder(String.valueOf(setupStepChange).length() + 28 + String.valueOf(z).length() + 31);
        sb.append("OnStepChanged: ");
        sb.append(setupStepChange);
        sb.append(", isFetched: ");
        sb.append(z);
        sb.append("; reset because setup completed");
        return sb.toString();
    }

    public static /* synthetic */ String zzh(SetupEngine.SetupStepChange setupStepChange, zzfph zzfphVar) {
        zzgzz zzgzzVar = zzfphVar.zza;
        SetupStep currentStep = setupStepChange.getCurrentStep();
        boolean zZzL = zzgzzVar.zzL();
        StringBuilder sb = new StringBuilder(String.valueOf(currentStep).length() + 57 + String.valueOf(zZzL).length());
        sb.append("Checking condition, currentStep: ");
        sb.append(currentStep);
        sb.append(", isAccountTransferred: ");
        sb.append(zZzL);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x005c -> B:21:0x005f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(String str, Continuation continuation) {
        zzfpg zzfpgVar;
        String str2;
        final int i;
        if (continuation instanceof zzfpg) {
            zzfpgVar = (zzfpg) continuation;
            int i2 = zzfpgVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzfpgVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zzfpgVar = new zzfpg(this, continuation);
            }
        }
        Object obj = zzfpgVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzfpgVar.zzd;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            str2 = str;
            i = 1;
            if (i < 4) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = zzfpgVar.zza;
            String str3 = zzfpgVar.zze;
            ResultKt.throwOnFailure(obj);
            Object zza = ((Result) obj).getZza();
            if (Result.m4803isSuccessimpl(zza)) {
                Exception exc = (Exception) Result.m4798errorOrNullimpl(zza);
                if (exc != null) {
                    this.zzd.zzf(exc, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfpb
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            int i4 = i;
                            int length = String.valueOf(i4).length();
                            String str4 = i4 == 1 ? "time" : "times";
                            StringBuilder sb = new StringBuilder(length + 29 + str4.length());
                            sb.append("getOobePendingIntent failed ");
                            sb.append(i4);
                            sb.append(" ");
                            sb.append(str4);
                            return sb.toString();
                        }
                    });
                }
                i++;
                str2 = str3;
                if (i < 4) {
                    return Unit.INSTANCE;
                }
                nkm nkmVarZzb = this.zzb.zzb(str2, zzhaa.zza(this.zza));
                zzfpgVar.zze = str2;
                zzfpgVar.zza = i;
                zzfpgVar.zzd = 1;
                Object objZzc = zzbiy.zzc(nkmVarZzb, zzfpgVar);
                if (objZzc == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str2;
                zza = objZzc;
                if (Result.m4803isSuccessimpl(zza)) {
                    this.zzd.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfpa
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            int i4 = i;
                            int length = String.valueOf(i4).length();
                            String str4 = i4 == 1 ? "try" : "tries";
                            StringBuilder sb = new StringBuilder(length + 37 + str4.length());
                            sb.append("getOobePendingIntent succeeded with ");
                            sb.append(i4);
                            sb.append(" ");
                            sb.append(str4);
                            return sb.toString();
                        }
                    });
                    return Unit.INSTANCE;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final void zza(final SetupEngine.SetupStepChange change) {
        Intrinsics.checkNotNullParameter(change, "change");
        if (change.getCurrentStep() == null) {
            this.zzd.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfpd
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzfph.zzg(change, this);
                }
            });
            Job job = this.zzf;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.zze = false;
            return;
        }
        if (this.zze) {
            return;
        }
        zzdbp zzdbpVar = this.zzd;
        zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfot
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                SetupEngine.SetupStepChange setupStepChange = change;
                new StringBuilder(String.valueOf(setupStepChange).length() + 15);
                Objects.toString(setupStepChange);
                return "OnStepChanged: ".concat(String.valueOf(setupStepChange));
            }
        });
        zzgzz zzgzzVar = this.zza;
        if (zzgzzVar.zzs()) {
            zzdbpVar.zzg(zzfou.zza);
            this.zze = true;
            return;
        }
        if (zzgzzVar.isPhoneSwitching()) {
            zzdbpVar.zzg(zzfov.zza);
            this.zze = true;
            return;
        }
        if (zzgzzVar.zzN()) {
            zzdbpVar.zzg(zzfox.zza);
            this.zze = true;
            return;
        }
        zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfow
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzfph.zzh(change, this);
            }
        });
        Job job2 = this.zzf;
        if (job2 != null && !job2.isCompleted()) {
            zzdbpVar.zzg(zzfoy.zza);
            return;
        }
        if (zzgzzVar.zzL()) {
            zzdbpVar.zzg(zzfoz.zza);
            zzhxk zzhxkVarZzd = zzgzzVar.zzd();
            if (zzhxkVarZzd == null) {
                throw new IllegalStateException("Watch should be available once account is transferred");
            }
            this.zzf = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc), null, null, new zzfpf(zzhxkVarZzd, this, zzhxkVarZzd.getPeerId(), null), 3, null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final boolean zzb(Set setupSteps) {
        Intrinsics.checkNotNullParameter(setupSteps, "setupSteps");
        final boolean zContains = setupSteps.contains(StepType.GOOGLE_PAY);
        this.zzd.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfpc
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z = zContains;
                StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 22);
                sb.append("applies to this flow: ");
                sb.append(z);
                return sb.toString();
            }
        });
        return zContains;
    }
}
