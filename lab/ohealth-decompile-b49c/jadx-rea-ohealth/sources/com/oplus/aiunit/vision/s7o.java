package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.DBUserPreference;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface s7o {
    @Insert(onConflict = 1)
    List<Long> a(List<DBUserPreference> list);

    @Update
    int b(List<DBUserPreference> list);

    @Update
    int c(DBUserPreference dBUserPreference);

    @Insert(onConflict = 1)
    Long d(DBUserPreference dBUserPreference);

    @Query("select * from DBUserPreference where ssoid = :ssoid and module = :module")
    List<DBUserPreference> e(String str, String str2);

    @Query("select * from DBUserPreference where ssoid = :ssoid and preference_key = :key order by modified_time desc limit 1")
    DBUserPreference f(String str, String str2);
}
