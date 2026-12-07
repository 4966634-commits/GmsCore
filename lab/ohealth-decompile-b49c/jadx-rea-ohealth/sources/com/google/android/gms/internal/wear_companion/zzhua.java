package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhua {
    private zzhua() {
        throw null;
    }

    public static final /* synthetic */ String zzb(zzhua zzhuaVar) {
        String strZza = zzaon.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        return strZza;
    }

    public final String zza(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        String strZza = zzaon.zzb.zza();
        StringBuilder sb = new StringBuilder(strZza.length() + 1 + String.valueOf(peerId).length());
        sb.append(strZza);
        sb.append("/");
        sb.append(peerId);
        return sb.toString();
    }

    public /* synthetic */ zzhua(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
