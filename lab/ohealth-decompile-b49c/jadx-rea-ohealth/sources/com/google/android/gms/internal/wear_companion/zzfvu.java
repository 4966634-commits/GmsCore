package com.google.android.gms.internal.wear_companion;

import java.net.InetSocketAddress;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfvu {
    private final InetSocketAddress zza;
    private final InetSocketAddress zzb;

    public zzfvu(InetSocketAddress srcAddress, InetSocketAddress dstAddress) {
        Intrinsics.checkNotNullParameter(srcAddress, "srcAddress");
        Intrinsics.checkNotNullParameter(dstAddress, "dstAddress");
        this.zza = srcAddress;
        this.zzb = dstAddress;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfvu)) {
            return false;
        }
        zzfvu zzfvuVar = (zzfvu) obj;
        return Intrinsics.areEqual(this.zza, zzfvuVar.zza) && Intrinsics.areEqual(this.zzb, zzfvuVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        InetSocketAddress inetSocketAddress = this.zza;
        int length = String.valueOf(inetSocketAddress).length();
        InetSocketAddress inetSocketAddress2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 36 + inetSocketAddress2.toString().length() + 1);
        sb.append("AddressPair(srcAddress=");
        sb.append(inetSocketAddress);
        sb.append(", dstAddress=");
        sb.append(inetSocketAddress2);
        sb.append(")");
        return sb.toString();
    }
}
