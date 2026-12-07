package com.google.android.libraries.wear.companion.watchfaces.database;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.sqlite.SQLiteStatement;
import java.util.Objects;

/* loaded from: classes4.dex */
final class zzb extends EntityInsertAdapter {
    public zzb(zzk zzkVar) {
        Objects.requireNonNull(zzkVar);
    }

    @Override // androidx.room.EntityInsertAdapter
    public final /* synthetic */ void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull Object obj) {
        zzn zznVar = (zzn) obj;
        sQLiteStatement.mo4747bindText(1, zznVar.zza());
        sQLiteStatement.mo4747bindText(2, zznVar.zzb());
        sQLiteStatement.mo4743bindBlob(3, zznVar.zzc());
    }

    @Override // androidx.room.EntityInsertAdapter
    @NonNull
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `StyleSchemaEntity` (`component_name`,`digest_hash`,`user_style_schema`) VALUES (?,?,?)";
    }
}
