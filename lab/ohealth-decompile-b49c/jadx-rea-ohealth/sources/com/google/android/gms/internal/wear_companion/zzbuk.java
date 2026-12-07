package com.google.android.gms.internal.wear_companion;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbuk {
    private final String zza;
    private final byte[] zzb;
    private final byte[] zzc;

    public zzbuk(String sourceNodeId, byte[] bArr, byte[] bArr2) {
        Intrinsics.checkNotNullParameter(sourceNodeId, "sourceNodeId");
        this.zza = sourceNodeId;
        this.zzb = bArr;
        this.zzc = bArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbuk)) {
            return false;
        }
        zzbuk zzbukVar = (zzbuk) obj;
        return Intrinsics.areEqual(this.zza, zzbukVar.zza) && Intrinsics.areEqual(this.zzb, zzbukVar.zzb) && Intrinsics.areEqual(this.zzc, zzbukVar.zzc);
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() * 31;
        byte[] bArr = this.zzb;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        byte[] bArr2 = this.zzc;
        return iHashCode2 + (bArr2 != null ? Arrays.hashCode(bArr2) : 0);
    }

    public final String toString() {
        byte[] bArr = this.zzc;
        String string = Arrays.toString(this.zzb);
        String string2 = Arrays.toString(bArr);
        String str = this.zza;
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 47 + String.valueOf(string).length() + 14 + String.valueOf(string2).length() + 1);
        sb.append("ReceivedDeepLink(sourceNodeId=");
        sb.append(str);
        sb.append(", activationInfo=");
        sb.append(string);
        sb.append(", accountInfo=");
        sb.append(string2);
        sb.append(")");
        return sb.toString();
    }
}
