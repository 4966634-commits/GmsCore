package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.sportrecord.DBSportMetadata;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface pek {
    @Insert(onConflict = 1)
    List<Long> a(List<DBSportMetadata> list);

    @RawQuery
    List<DBSportMetadata> b(SupportSQLiteQuery supportSQLiteQuery);

    @Query("delete from DBSportMetadata where ssoid = :ssoid and start_timestamp = :startTimestamp and end_timestamp = :endTimestamp and sport_mode = :sportMode")
    void c(String str, long j, long j2, int i);

    @Query("delete from DBSportMetadata where ssoid = :ssoid")
    int d(String str);

    @Query("select * from DBSportMetadata where ssoid = :ssoid and type = :type and (start_timestamp > :afterTs or (start_timestamp = :afterTs and data_client > :afterDataClient)) order by start_timestamp asc, data_client asc limit :limit")
    List<DBSportMetadata> e(String str, int i, long j, String str2, int i2);

    @Query("select * from DBSportMetadata where ssoid = :ssoid and start_timestamp >= :startTime and end_timestamp <= :endTime order by start_timestamp desc")
    List<DBSportMetadata> f(String str, long j, long j2);

    @RawQuery
    Cursor g(SupportSQLiteQuery supportSQLiteQuery);

    @Query("select * from DBSportMetadata where ssoid = :ssoid and start_timestamp between :startTime and :endTime order by start_timestamp desc limit :count")
    List<DBSportMetadata> i(long j, long j2, int i, String str);

    @Delete
    int j(List<DBSportMetadata> list);
}
