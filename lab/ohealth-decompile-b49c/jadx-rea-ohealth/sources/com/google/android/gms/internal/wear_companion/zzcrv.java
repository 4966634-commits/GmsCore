package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.telephony.TelephonyManager;
import androidx.autofill.HintConstants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcrv implements zzjsm {
    private final zzjss zza;

    private zzcrv(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcrv zzc(zzjss zzjssVar) {
        return new zzcrv(zzjssVar);
    }

    public static TelephonyManager zzd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        zzjsr.zzb(telephonyManager);
        return telephonyManager;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final TelephonyManager zzb() {
        return zzd((Context) this.zza.zzb());
    }
}
