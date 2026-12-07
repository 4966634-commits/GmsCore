package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Query;
import com.heytap.databaseengineservice.db.table.DBUserBoundDevice;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface u5o {
    @Query("update DBUserBoundDevice set ssoid = :notLoginSsoid where ssoid != :notLoginSsoid")
    int a(String str);

    @Query("delete from DBUserBoundDevice where ssoid = :ssoid and device_unique_id = :deviceUniqueId")
    int b(String str, String str2);

    @Query("select * from DBUserBoundDevice where ssoid = :ssoid")
    List<DBUserBoundDevice> query(String str);
}
