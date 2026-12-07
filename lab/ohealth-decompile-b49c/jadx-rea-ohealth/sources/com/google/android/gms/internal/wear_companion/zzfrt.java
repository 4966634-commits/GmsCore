package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfrt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final String zza(Enum r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int iZza = ((zzjjy) r3).zza();
        String strName = r3.name();
        StringBuilder sb = new StringBuilder(String.valueOf(iZza).length() + 2 + String.valueOf(strName).length() + 1);
        sb.append(iZza);
        sb.append(" (");
        sb.append(strName);
        sb.append(")");
        return sb.toString();
    }
}
