package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.heytap.databaseengineservice.db.table.DBDeviceInfo;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface bw5 {
    @Query("select * from DBDeviceInfo where device_unique_id in (:list) or mac in (:list)")
    List<DBDeviceInfo> c(List<String> list);

    @Insert(onConflict = 1)
    Long d(DBDeviceInfo dBDeviceInfo);
}
