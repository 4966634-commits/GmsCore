package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.relax.DBRelaxStat;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface ytg {
    @Query("select 0 as _id,  ssoid, type, sync_status, timezone, display, extension, 0 as modified_timestamp, updated, date, sum(total_duration) as total_duration, sum(total_counts) as total_counts from DBRelaxStat where ssoid = :ssoid and date = :date and type in (:types) and display != 2 group by date order by date desc limit 1")
    List<DBRelaxStat> a(String str, int i, List<Integer> list);

    @Delete
    int b(DBRelaxStat dBRelaxStat);

    @Update
    int c(DBRelaxStat dBRelaxStat);

    @Query("delete from DBRelaxStat where ssoid = :ssoid")
    int d(String str);

    @Query("select * from DBRelaxStat where ssoid = :ssoid and date between :startDate and :endDate order by date desc")
    List<DBRelaxStat> e(String str, int i, int i2);

    @Insert(onConflict = 1)
    Long f(DBRelaxStat dBRelaxStat);

    @Query("select * from DBRelaxStat where ssoid = :ssoid and type = :type and date = :date")
    DBRelaxStat j(String str, int i, int i2);

    @Query("select 0 as _id, ssoid, date, timezone, type, total_duration, total_counts, extension, display,sync_status, modified_timestamp, updated from DBRelaxStat where ssoid = :ssoid and date between :startDate and :endDate order by date desc limit :count")
    List<DBRelaxStat> l(int i, int i2, int i3, String str);

    @RawQuery
    List<DBRelaxStat> o(SupportSQLiteQuery supportSQLiteQuery);
}
