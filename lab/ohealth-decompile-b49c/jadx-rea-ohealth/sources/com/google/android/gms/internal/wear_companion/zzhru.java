package com.google.android.gms.internal.wear_companion;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Entity(primaryKeys = {Node.ADDRESS}, tableName = "watch_setup_status")
/* loaded from: classes3.dex */
public final class zzhru {

    @JvmField
    @ColumnInfo(name = Node.ADDRESS)
    public final String zza;

    @JvmField
    @ColumnInfo(name = "setup_status")
    public final WatchSetupStatus zzb;

    @JvmField
    @ColumnInfo(defaultValue = "STATE_UNKNOWN", name = "last_sent_status")
    public final zzakd zzc;

    @JvmField
    @ColumnInfo(defaultValue = "STATE_UNKNOWN", name = "last_received_status")
    public final zzakd zzd;

    public zzhru(String address, WatchSetupStatus watchSetupStatus, zzakd lastSentStatus, zzakd lastReceivedStatus) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(watchSetupStatus, "watchSetupStatus");
        Intrinsics.checkNotNullParameter(lastSentStatus, "lastSentStatus");
        Intrinsics.checkNotNullParameter(lastReceivedStatus, "lastReceivedStatus");
        this.zza = address;
        this.zzb = watchSetupStatus;
        this.zzc = lastSentStatus;
        this.zzd = lastReceivedStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhru)) {
            return false;
        }
        zzhru zzhruVar = (zzhru) obj;
        return Intrinsics.areEqual(this.zza, zzhruVar.zza) && this.zzb == zzhruVar.zzb && this.zzc == zzhruVar.zzc && this.zzd == zzhruVar.zzd;
    }

    public final int hashCode() {
        return (((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode();
    }

    public final String toString() {
        String strZza = zzfrt.zza(this.zzc);
        String strZza2 = zzfrt.zza(this.zzd);
        String str = this.zza;
        int length = String.valueOf(str).length();
        WatchSetupStatus watchSetupStatus = this.zzb;
        int length2 = String.valueOf(watchSetupStatus).length();
        StringBuilder sb = new StringBuilder(length + 32 + length2 + 11 + strZza.length() + 11 + strZza2.length() + 1);
        sb.append("WatchSetupStatusEntity(");
        sb.append(str);
        sb.append(", status=");
        sb.append(watchSetupStatus);
        sb.append(", lastSent=");
        sb.append(strZza);
        sb.append(", lastRecd=");
        sb.append(strZza2);
        sb.append(")");
        return sb.toString();
    }
}
