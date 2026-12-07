package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBSportDataDetail;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface u5k {
    @Insert(onConflict = 1)
    List<Long> a(List<DBSportDataDetail> list);

    @Update
    int b(List<DBSportDataDetail> list);

    @Query("select * from DBSportDataDetail where ssoid = :ssoid and start_time between :startTime and :endTime and display = :display order by case when :sortOrder = 1 then start_time end desc, case when :sortOrder = 0 then start_time end asc limit :limit")
    List<DBSportDataDetail> c(String str, long j, long j2, int i, int i2, int i3);

    @Query("delete from DBSportDataDetail where ssoid = :ssoid")
    int d(String str);

    @Query("select _id, '' as ssoid, client_data_id, device_unique_id, device_category, start_time, end_time, sport_mode, steps, distance, calories, altitude_offset, display, sync_status, updated, data_version, workout, sedentary_state, amount_of_exercise, modified_time, timezone from DBSportDataDetail where ssoid = :ssoid and (sync_status = 0 or updated = 1) and start_time between :startTime and :endTime order by case when :sortOrder = 1 then start_time end desc, case when :sortOrder = 0 then start_time end asc limit :limitCount")
    List<DBSportDataDetail> e(long j, long j2, int i, int i2, String str);

    @Query("select * from DBSportDataDetail where ssoid = :ssoid and start_time >= :startTime and end_time <= :endTime and display = 1 order by start_time desc")
    List<DBSportDataDetail> f(String str, long j, long j2);

    @Query("delete from DBSportDataDetail where ssoid = :ssoid")
    int g(String str);

    @Query("select MAX(modified_time) from DBSportDataDetail where ssoid = :ssoid and modified_time between :startOfToday and :currentTime")
    long h(String str, long j, long j2);

    @Query("select * from DBSportDataDetail where ssoid = :ssoid and start_time between :startTime and :endTime order by start_time desc limit :count")
    List<DBSportDataDetail> i(long j, long j2, int i, String str);

    @Delete
    int j(List<DBSportDataDetail> list);

    @Query("select * from DBSportDataDetail where ssoid = :ssoid and start_time between :startTime and :endTime order by start_time desc")
    List<DBSportDataDetail> k(String str, long j, long j2);

    @Query("select * from DBSportDataDetail where ssoid = :ssoid and start_time between :startTime and :endTime and display = :display group by start_time order by case when :sortOrder = 1 then start_time end desc, case when :sortOrder = 0 then start_time end asc")
    List<DBSportDataDetail> l(String str, long j, long j2, int i, int i2);

    @RawQuery
    List<DBSportDataDetail> m(SupportSQLiteQuery supportSQLiteQuery);

    @Query("select * from DBSportDataDetail where ssoid = :ssoid and start_time >= :startTime and end_time <= :endTime and display = 1 order by start_time desc")
    List<DBSportDataDetail> n(String str, long j, long j2);

    @RawQuery
    List<DBSportDataStat> o(SupportSQLiteQuery supportSQLiteQuery);

    @Query("select * from DBSportDataDetail where ssoid = :ssoid and device_unique_id in (:deviceUniqueIdList) and start_time in (:startTimestampList)")
    List<DBSportDataDetail> p(String str, List<String> list, List<Long> list2);

    @RawQuery
    List<DBSportDataStat> q(SupportSQLiteQuery supportSQLiteQuery);

    @Query("select * from DBSportDataDetail where ssoid = :ssoid and steps > 0 and start_time between :startTime and :endTime group by device_unique_id")
    List<DBSportDataDetail> r(String str, long j, long j2);
}
