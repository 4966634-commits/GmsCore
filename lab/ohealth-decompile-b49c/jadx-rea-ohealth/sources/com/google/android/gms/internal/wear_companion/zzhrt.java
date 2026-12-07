package com.google.android.gms.internal.wear_companion;

import androidx.room.ColumnInfo;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhrt {

    @JvmField
    @ColumnInfo(name = Node.ADDRESS)
    public final String zza;

    @JvmField
    @ColumnInfo(name = "setup_status")
    public final WatchSetupStatus zzb;

    public zzhrt(String address, WatchSetupStatus watchSetupStatus) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(watchSetupStatus, "watchSetupStatus");
        this.zza = address;
        this.zzb = watchSetupStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhrt)) {
            return false;
        }
        zzhrt zzhrtVar = (zzhrt) obj;
        return Intrinsics.areEqual(this.zza, zzhrtVar.zza) && this.zzb == zzhrtVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        WatchSetupStatus watchSetupStatus = this.zzb;
        StringBuilder sb = new StringBuilder(length + 27 + String.valueOf(watchSetupStatus).length() + 1);
        sb.append("SetupStatusEntity(");
        sb.append(str);
        sb.append(", status=");
        sb.append(watchSetupStatus);
        sb.append(")");
        return sb.toString();
    }
}
