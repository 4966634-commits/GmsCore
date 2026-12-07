package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.relax.DBRelax;
import com.heytap.databaseengineservice.db.table.relax.DBRelaxStat;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface fsg {
    @Insert(onConflict = 1)
    List<Long> a(List<DBRelax> list);

    @Update
    int b(List<DBRelax> list);

    @Query("select MAX(modified_timestamp) from DBRelax where ssoid = :ssoid")
    long c(String str);

    @Query("delete from DBRelax where ssoid = :ssoid")
    int d(String str);

    @Query("select client_data_id, '' as ssoid, device_unique_id, start_timestamp, relax_duration, max_hr, min_hr, stress_value, physical_mental, physical_mental_state, type, sub_type, hr_detail, version, extension, display, sync_status, modified_timestamp, updated from DBRelax where ssoid = :ssoid and (sync_status = 0 or updated = 1) and type > 0 and sub_type > 0 and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :limitCount")
    List<DBRelax> e(long j, long j2, int i, int i2, String str);

    @Query("select * from DBRelax where ssoid = :ssoid and start_timestamp >= :startTime and start_timestamp <= :endTime order by start_timestamp desc")
    List<DBRelax> f(String str, long j, long j2);

    @Query("select * from DBRelax where ssoid = :ssoid and start_timestamp between :startTime and :endTime and display = 1 and type = :type order by start_timestamp desc")
    List<DBRelax> g(String str, long j, long j2, int i);

    @RawQuery
    List<DBRelaxStat> h(SupportSQLiteQuery supportSQLiteQuery);

    @Query("select * from DBRelax where ssoid = :ssoid and start_timestamp between :startTime and :endTime order by start_timestamp desc limit :count")
    List<DBRelax> i(long j, long j2, int i, String str);

    @Query("select * from DBRelax where ssoid = :ssoid and start_timestamp between :startTime and :endTime and display != 2 order by start_timestamp desc")
    List<DBRelax> k(String str, long j, long j2);
}
