package com.google.android.libraries.wear.companion.deviceusagemetrics.database;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.jvm.internal.Intrinsics;

@Entity(primaryKeys = {"type", "node_id"})
/* loaded from: classes4.dex */
public final class zzn {

    @ColumnInfo(name = "node_id")
    private final String zza;

    @ColumnInfo(name = "type")
    private final String zzb;

    @ColumnInfo(name = "last_sync_timestamp")
    private final long zzc;

    @ColumnInfo(name = "last_synced_bucket")
    private final long zzd;

    public zzn(String nodeId, String type, long j, long j2) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.zza = nodeId;
        this.zzb = type;
        this.zzc = j;
        this.zzd = j2;
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final long zzc() {
        return this.zzc;
    }

    public final long zzd() {
        return this.zzd;
    }
}
