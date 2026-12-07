package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.autofill.HintConstants;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgfs {
    private final Context zza;

    public zzgfs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zza = context;
    }

    public final zzagw zza() {
        Context context = this.zza;
        if (!context.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            return null;
        }
        Object systemService = context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        zzagj zzagjVarZza = zzagk.zza();
        Intrinsics.checkNotNullExpressionValue(zzagjVarZza, "newBuilder(...)");
        if (telephonyManager.getNetworkOperator() != null) {
            zzagjVarZza.zzc(telephonyManager.getNetworkOperator());
        }
        final String networkOperator = telephonyManager.getNetworkOperator();
        if (!TextUtils.isEmpty(networkOperator)) {
            try {
                Intrinsics.checkNotNull(networkOperator);
                String strSubstring = networkOperator.substring(0, 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                zzagjVarZza.zzb(Integer.parseInt(strSubstring));
                String strSubstring2 = networkOperator.substring(3);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                zzagjVarZza.zza(Integer.parseInt(strSubstring2));
                if (!TextUtils.isEmpty(telephonyManager.getNetworkOperatorName())) {
                    zzagjVarZza.zzc(telephonyManager.getNetworkOperatorName());
                }
            } catch (IndexOutOfBoundsException unused) {
                zzgft.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgfp
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        return "malformed network operator: ".concat(String.valueOf(networkOperator));
                    }
                });
                return null;
            } catch (NumberFormatException unused2) {
                zzgft.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgfr
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        return "malformed network operator: ".concat(String.valueOf(networkOperator));
                    }
                });
                return null;
            }
        }
        zzagv zzagvVarZza = zzagw.zza();
        zzagvVarZza.zza((zzagk) zzagjVarZza.zzR());
        zzjjo zzjjoVarZzR = zzagvVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        final zzagw zzagwVar = (zzagw) zzjjoVarZzR;
        zzgft.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgfq
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzagw zzagwVar2 = zzagwVar;
                new StringBuilder(String.valueOf(zzagwVar2).length() + 39);
                Objects.toString(zzagwVar2);
                return "fetched the following connection info: ".concat(String.valueOf(zzagwVar2));
            }
        });
        return zzagwVar;
    }
}
