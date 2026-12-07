package com.google.android.libraries.wear.companion.watchfaces.database;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import kotlin.jvm.internal.Intrinsics;

@Entity(indices = {@Index({"node_id", "favorite_id", "photo_id"}), @Index({"node_id", "favorite_id"}), @Index({"node_id"})}, primaryKeys = {"node_id", "favorite_id", "photo_id"})
/* loaded from: classes4.dex */
public final class zzo {

    @ColumnInfo(name = "node_id")
    private final String zza;

    @ColumnInfo(name = "favorite_id")
    private final int zzb;

    @ColumnInfo(name = "photo_id")
    private final String zzc;

    public zzo(String nodeId, int i, String photoId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        this.zza = nodeId;
        this.zzb = i;
        this.zzc = photoId;
    }

    public final String zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzc;
    }
}
