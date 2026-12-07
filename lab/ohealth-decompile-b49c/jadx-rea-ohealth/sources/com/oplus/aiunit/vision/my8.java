package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.DBHealthOriginData;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface my8 {
    @Update
    int a(DBHealthOriginData dBHealthOriginData);

    @Update
    int b(List<DBHealthOriginData> list);

    @Query("select * from DBHealthOriginData where ssoid = :ssoid and start_time = :startTime and end_time = :endTime and device_unique_id = :deviceId and data_type = :dataType")
    List<DBHealthOriginData> c(String str, long j, long j2, String str2, int i);

    @Query("delete from DBHealthOriginData where ssoid = :ssoid")
    int d(String str);

    @Query("select _id, client_data_id, device_unique_id, device_category, start_time, end_time, data_type, data, metadata, version, del, sync_status, modified_timestamp from DBHealthOriginData where ssoid = :ssoid and sync_status = 0 and end_time > start_time and start_time between :startTime and :endTime order by case when :sortOrder = 1 then start_time end desc, case when :sortOrder = 0 then start_time end asc limit :limitCount")
    List<DBHealthOriginData> e(long j, long j2, int i, int i2, String str);

    @Query("select * from DBHealthOriginData where ssoid = :ssoid and ((start_time between :startTime and :endTime) or (end_time between :startTime and :endTime)) and data_type = :dataType order by start_time asc")
    List<DBHealthOriginData> f(String str, long j, long j2, int i);

    @Insert(onConflict = 1)
    Long g(DBHealthOriginData dBHealthOriginData);

    @Query("select MAX(modified_timestamp) from DBHealthOriginData where ssoid = :ssoid and modified_timestamp between :startOfToday and :currentTime")
    long h(String str, long j, long j2);

    @Query("select * from DBHealthOriginData where ssoid = :ssoid and start_time between :startTime and :endTime  order by start_time desc limit :count")
    List<DBHealthOriginData> i(long j, long j2, int i, String str);

    @Query("select * from DBHealthOriginData where ssoid = :ssoid and ((start_time between :startTime and :endTime) or (end_time between :startTime and :endTime)) and device_unique_id = :deviceId and data_type = :dataType order by start_time asc")
    List<DBHealthOriginData> j(String str, long j, long j2, String str2, int i);
}
