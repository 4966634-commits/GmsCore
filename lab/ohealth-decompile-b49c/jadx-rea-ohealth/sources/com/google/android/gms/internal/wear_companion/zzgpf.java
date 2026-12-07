package com.google.android.gms.internal.wear_companion;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Entity(primaryKeys = {Node.ADDRESS}, tableName = "connection_type")
/* loaded from: classes3.dex */
public final class zzgpf {

    @JvmField
    @ColumnInfo(name = Node.ADDRESS)
    public final String zza;

    @JvmField
    @ColumnInfo(name = "connection_type")
    public final ConnectionType zzb;

    public zzgpf(String address, ConnectionType connectionType) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(connectionType, "connectionType");
        this.zza = address;
        this.zzb = connectionType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgpf)) {
            return false;
        }
        zzgpf zzgpfVar = (zzgpf) obj;
        return Intrinsics.areEqual(this.zza, zzgpfVar.zza) && this.zzb == zzgpfVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        ConnectionType connectionType = this.zzb;
        StringBuilder sb = new StringBuilder(length + 46 + String.valueOf(connectionType).length() + 1);
        sb.append("ConnectionTypeEntity(address=");
        sb.append(str);
        sb.append(", connectionType=");
        sb.append(connectionType);
        sb.append(")");
        return sb.toString();
    }
}
