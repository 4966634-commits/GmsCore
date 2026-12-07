package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbBuff;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface ajj {
    @Insert(onConflict = 1)
    List<Long> a(List<DBSnoreDbBuff> list);

    @Query("select * from DBSnoreDbBuff where ssoid = :ssoid and mode = :mode and utc_timestamp between :startTime and :endTime")
    List<DBSnoreDbBuff> b(String str, int i, long j, long j2);

    @Query("delete from DBSnoreDbBuff where ssoid = :ssoid")
    int d(String str);

    @Query("select * from DBSnoreDbBuff where ssoid = :ssoid and date between :startDay and :endDay")
    List<DBSnoreDbBuff> e(String str, int i, int i2);

    @Delete
    int j(List<DBSnoreDbBuff> list);

    @Query("select * from DBSnoreDbBuff where ssoid = :ssoid and mode = :mode and date between :startDay and :endDay")
    List<DBSnoreDbBuff> n(String str, int i, int i2, int i3);
}
