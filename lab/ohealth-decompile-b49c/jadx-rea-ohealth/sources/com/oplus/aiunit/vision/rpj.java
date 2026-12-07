package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreResult;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface rpj {
    @Insert(onConflict = 1)
    List<Long> a(List<DBSnoreResult> list);

    @Update
    int b(DBSnoreResult dBSnoreResult);

    @Query("delete from DBSnoreResult where ssoid = :ssoid")
    int d(String str);

    @Query("select * from DBSnoreResult where ssoid = :ssoid and date between :startDay and :endDay")
    List<DBSnoreResult> e(String str, int i, int i2);

    @Query("select * from DBSnoreResult where ssoid = :ssoid and date = :date")
    DBSnoreResult f(String str, int i);
}
