package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public interface zzbph {
    String zzaQ();

    default String zzaR() {
        String strZzb = zzb();
        int length = String.valueOf(strZzb).length();
        String strZzaQ = zzaQ();
        StringBuilder sb = new StringBuilder(strZzaQ.length() + 1 + length);
        sb.append(strZzaQ);
        sb.append(":");
        sb.append(strZzb);
        return sb.toString();
    }

    String zzb();
}
