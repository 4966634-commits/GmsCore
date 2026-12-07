package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbpw {
    public static final zzbpu zza(zzjhx zzjhxVar) {
        if (zzjhxVar == null || zzjhxVar.zzo()) {
            return null;
        }
        byte[] bArrZzs = zzjhxVar.zzs();
        Intrinsics.checkNotNullExpressionValue(bArrZzs, "toByteArray(...)");
        return zzbpv.zza(bArrZzs);
    }
}
