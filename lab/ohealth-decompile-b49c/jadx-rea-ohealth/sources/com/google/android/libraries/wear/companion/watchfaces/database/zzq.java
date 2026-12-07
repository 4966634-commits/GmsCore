package com.google.android.libraries.wear.companion.watchfaces.database;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.sqlite.SQLiteStatement;
import java.util.Objects;

/* loaded from: classes4.dex */
final class zzq extends EntityInsertAdapter {
    public zzq(zzy zzyVar) {
        Objects.requireNonNull(zzyVar);
    }

    @Override // androidx.room.EntityInsertAdapter
    public final /* synthetic */ void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull Object obj) {
        zzo zzoVar = (zzo) obj;
        sQLiteStatement.mo4747bindText(1, zzoVar.zza());
        sQLiteStatement.mo4745bindLong(2, zzoVar.zzb());
        sQLiteStatement.mo4747bindText(3, zzoVar.zzc());
    }

    @Override // androidx.room.EntityInsertAdapter
    @NonNull
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `WatchFacePhotosMetadata` (`node_id`,`favorite_id`,`photo_id`) VALUES (?,?,?)";
    }
}
