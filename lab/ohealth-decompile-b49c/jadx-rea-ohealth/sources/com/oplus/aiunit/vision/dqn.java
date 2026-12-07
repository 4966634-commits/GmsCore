package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBTrackMetadata;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface dqn {
    @Insert(onConflict = 1)
    List<Long> a(List<DBTrackMetadata> list);

    @RawQuery
    List<DBTrackMetadata> b(SupportSQLiteQuery supportSQLiteQuery);

    @Query("delete from DBTrackMetadata where ssoid = :ssoid and start_timestamp = :startTimestamp and end_timestamp = :endTimestamp and sport_mode = :sportMode")
    void c(String str, long j, long j2, int i);

    @Query("delete from DBTrackMetadata where ssoid = :ssoid")
    int d(String str);

    @Delete
    int e(DBTrackMetadata dBTrackMetadata);

    @Query("select * from DBTrackMetadata where ssoid = :ssoid and start_timestamp >= :startTime and end_timestamp <= :endTime order by start_timestamp desc")
    List<DBTrackMetadata> f(String str, long j, long j2);

    @Query("select * from DBTrackMetadata where ssoid = :ssoid and client_data_id = :dataId")
    DBTrackMetadata g(String str, String str2);

    @Query("select * from DBTrackMetadata where ssoid = :ssoid and end_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then end_timestamp end desc, case when :sortOrder = 0 then end_timestamp end asc")
    List<DBTrackMetadata> h(long j, long j2, int i, String str);

    @Query("delete from DBTrackMetadata where ssoid = :ssoid and device_unique_id = :deviceUniqueId and start_timestamp = :startTimestamp and end_timestamp = :endTimestamp and sport_mode = :sportMode")
    void i(String str, String str2, long j, long j2, int i);

    @Query("select * from DBTrackMetadata where ssoid = :ssoid and start_timestamp between :startTime and :endTime order by start_timestamp desc")
    List<DBTrackMetadata> k(String str, long j, long j2);
}
