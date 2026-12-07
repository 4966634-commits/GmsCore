package com.google.android.gms.internal.wear_companion;

import android.telephony.SmsManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdsg implements zzjsm {
    public static zzdsg zza() {
        return zzdsf.zza;
    }

    public static SmsManager zzc() {
        SmsManager smsManager = SmsManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(smsManager, "getDefault(...)");
        zzjsr.zzb(smsManager);
        return smsManager;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzc();
    }
}
