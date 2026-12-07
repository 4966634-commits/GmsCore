package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.SetupEngine;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.setup.StepType;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzbwc implements zzgnw {
    private final zzgzz zza;
    private final CoroutineDispatcher zzb;
    private final zzdbp zzc;
    private boolean zzd;
    private Job zze;
    private final zzdrl zzf;

    public zzbwc(zzgzz setupStateInternal, CoroutineDispatcher mainDispatcher, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zza = setupStateInternal;
        this.zzb = mainDispatcher;
        this.zzf = featureFlags;
        zzdbp zzdbpVarZza = com.google.android.libraries.wear.companion.setup.zza.zza();
        int iHashCode = hashCode();
        StringBuilder sb = new StringBuilder(String.valueOf(iHashCode).length() + 37);
        sb.append("[BackupPrefetchStepChangedListener](");
        sb.append(iHashCode);
        sb.append(")");
        this.zzc = zzdbpVarZza.zzb(sb.toString());
    }

    public static /* synthetic */ String zzf(zzbwc zzbwcVar, boolean z, SetupEngine.SetupStepChange setupStepChange, boolean z2, boolean z3) {
        boolean z4 = zzbwcVar.zzd;
        SetupStep currentStep = setupStepChange.getCurrentStep();
        int length = String.valueOf(z4).length();
        int length2 = String.valueOf(z).length();
        int length3 = String.valueOf(currentStep).length();
        StringBuilder sb = new StringBuilder(length + 52 + length2 + 14 + length3 + 27 + String.valueOf(z2).length() + 14 + String.valueOf(z3).length());
        sb.append("Evaluating conditions: isFetched=");
        sb.append(z4);
        sb.append(", isPhoneSwitching=");
        sb.append(z);
        sb.append(", currentStep=");
        sb.append(currentStep);
        sb.append(", accountsTransferredEmpty=");
        sb.append(z2);
        sb.append(", isJobActive=");
        sb.append(z3);
        return sb.toString();
    }

    public static /* synthetic */ String zzg(SetupEngine.SetupStepChange setupStepChange, zzbwc zzbwcVar) {
        boolean z = zzbwcVar.zzd;
        StringBuilder sb = new StringBuilder(String.valueOf(setupStepChange).length() + 28 + String.valueOf(z).length() + 31);
        sb.append("OnStepChanged: ");
        sb.append(setupStepChange);
        sb.append(", isFetched: ");
        sb.append(z);
        sb.append("; reset because setup completed");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final void zza(final SetupEngine.SetupStepChange change) {
        Intrinsics.checkNotNullParameter(change, "change");
        zzgzz zzgzzVar = this.zza;
        final boolean zIsPhoneSwitching = zzgzzVar.isPhoneSwitching();
        final boolean zIsEmpty = zzgzzVar.zzl().isEmpty();
        Job job = this.zze;
        final boolean z = job != null && job.isActive();
        zzdbp zzdbpVar = this.zzc;
        zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbvw
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzbwc.zzf(this.zza, zIsPhoneSwitching, change, zIsEmpty, z);
            }
        });
        if (change.getCurrentStep() == null) {
            zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbvu
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzbwc.zzg(change, this);
                }
            });
            Job job2 = this.zze;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.zzd = false;
            return;
        }
        if (this.zzd || zIsEmpty || z) {
            return;
        }
        if (zIsPhoneSwitching) {
            this.zzd = true;
        } else {
            this.zze = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb), null, null, new zzbwb(this, null), 3, null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final boolean zzb(Set setupSteps) {
        Intrinsics.checkNotNullParameter(setupSteps, "setupSteps");
        final boolean zContains = setupSteps.contains(StepType.RESTORE);
        final boolean z = false;
        this.zzc.zzg(new Function0(zContains, z) { // from class: com.google.android.gms.internal.wear_companion.zzbvv
            private final /* synthetic */ boolean zza;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z2 = this.zza;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 85);
                sb.append("doesListenerApplyToThisSetupFlow: setupStepsContainsRestore=");
                sb.append(z2);
                sb.append(", earlyFetchEnabled=false");
                return sb.toString();
            }
        });
        return false;
    }
}
