package com.google.android.gms.internal.wear_companion;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.CarrierAppSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdmp extends CarrierAppSetupStep {
    public static final zzdmo zza = new zzdmo(null);
    private static final String[] zzl = zzbni.zza(zzdgx.zzd(), "[CarrierAppSetupStep]");
    private final /* synthetic */ zzdgw zzb;
    private final zzdja zzc;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzd;
    private final PackageManager zze;
    private final zzbpj zzf;
    private final zzius zzg;
    private final zzhab zzh;
    private boolean zzi;
    private StepCompletionProvider zzj;
    private zzbpi zzk;

    public zzdmp(zzdja setupState, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfig, PackageManager packageManager, zzbpj zzbpjVar, zzius cwEsimBuilder, zzhab stepCounterFactory) {
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(carrierConfig, "carrierConfig");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(cwEsimBuilder, "cwEsimBuilder");
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        this.zzb = new zzdgw(cwEsimBuilder);
        this.zzc = setupState;
        this.zzd = carrierConfig;
        this.zze = packageManager;
        this.zzf = zzbpjVar;
        this.zzg = cwEsimBuilder;
        this.zzh = stepCounterFactory;
        this.zzi = true;
    }

    private final boolean zza() throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        CarrierAppSetupStep.AppInfo appInfo = getAppInfo();
        String packageName = appInfo != null ? appInfo.getPackageName() : null;
        if (packageName == null || packageName.length() == 0) {
            String[] strArr = zzl;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Carrier app not required.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            return false;
        }
        try {
            PackageInfo packageInfo = this.zze.getPackageInfo(packageName, 0);
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                if (applicationInfo.enabled) {
                    return false;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        String[] strArr2 = zzl;
        if (Log.isLoggable(strArr2[0], 4)) {
            for (String str3 : StringsKt.chunked("Carrier app not found or not enabled. Make download prompt available.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr2[0], sb2.toString());
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.CarrierAppSetupStep
    public final void finish() {
        this.zzi = false;
        this.zzc.zzi(true);
        StepCompletionProvider stepCompletionProvider = this.zzj;
        StepCompletionProvider stepCompletionProvider2 = null;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        if (stepCompletionProvider.isValid()) {
            StepCompletionProvider stepCompletionProvider3 = this.zzj;
            if (stepCompletionProvider3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            } else {
                stepCompletionProvider2 = stepCompletionProvider3;
            }
            stepCompletionProvider2.finish();
            return;
        }
        String[] strArr = zzl;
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

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.CarrierAppSetupStep
    public final CarrierAppSetupStep.AppInfo getAppInfo() {
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zzd;
        String strZzy = zzfVar.zzy();
        String strZzz = zzfVar.zzz();
        if (strZzy == null || StringsKt.isBlank(strZzy) || strZzz == null || StringsKt.isBlank(strZzz)) {
            return null;
        }
        return new CarrierAppSetupStep.AppInfo(strZzy, strZzz, zzfVar.zzB());
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.CarrierAppSetupStep
    public final String getCarrierName() {
        return this.zzd.zzf();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return zza() && this.zzi;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzbpj zzbpjVar = this.zzf;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzb, this.zzb.zza(), 0L, 4, null);
        }
        this.zzk = zzbpjVar != null ? zzbpjVar.zze(zzdgv.zzk, this.zzb.zza()) : null;
        this.zzj = stepCompletionProvider;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        this.zzg.zzf(zzdgv.zza.zza(this.zzc.zzj()));
        zzbpj zzbpjVar = this.zzf;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzc, this.zzb.zza(), 0L, 4, null);
        }
        zzbpi zzbpiVar = this.zzk;
        if (zzbpiVar != null) {
            zzbpiVar.zza();
        }
    }

    public final String toString() {
        boolean zIsAvailable = isAvailable();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 31);
        sb.append("CarrierAppSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(")");
        return sb.toString();
    }
}
