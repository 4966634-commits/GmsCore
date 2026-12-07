package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.provisioning.common.steps.ConfirmationCodeSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.oplus.aiunit.vision.jse;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdip extends ConfirmationCodeSetupStep {
    public static final zzdin zza = new zzdin(null);
    private static final String[] zzi = zzbni.zza(zzdgx.zzd(), "[ConfirmationCodeSetupStep]");
    private final /* synthetic */ zzdgw zzb;
    private final zzdjc zzc;
    private final zzbpj zzd;
    private final zzius zze;
    private final zzhab zzf;
    private StepCompletionProvider zzg;
    private zzbpi zzh;

    public zzdip(zzdjc provisioningState, zzbpj zzbpjVar, zzius cwEsimBuilder, zzhab stepCounterFactory) {
        Intrinsics.checkNotNullParameter(provisioningState, "provisioningState");
        Intrinsics.checkNotNullParameter(cwEsimBuilder, "cwEsimBuilder");
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        this.zzb = new zzdgw(cwEsimBuilder);
        this.zzc = provisioningState;
        this.zzd = zzbpjVar;
        this.zze = cwEsimBuilder;
        this.zzf = stepCounterFactory;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.common.steps.ConfirmationCodeSetupStep
    public final String getCarrierName() {
        return this.zzc.zza().zze();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        zzdjc zzdjcVar = this.zzc;
        return zzdjcVar.zza().zzc() && zzdjcVar.zza().zza().length() == 0;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzg = stepCompletionProvider;
        zzbpj zzbpjVar = this.zzd;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzb, this.zzb.zza(), 0L, 4, null);
        }
        this.zzh = zzbpjVar != null ? zzbpjVar.zze(zzdgv.zzl, this.zzb.zza()) : null;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        zzbpj zzbpjVar = this.zzd;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzc, this.zzb.zza(), 0L, 4, null);
        }
        zzbpi zzbpiVar = this.zzh;
        if (zzbpiVar != null) {
            zzbpiVar.zza();
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.common.steps.ConfirmationCodeSetupStep
    public final void setConfirmationCode(String confirmationCode) {
        Intrinsics.checkNotNullParameter(confirmationCode, "confirmationCode");
        jse.e(!StringsKt.isBlank(confirmationCode), zzdio.zza);
        this.zzc.zza().zzb(confirmationCode);
        StepCompletionProvider stepCompletionProvider = this.zzg;
        StepCompletionProvider stepCompletionProvider2 = null;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        if (stepCompletionProvider.isValid()) {
            StepCompletionProvider stepCompletionProvider3 = this.zzg;
            if (stepCompletionProvider3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            } else {
                stepCompletionProvider2 = stepCompletionProvider3;
            }
            stepCompletionProvider2.finish();
            return;
        }
        String[] strArr = zzi;
        if (Log.isLoggable(strArr[0], 6)) {
            for (String str : StringsKt.chunked("StepCompletionProvider is already invalidated", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString());
            }
        }
    }

    public final String toString() {
        boolean zIsAvailable = isAvailable();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 36);
        sb.append("ConfirmationCodeSetupStep(available=");
        sb.append(zIsAvailable);
        return sb.toString();
    }
}
