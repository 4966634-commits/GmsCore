package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.provisioning.fi.FetchActivationCodeStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.oplus.aiunit.vision.ba8;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdjj implements ba8 {
    final /* synthetic */ zzdjk zza;

    public zzdjj(zzdjk zzdjkVar) {
        this.zza = zzdjkVar;
    }

    @Override // com.oplus.aiunit.vision.ba8
    public final void onFailure(Throwable t) {
        Intrinsics.checkNotNullParameter(t, "t");
        this.zza.zzf(FetchActivationCodeStep.Status.UNKNOWN_FAILURE);
        String[] strArr = zzdjk.zzt;
        if (Log.isLoggable(strArr[0], 6)) {
            for (String str : StringsKt.chunked("Failed to connect to Fi service", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString(), t);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ba8
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final void onSuccess(zzddz zzddzVar) {
        StepCompletionProvider stepCompletionProvider = null;
        if ((zzddzVar != null ? zzddzVar.zza() : null) == zzddy.SUCCESS) {
            String[] strArr = zzdjk.zzt;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Successfully fetched activation code from Fi service", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
        } else {
            String[] strArr2 = zzdjk.zzt;
            if (Log.isLoggable(strArr2[0], 6)) {
                int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                zzddy zzddyVarZza = zzddzVar != null ? zzddzVar.zza() : null;
                new StringBuilder(String.valueOf(zzddyVarZza).length() + 64);
                Objects.toString(zzddyVarZza);
                for (String str3 : StringsKt.chunked("Failed to fetch activation code from Fi service , error code is ".concat(String.valueOf(zzddyVarZza)), length)) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.e(strArr2[0], sb2.toString());
                }
            }
        }
        zzddy zzddyVarZza2 = zzddzVar != null ? zzddzVar.zza() : null;
        if (zzddyVarZza2 == null) {
            return;
        }
        switch (zzdji.zza[zzddyVarZza2.ordinal()]) {
            case 1:
                zzdjk zzdjkVar = this.zza;
                zzdjkVar.zzf(FetchActivationCodeStep.Status.SUCCESS);
                zzdiz zzdizVarZza = zzdjkVar.zza();
                String strZzb = zzddzVar.zzb();
                Intrinsics.checkNotNullExpressionValue(strZzb, "getSimActivationCode(...)");
                zzdizVarZza.zzc(strZzb);
                StepCompletionProvider stepCompletionProvider2 = zzdjkVar.zzm;
                if (stepCompletionProvider2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider2 = null;
                }
                if (stepCompletionProvider2.isValid()) {
                    StepCompletionProvider stepCompletionProvider3 = zzdjkVar.zzm;
                    if (stepCompletionProvider3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    } else {
                        stepCompletionProvider = stepCompletionProvider3;
                    }
                    stepCompletionProvider.finish();
                    break;
                } else {
                    String[] strArr3 = zzdjk.zzt;
                    if (Log.isLoggable(strArr3[0], 6)) {
                        for (String str5 : StringsKt.chunked("StepCompletionProvider is already invalidated", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                            String str6 = strArr3[1];
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                            sb3.append(str6);
                            sb3.append(" ");
                            sb3.append(str5);
                            Log.e(strArr3[0], sb3.toString());
                        }
                        break;
                    }
                }
                break;
            case 2:
                this.zza.zzf(FetchActivationCodeStep.Status.UNKNOWN_FAILURE);
                break;
            case 3:
                this.zza.zzf(FetchActivationCodeStep.Status.UNSUPPORTED_CARRIER_APP_VERSION);
                break;
            case 4:
                this.zza.zzf(FetchActivationCodeStep.Status.UNSUPPORTED_WEAR_COMPANION_APP_VERSION);
                break;
            case 5:
                this.zza.zzf(FetchActivationCodeStep.Status.UNSUPPORTED_DEVICE_BUILD_VERSION);
                break;
            case 6:
                this.zza.zzf(FetchActivationCodeStep.Status.TOO_MANY_DEVICES);
                break;
            case 7:
                this.zza.zzf(FetchActivationCodeStep.Status.PHONE_ALREADY_PAIRED);
                break;
            case 8:
                this.zza.zzf(FetchActivationCodeStep.Status.PHONE_SERVICE_NOT_ACTIVE);
                break;
            case 9:
                this.zza.zzf(FetchActivationCodeStep.Status.UNSUPPORTED_PLAN);
                break;
        }
    }
}
