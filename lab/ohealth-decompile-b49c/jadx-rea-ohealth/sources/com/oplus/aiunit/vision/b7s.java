package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.sqlite.SQLiteStatement;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class b7s extends EntityInsertAdapter {
    public b7s(zws zwsVar) {
        Objects.requireNonNull(zwsVar);
    }

    @Override // androidx.room.EntityInsertAdapter
    public final /* synthetic */ void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull Object obj) {
        ihq ihqVar = (ihq) obj;
        sQLiteStatement.mo4747bindText(1, ihqVar.a);
        sQLiteStatement.mo4745bindLong(2, ihqVar.b ? 1L : 0L);
    }

    @Override // androidx.room.EntityInsertAdapter
    @NonNull
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `bool_setting` (`path`,`value`) VALUES (?,?)";
    }
}
