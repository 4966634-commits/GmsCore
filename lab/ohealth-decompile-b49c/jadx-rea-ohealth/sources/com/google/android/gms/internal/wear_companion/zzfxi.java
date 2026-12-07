package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

@SuppressLint({"NewApi"})
/* loaded from: classes3.dex */
public final class zzfxi {
    public static final zzfxi zza = new zzfxi();
    private static final Map zzb = MapsKt.mapOf(TuplesKt.to(zzfxu.zzb, ""), TuplesKt.to(zzfxu.zzc, "/deeplink/account"), TuplesKt.to(zzfxu.zzd, "/notification/ota"), TuplesKt.to(zzfxu.zze, "/deeplink/photo_picker"), TuplesKt.to(zzfxu.zzh, "/action/send_sms"), TuplesKt.to(zzfxu.zzi, "/deeplink/locale_settings"), TuplesKt.to(zzfxu.zzj, "/deeplink/companion_app_upgrade"), TuplesKt.to(zzfxu.zzm, "/deeplink/notification_cooldown"));

    private zzfxi() {
    }

    public final String zza(zzfxu eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String strZza = zzafn.zzb.zza();
        Object obj = zzb.get(eventType);
        new StringBuilder(strZza.length() + String.valueOf(obj).length());
        Objects.toString(obj);
        return strZza.concat(String.valueOf(obj));
    }
}
