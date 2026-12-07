package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.snore.DBSensorOsa;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface a1i {
    @Insert(onConflict = 1)
    List<Long> a(List<DBSensorOsa> list);

    @Update
    int b(List<DBSensorOsa> list);

    @Query("select * from DBSensorOsa where ssoid = :ssoid and device_unique_id = :dataClient and data_created_timestamp between :startTime and :endTime and display = :display order by data_created_timestamp asc limit :limit")
    List<DBSensorOsa> c(String str, String str2, long j, long j2, int i, int i2);

    @Query("delete from DBSensorOsa where ssoid = :ssoid")
    int d(String str);

    @Query("select * from DBSensorOsa where ssoid = :ssoid and (sync_status = 0 or updated = 1) and data_created_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc limit :limitCount")
    List<DBSensorOsa> e(long j, long j2, int i, int i2, String str);

    @Query("select * from DBSensorOsa where ssoid = :ssoid and data_created_timestamp >= :startTime and data_created_timestamp <= :endTime order by data_created_timestamp desc")
    List<DBSensorOsa> f(String str, long j, long j2);

    @Query("select * from DBSensorOsa where ssoid = :ssoid and device_unique_id = :dataClient and data_created_timestamp between :startTime and :endTime and display = :display group by data_created_timestamp order by data_created_timestamp asc")
    List<DBSensorOsa> g(String str, String str2, long j, long j2, int i);

    @Query("select MAX(modified_timestamp) from DBSensorOsa where ssoid = :ssoid and modified_timestamp between :startOfToday and :currentTime")
    long h(String str, long j, long j2);

    @Query("select * from DBSensorOsa where ssoid = :ssoid and data_created_timestamp between :startTime and :endTime order by data_created_timestamp desc limit :count")
    List<DBSensorOsa> i(long j, long j2, int i, String str);

    @Query("select * from DBSensorOsa where ssoid = :ssoid and data_created_timestamp between :startTime and :endTime and display = :display group by data_created_timestamp order by data_created_timestamp asc")
    List<DBSensorOsa> j(String str, long j, long j2, int i);

    @Query("select * from DBSensorOsa where ssoid = :ssoid and data_created_timestamp between :startTime and :endTime and display = :display order by data_created_timestamp asc limit :limit")
    List<DBSensorOsa> k(String str, long j, long j2, int i, int i2);
}
