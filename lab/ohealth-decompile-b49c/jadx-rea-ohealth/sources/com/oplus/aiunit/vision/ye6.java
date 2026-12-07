package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBDisturbSleepStat;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface ye6 {
    @Insert(onConflict = 1)
    List<Long> a(List<DBDisturbSleepStat> list);

    @Query("delete from DBDisturbSleepStat where ssoid = :ssoid")
    void d(String str);

    @Query("delete from DBDisturbSleepStat where ssoid = :ssoid")
    int g(String str);

    @Query("select *from DBDisturbSleepStat where ssoid = :ssoid and sync_status = 0")
    List<DBDisturbSleepStat> h(String str);

    @RawQuery
    List<DBDisturbSleepStat> i(SupportSQLiteQuery supportSQLiteQuery);

    @Query("select max(date) from DBDisturbSleepStat where ssoid = :ssoid")
    int j(String str);

    @RawQuery
    int k(SimpleSQLiteQuery simpleSQLiteQuery);

    @Query("select * from DBDisturbSleepStat where ssoid = :ssoid and date between :startDate and :endDate order by date desc limit :count")
    List<DBDisturbSleepStat> l(int i, int i2, int i3, String str);
}
