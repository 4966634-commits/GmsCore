package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import com.heytap.databaseengineservice.db.table.snore.DBTypicalFragment;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface bxn {
    @Insert(onConflict = 1)
    List<Long> a(List<DBTypicalFragment> list);

    @Query("delete from DBTypicalFragment where ssoid = :ssoid")
    int d(String str);

    @Query("select * from DBTypicalFragment where ssoid = :ssoid and date between :startDay and :endDay")
    List<DBTypicalFragment> e(String str, int i, int i2);

    @Delete
    int j(List<DBTypicalFragment> list);
}
