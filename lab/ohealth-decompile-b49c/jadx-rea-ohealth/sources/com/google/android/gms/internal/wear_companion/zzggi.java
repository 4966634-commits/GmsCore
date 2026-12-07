package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final /* synthetic */ class zzggi implements Function1 {
    static final /* synthetic */ zzggi zza = new zzggi();

    private /* synthetic */ zzggi() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzakr zzakrVar = (zzakr) obj;
        int iZza = zzakrVar.zza();
        String strName = zzakrVar.name();
        StringBuilder sb = new StringBuilder(String.valueOf(iZza).length() + 1 + String.valueOf(strName).length());
        sb.append(iZza);
        sb.append(":");
        sb.append(strName);
        return sb.toString();
    }
}
