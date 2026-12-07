package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes3.dex */
public final class zzckh {
    private zzckh() {
        throw null;
    }

    public static /* synthetic */ String zza(zzbpp zzbppVar, zzbpo zzbpoVar, String str, byte b) {
        String strZzb = zzbpoVar.zzb();
        String strZzb2 = zzcll.zzb(zzbpoVar, zzbppVar);
        StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + b + strZzb2.length());
        sb.append(str);
        sb.append(strZzb);
        sb.append(strZzb2);
        return sb.toString();
    }

    public /* synthetic */ zzckh(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
