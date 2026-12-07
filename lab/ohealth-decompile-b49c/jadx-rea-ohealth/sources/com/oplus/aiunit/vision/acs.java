package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.sqlite.SQLiteStatement;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class acs extends EntityInsertAdapter {
    public acs(zws zwsVar) {
        Objects.requireNonNull(zwsVar);
    }

    @Override // androidx.room.EntityInsertAdapter
    public final /* synthetic */ void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull Object obj) {
        sQLiteStatement.mo4747bindText(1, ((trq) obj).a);
        sQLiteStatement.mo4745bindLong(2, r4.b);
    }

    @Override // androidx.room.EntityInsertAdapter
    @NonNull
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `int_setting` (`path`,`value`) VALUES (?,?)";
    }
}
