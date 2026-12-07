package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfvc extends zzfvf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfvc(zzfvs node) {
        super(node, null);
        Intrinsics.checkNotNullParameter(node, "node");
    }

    public final String toString() {
        zzfvs zzfvsVarZzb = zzb();
        String strZza = zzbna.zza(this);
        StringBuilder sb = new StringBuilder(String.valueOf(zzfvsVarZzb).length() + 15 + String.valueOf(strZza).length());
        sb.append("Disconnected(");
        sb.append(zzfvsVarZzb);
        sb.append(")@");
        sb.append(strZza);
        return sb.toString();
    }
}
