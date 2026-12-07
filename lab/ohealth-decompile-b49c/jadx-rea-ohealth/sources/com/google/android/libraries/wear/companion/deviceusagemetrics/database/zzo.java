package com.google.android.libraries.wear.companion.deviceusagemetrics.database;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.jvm.internal.Intrinsics;

@Entity(primaryKeys = {"node_id", "bucket_start_timestamp"})
/* loaded from: classes4.dex */
public final class zzo {

    @ColumnInfo(name = "node_id")
    private final String zza;

    @ColumnInfo(name = "bucket_start_timestamp")
    private final long zzb;

    @ColumnInfo(name = "on_duration")
    private final int zzc;

    public zzo(String nodeId, long j, int i) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zza = nodeId;
        this.zzb = j;
        this.zzc = i;
    }

    public final String zza() {
        return this.zza;
    }

    public final long zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zzc;
    }
}
