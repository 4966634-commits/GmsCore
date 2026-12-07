package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface dhd {
    @Update
    int b(List<DBOneTimeSport> list);

    @Query("select MAX(modified_time) from DBOneTimeSport where ssoid = :ssoid and device_category != 'THIRD'")
    long c(String str);

    @Query("delete from DBOneTimeSport where ssoid = :ssoid")
    int d(String str);

    @Query("select _id, client_data_id, device_unique_id, device_category, start_time, end_time, sport_mode, app_source, data, meta_data, data_version, display, sync_status, updated, included_rhr, modified_time from DBOneTimeSport where ssoid = :ssoid and end_time > 0 and (sync_status = 0 or updated > 0) and start_time between :startTime and :endTime order by case when :sortOrder = 1 then start_time end desc, case when :sortOrder = 0 then start_time end asc limit :count")
    List<DBOneTimeSport> e(long j, long j2, int i, int i2, String str);

    @Query("select * from DBOneTimeSport where ssoid = :ssoid and client_data_id = :dataId")
    DBOneTimeSport g(String str, String str2);

    @Query("select * from DBOneTimeSport where ssoid = :ssoid and ((start_time between :startTime and :endTime) and (end_time between :startTime and :endTime)) and display != 2 and sport_mode in (:sportModes)")
    List<DBOneTimeSport> h(String str, long j, long j2, List<Integer> list);

    @Query("select _id, client_data_id, ssoid, device_unique_id, device_category, start_time, end_time, sport_mode, app_source, data_version, meta_data, display, sync_status, timezone, modified_time, updated, included_rhr from DBOneTimeSport where ssoid = :ssoid and start_time between :startTime and :endTime and display != 2 order by start_time desc limit :count")
    List<DBOneTimeSport> i(long j, long j2, int i, String str);

    @Query("select * from DBOneTimeSport where ssoid = :ssoid and start_time between :startTime and :endTime order by start_time desc limit :count")
    List<DBOneTimeSport> j(long j, long j2, int i, String str);

    @Query("select * from DBOneTimeSport where ssoid = :ssoid and start_time between :startTime and :endTime and display != 2 order by start_time desc")
    List<DBOneTimeSport> k(String str, long j, long j2);

    @Query("select * from DBOneTimeSport where ssoid = :ssoid and start_time = :startTime and end_time = :endTime and sport_mode = :sportMode and display != 2")
    List<DBOneTimeSport> l(String str, long j, long j2, int i);

    @Query("select * from DBOneTimeSport where ssoid = :ssoid and start_time between :startTime and :endTime and display != 2 order by case when :sortOrder = 1 then start_time end desc,case when :sortOrder = 0 then start_time end asc limit :limitCount")
    List<DBOneTimeSport> m(long j, long j2, int i, int i2, String str);

    @Query("select * from DBOneTimeSport where _id in (:ids)")
    List<DBOneTimeSport> n(List<Long> list);

    @Query("select * from DBOneTimeSport where ssoid = :ssoid and ((start_time <= :startTime) and (end_time >= :endTime)) and display != 2 and sport_mode in (:sportModes)")
    List<DBOneTimeSport> o(String str, long j, long j2, List<Integer> list);

    @RawQuery
    List<DBOneTimeSport> p(SupportSQLiteQuery supportSQLiteQuery);

    @Query("select * from DBOneTimeSport where ssoid = :ssoid and device_unique_id = :deviceId and start_time = :startTime and end_time = :endTime and sport_mode in (:sportModes)")
    List<DBOneTimeSport> q(String str, String str2, long j, long j2, List<Integer> list);

    @Update
    int r(DBOneTimeSport dBOneTimeSport);

    @Query("select * from DBOneTimeSport where ssoid = :ssoid and start_time >= :startTime and end_time <= :endTime")
    List<DBOneTimeSport> s(String str, long j, long j2);

    @Query("select _id, ssoid, device_unique_id, start_time, end_time, sport_mode, app_source, meta_data, data_version, display, sync_status, timezone, modified_time, updated, included_rhr from DBOneTimeSport where ssoid = :ssoid and start_time between :startTime and :endTime and display = 1 and sport_mode = :sportMode order by start_time desc")
    List<DBOneTimeSport> t(String str, long j, long j2, int i);

    @Query("select * from DBOneTimeSport where ssoid = :ssoid and start_time = :startTime and end_time = :endTime and sport_mode = :sportMode")
    List<DBOneTimeSport> u(String str, long j, long j2, int i);

    @Query("select * from DBOneTimeSport where ssoid = :ssoid and start_time between :startTime and :endTime and sport_mode in (:sportModes) and display != 2 order by start_time asc")
    List<DBOneTimeSport> v(String str, long j, long j2, List<Integer> list);

    @RawQuery
    List<DBOneTimeSport> w(SupportSQLiteQuery supportSQLiteQuery);

    @Query("select * from DBOneTimeSport where ssoid = :ssoid and sport_mode in (:sportModes) and device_category in (:deviceCategory) order by start_time desc limit :count")
    DBOneTimeSport x(String str, List<Integer> list, List<String> list2, int i);

    @Query("select * from DBOneTimeSport where client_data_id = :clientDataId")
    List<DBOneTimeSport> y(String str);

    @Insert(onConflict = 1)
    Long z(DBOneTimeSport dBOneTimeSport);
}
