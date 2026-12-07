package com.google.android.gms.internal.wear_companion;

import androidx.room.ColumnInfo;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhrr {

    @JvmField
    @ColumnInfo(name = Node.ADDRESS)
    public final String zza;

    @JvmField
    @ColumnInfo(name = "last_received_status")
    public final zzakd zzb;

    public zzhrr(String address, zzakd lastReceivedStatus) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(lastReceivedStatus, "lastReceivedStatus");
        this.zza = address;
        this.zzb = lastReceivedStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhrr)) {
            return false;
        }
        zzhrr zzhrrVar = (zzhrr) obj;
        return Intrinsics.areEqual(this.zza, zzhrrVar.zza) && this.zzb == zzhrrVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String strZza = zzfrt.zza(this.zzb);
        int length = strZza.length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 36 + length + 1);
        sb.append("LastReceivedStatusEntity(");
        sb.append(str);
        sb.append(", lastRecd=");
        sb.append(strZza);
        sb.append(")");
        return sb.toString();
    }
}
