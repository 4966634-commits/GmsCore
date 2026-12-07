package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgfo {
    public static final String zza(zzake zzakeVar) {
        Intrinsics.checkNotNullParameter(zzakeVar, "<this>");
        String strZza = zzfrt.zza(zzakeVar.zza());
        StringBuilder sb = new StringBuilder(strZza.length() + 14);
        sb.append("Status(state=");
        sb.append(strZza);
        sb.append(")");
        return sb.toString();
    }
}
