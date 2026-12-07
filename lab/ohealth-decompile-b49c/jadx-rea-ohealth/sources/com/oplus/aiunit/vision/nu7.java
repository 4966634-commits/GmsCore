package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.fitness.DBFitPlan;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface nu7 {
    @Update
    int a(DBFitPlan dBFitPlan);

    @Update
    int b(List<DBFitPlan> list);

    @Query("select MAX(modified_time) from DBFitPlan where ssoid = :ssoid")
    long c(String str);

    @Insert(onConflict = 1)
    long d(DBFitPlan dBFitPlan);

    @Query("select * from DBFitPlan where ssoid = :ssoid and plan_id = :planId")
    DBFitPlan e(String str, String str2);

    @Query("select * from DBFitPlan where ssoid = :ssoid and train_type = :trainType order by join_time desc")
    List<DBFitPlan> f(String str, int i);

    @Query("select * from DBFitPlan where ssoid = :ssoid and sync_status = 0 and total_calorie != 0 and _id > :startId order by case when :sortOrder = 1 then _id end desc, case when :sortOrder = 0 then _id end asc limit :limitCount")
    List<DBFitPlan> g(long j, int i, int i2, String str);
}
