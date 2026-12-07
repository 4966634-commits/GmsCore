package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreFeature;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface plj {
    @Insert(onConflict = 1)
    List<Long> a(List<DBSnoreFeature> list);

    @Update
    int b(List<DBSnoreFeature> list);

    @Query("delete from DBSnoreFeature where ssoid = :ssoid")
    int d(String str);

    @Query("select '' as ssoid, device_unique_id, record_start_timestamp, record_end_timestamp, snore_start_timestamp, snore_end_timestamp, features, display, sync_status, updated, modified_timestamp from DBSnoreFeature where ssoid = :ssoid and (sync_status = 0 or updated = 1) and snore_start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then snore_start_timestamp end desc, case when :sortOrder = 0 then snore_start_timestamp end asc limit :limitCount")
    List<DBSnoreFeature> e(long j, long j2, int i, int i2, String str);

    @Query("select MAX(modified_timestamp) from DBSnoreFeature where ssoid = :ssoid and modified_timestamp between :startOfToday and :currentTime")
    long h(String str, long j, long j2);

    @Query("select * from DBSnoreFeature where ssoid = :ssoid and snore_start_timestamp between :startTime and :endTime order by snore_start_timestamp desc limit :count")
    List<DBSnoreFeature> i(long j, long j2, int i, String str);

    @Query("select * from DBSnoreFeature where ssoid = :ssoid and snore_start_timestamp between :startTime and :endTime and display = :display group by snore_start_timestamp order by snore_start_timestamp asc")
    List<DBSnoreFeature> j(String str, long j, long j2, int i);

    @Query("select * from DBSnoreFeature where ssoid = :ssoid and snore_start_timestamp between :startTime and :endTime and display = :display order by snore_start_timestamp asc limit :limit")
    List<DBSnoreFeature> k(String str, long j, long j2, int i, int i2);
}
