package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep;
import com.google.android.libraries.wear.companion.setup.SetupEngine;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.setup.datasync.DataSyncManager;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcqt implements zzgnw {
    private final zzgzz zza;
    private final DataSyncManager zzb;
    private final zzdbp zzc;
    private final AtomicBoolean zzd;
    private SetupStep zze;

    public zzcqt(zzgzz setupStateInternal, DataSyncManager dataItemSyncResumeManager) {
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(dataItemSyncResumeManager, "dataItemSyncResumeManager");
        this.zza = setupStateInternal;
        this.zzb = dataItemSyncResumeManager;
        zzdbp zzdbpVarZza = com.google.android.libraries.wear.companion.setup.zza.zza();
        int iHashCode = hashCode();
        StringBuilder sb = new StringBuilder(String.valueOf(iHashCode).length() + 32);
        sb.append("[ResumeDataItemSyncController](");
        sb.append(iHashCode);
        sb.append(")");
        this.zzc = zzdbpVarZza.zzb(sb.toString());
        this.zzd = new AtomicBoolean(false);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final void zza(final SetupEngine.SetupStepChange change) {
        Intrinsics.checkNotNullParameter(change, "change");
        if (change.getCurrentStep() == null) {
            this.zzc.zzg(zzcqs.zza);
            this.zzd.set(false);
            this.zze = null;
            return;
        }
        AtomicBoolean atomicBoolean = this.zzd;
        if (atomicBoolean.get()) {
            return;
        }
        zzgzz zzgzzVar = this.zza;
        if (!zzgzzVar.zzu()) {
            this.zzc.zzg(zzcqm.zza);
            atomicBoolean.set(true);
            return;
        }
        if (zzgzzVar.isPhoneSwitching()) {
            this.zzc.zzg(zzcqo.zza);
            atomicBoolean.set(true);
            return;
        }
        zzdbp zzdbpVar = this.zzc;
        zzdbpVar.zzj(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzcqn
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                SetupEngine.SetupStepChange setupStepChange = change;
                new StringBuilder(String.valueOf(setupStepChange).length() + 15);
                Objects.toString(setupStepChange);
                return "onStepChanged: ".concat(String.valueOf(setupStepChange));
            }
        });
        if (change.getTransitionHint() == SetupEngine.TransitionHint.FORWARD && (this.zze instanceof GoogleAccountsSetupStep)) {
            zzdbpVar.zzg(zzcqp.zza);
            if (!atomicBoolean.getAndSet(true)) {
                zzdbpVar.zzg(zzcqr.zza);
                this.zzb.resumeDataSync();
            }
        }
        this.zze = change.getCurrentStep();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgnw
    public final boolean zzb(Set setupSteps) {
        Intrinsics.checkNotNullParameter(setupSteps, "setupSteps");
        this.zzc.zzg(zzcqq.zza);
        return true;
    }
}
