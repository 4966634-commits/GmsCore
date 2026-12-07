package com.google.android.libraries.wear.companion.deviceusagemetrics.database;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.sqlite.SQLiteStatement;
import java.util.Objects;

/* loaded from: classes4.dex */
final class zzc extends EntityInsertAdapter {
    public zzc(zzk zzkVar) {
        Objects.requireNonNull(zzkVar);
    }

    @Override // androidx.room.EntityInsertAdapter
    public final /* synthetic */ void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull Object obj) {
        zzo zzoVar = (zzo) obj;
        sQLiteStatement.mo4747bindText(1, zzoVar.zza());
        sQLiteStatement.mo4745bindLong(2, zzoVar.zzb());
        sQLiteStatement.mo4745bindLong(3, zzoVar.zzc());
    }

    @Override // androidx.room.EntityInsertAdapter
    @NonNull
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `OnOffBodyMetricsEntry` (`node_id`,`bucket_start_timestamp`,`on_duration`) VALUES (?,?,?)";
    }
}
