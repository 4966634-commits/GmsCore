package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.PhoneSubscription;
import com.google.android.libraries.wear.companion.esim.model.EsimModel;
import com.google.android.libraries.wear.companion.setup.EsimSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgxb extends EsimSetupStep {
    private final zzgzz zza;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzb;
    private final zzgnx zzc;
    private StepCompletionProvider zzd;
    private boolean zze;

    public zzgxb(zzgzz setupState, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfig, zzgnx setupLogger) {
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(carrierConfig, "carrierConfig");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        this.zza = setupState;
        this.zzb = carrierConfig;
        this.zzc = setupLogger;
    }

    @Override // com.google.android.libraries.wear.companion.setup.EsimSetupStep
    public final void finish() {
        StepCompletionProvider stepCompletionProvider = this.zzd;
        StepCompletionProvider stepCompletionProvider2 = null;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        if (stepCompletionProvider.isValid()) {
            StepCompletionProvider stepCompletionProvider3 = this.zzd;
            if (stepCompletionProvider3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            } else {
                stepCompletionProvider2 = stepCompletionProvider3;
            }
            stepCompletionProvider2.finish();
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        zzgzz zzgzzVar = this.zza;
        boolean z = false;
        if (zzgzzVar.zzN()) {
            this.zzc.zzd(zzgvh.zzl);
            return false;
        }
        EsimModel esimModel = zzgzzVar.zzaq().getEsimModel();
        if (zzgzzVar.isPhoneSwitching()) {
            return esimModel.doesActivePhoneSubscriptionsExist();
        }
        boolean zAreEqual = Intrinsics.areEqual(esimModel.isEsimProvisioningAvailable(false).getCurrentValue(), Boolean.TRUE);
        List<PhoneSubscription> currentValue = esimModel.getActiveSubscriptionsForProvisioning().getCurrentValue();
        boolean z2 = (currentValue == null || currentValue.isEmpty()) ? false : true;
        if (zAreEqual && z2) {
            z = true;
        }
        this.zze = z;
        return z;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzd = stepCompletionProvider;
    }

    @Override // com.google.android.libraries.wear.companion.setup.EsimSetupStep
    public final void skip() {
        this.zzc.zzc(this, zzbpo.zzb, zzbpp.zzc);
        StepCompletionProvider stepCompletionProvider = this.zzd;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    public final String toString() {
        boolean z = this.zze;
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 25);
        sb.append("EsimSetupStep(available=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }
}
