package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.DBSpo2Warning;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface mxj {
    @Insert(onConflict = 1)
    List<Long> a(List<DBSpo2Warning> list);

    @Update
    int b(List<DBSpo2Warning> list);

    @Query("select MAX(modified_timestamp) from DBSpo2Warning where ssoid = :ssoid")
    long c(String str);

    @Query("delete from DBSpo2Warning where ssoid = :ssoid")
    int d(String str);

    @Query("select * from DBSpo2Warning where ssoid = :ssoid and (sync_status = 0 or updated = 1) and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :limitCount")
    List<DBSpo2Warning> e(long j, long j2, int i, int i2, String str);

    @Query("select * from DBSpo2Warning where ssoid = :ssoid and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :limit")
    List<DBSpo2Warning> f(long j, long j2, int i, int i2, String str);

    @Query("delete from DBSpo2Warning where ssoid = :ssoid")
    int g(String str);

    @Query("select * from DBSpo2Warning where ssoid = :ssoid and start_timestamp between :startTime and :endTime order by :sortOrder")
    List<DBSpo2Warning> h(String str, long j, long j2, String str2);

    @Query("select * from DBSpo2Warning where ssoid = :ssoid and start_timestamp between :startTime and :endTime order by start_timestamp desc limit :count")
    List<DBSpo2Warning> i(long j, long j2, int i, String str);

    @Query("select count(start_timestamp) from DBSpo2Warning where ssoid = :ssoid and start_timestamp between :startTime and :endTime")
    long j(long j, long j2, String str);
}
