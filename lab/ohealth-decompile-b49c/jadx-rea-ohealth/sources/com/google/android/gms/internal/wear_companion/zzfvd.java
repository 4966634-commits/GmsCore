package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfvd extends zzfvf {
    private final byte[] zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfvd(zzfvs node, byte[] packet) {
        super(node, null);
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(packet, "packet");
        this.zza = packet;
    }

    public final String toString() {
        byte[] bArr = this.zza;
        zzfvs zzfvsVarZzb = zzb();
        int length = bArr.length;
        String strZza = zzbna.zza(this);
        int length2 = String.valueOf(zzfvsVarZzb).length();
        StringBuilder sb = new StringBuilder(length2 + 13 + String.valueOf(length).length() + 2 + String.valueOf(strZza).length());
        sb.append("Packet(");
        sb.append(zzfvsVarZzb);
        sb.append(", len=");
        sb.append(length);
        sb.append(")@");
        sb.append(strZza);
        return sb.toString();
    }

    public final byte[] zza() {
        return this.zza;
    }
}
