package com.google.android.gms.internal.wear_companion;

import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* loaded from: classes3.dex */
public final class zzdjr {
    public static final zzdjq zza = new zzdjq(null);
    private final zzcjc zzb;

    public zzdjr(zzcjc sdkSharedPreferences) {
        Intrinsics.checkNotNullParameter(sdkSharedPreferences, "sdkSharedPreferences");
        this.zzb = sdkSharedPreferences;
    }

    public final void zza(String iccid, String nickName) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        this.zzb.zzb(zzc(iccid), nickName);
    }

    public final String zzb(String iccid) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        return this.zzb.zza(zzc(iccid), "");
    }

    @VisibleForTesting
    public final String zzc(String iccid) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("esim_profile_nickname_%s", Arrays.copyOf(new Object[]{iccid}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
