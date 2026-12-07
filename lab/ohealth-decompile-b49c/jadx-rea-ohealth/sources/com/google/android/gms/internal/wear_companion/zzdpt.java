package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.ActivationCodeSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdpt extends ActivationCodeSetupStep {
    public static final zzdps zza = new zzdps(null);
    private static final String[] zzj = zzbni.zza(zzdgx.zzd(), "[ActivationCodeSetupStep]");
    private final /* synthetic */ zzdgw zzb;
    private final zzdjm zzc;
    private final zzdjb zzd;
    private final zzbpj zze;
    private final zzius zzf;
    private final zzhab zzg;
    private StepCompletionProvider zzh;
    private zzbpi zzi;

    public zzdpt(zzdjm esimSetupHelper, zzdjb provisioningState, zzbpj zzbpjVar, zzius cwEsimBuilder, zzhab stepCounterFactory) {
        Intrinsics.checkNotNullParameter(esimSetupHelper, "esimSetupHelper");
        Intrinsics.checkNotNullParameter(provisioningState, "provisioningState");
        Intrinsics.checkNotNullParameter(cwEsimBuilder, "cwEsimBuilder");
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        this.zzb = new zzdgw(cwEsimBuilder);
        this.zzc = esimSetupHelper;
        this.zzd = provisioningState;
        this.zze = zzbpjVar;
        this.zzf = cwEsimBuilder;
        this.zzg = stepCounterFactory;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return this.zzd.zzb().length() == 0;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.ActivationCodeSetupStep
    public final boolean isQrScannerAvailable() {
        return this.zzd.zzd();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzh = stepCompletionProvider;
        zzbpj zzbpjVar = this.zze;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzb, this.zzb.zza(), 0L, 4, null);
        }
        this.zzi = zzbpjVar != null ? zzbpjVar.zze(zzdgv.zzi, this.zzb.zza()) : null;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        zzbpj zzbpjVar = this.zze;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzc, this.zzb.zza(), 0L, 4, null);
        }
        zzbpi zzbpiVar = this.zzi;
        if (zzbpiVar != null) {
            zzbpiVar.zza();
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.ActivationCodeSetupStep
    public final boolean setActivationCode(String activationCode) {
        Intrinsics.checkNotNullParameter(activationCode, "activationCode");
        zzdjm zzdjmVar = this.zzc;
        if (!zzdjmVar.zza(activationCode)) {
            return false;
        }
        zzdjb zzdjbVar = this.zzd;
        zzdjbVar.zzc(activationCode);
        zzdjbVar.zza().zzd(zzdjmVar.zzb(activationCode));
        StepCompletionProvider stepCompletionProvider = this.zzh;
        StepCompletionProvider stepCompletionProvider2 = null;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        if (stepCompletionProvider.isValid()) {
            StepCompletionProvider stepCompletionProvider3 = this.zzh;
            if (stepCompletionProvider3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            } else {
                stepCompletionProvider2 = stepCompletionProvider3;
            }
            stepCompletionProvider2.finish();
        } else {
            String[] strArr = zzj;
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
        return true;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.ActivationCodeSetupStep
    public final boolean switchToQrScanner() {
        StepCompletionProvider stepCompletionProvider = this.zzh;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        return stepCompletionProvider.navigateBack();
    }

    public final String toString() {
        boolean zIsAvailable = isAvailable();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 34);
        sb.append("ActivationCodeSetupStep(available=");
        sb.append(zIsAvailable);
        return sb.toString();
    }
}
