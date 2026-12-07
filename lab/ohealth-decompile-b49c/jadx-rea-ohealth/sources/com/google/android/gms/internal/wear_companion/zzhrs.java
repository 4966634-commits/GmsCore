package com.google.android.gms.internal.wear_companion;

import androidx.room.ColumnInfo;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhrs {

    @JvmField
    @ColumnInfo(name = Node.ADDRESS)
    public final String zza;

    @JvmField
    @ColumnInfo(name = "last_sent_status")
    public final zzakd zzb;

    public zzhrs(String address, zzakd lastSentStatus) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(lastSentStatus, "lastSentStatus");
        this.zza = address;
        this.zzb = lastSentStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhrs)) {
            return false;
        }
        zzhrs zzhrsVar = (zzhrs) obj;
        return Intrinsics.areEqual(this.zza, zzhrsVar.zza) && this.zzb == zzhrsVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String strZza = zzfrt.zza(this.zzb);
        int length = strZza.length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 32 + length + 1);
        sb.append("LastSentStatusEntity(");
        sb.append(str);
        sb.append(", lastSent=");
        sb.append(strZza);
        sb.append(")");
        return sb.toString();
    }
}
