package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.DBUserGoalInfo;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface g6o {
    @Insert(onConflict = 1)
    List<Long> a(List<DBUserGoalInfo> list);

    @Update
    int b(List<DBUserGoalInfo> list);

    @Query("select * from DBUserGoalInfo where ssoid = :ssoid and type in (:typeList)")
    List<DBUserGoalInfo> d(String str, List<Integer> list);

    @Query("select * from DBUserGoalInfo where ssoid = :ssoid and type = :type")
    DBUserGoalInfo e(String str, int i);

    @Update
    int f(DBUserGoalInfo dBUserGoalInfo);

    @Insert(onConflict = 1)
    Long g(DBUserGoalInfo dBUserGoalInfo);

    @Query("select * from DBUserGoalInfo where ssoid = :ssoid")
    List<DBUserGoalInfo> query(String str);
}
