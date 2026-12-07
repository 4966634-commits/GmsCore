package com.google.android.gms.internal.wear_companion;

import java.security.MessageDigest;
import java.util.Base64;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzedx {
    private zzedx() {
        throw null;
    }

    public static final /* synthetic */ String zza(zzedx zzedxVar, zzjhx zzjhxVar) {
        Base64.Encoder encoderWithoutPadding = Base64.getUrlEncoder().withoutPadding();
        MessageDigest messageDigest = zzeec.zze;
        messageDigest.update(zzjhxVar.zzj());
        String strEncodeToString = encoderWithoutPadding.encodeToString(messageDigest.digest());
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public /* synthetic */ zzedx(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
