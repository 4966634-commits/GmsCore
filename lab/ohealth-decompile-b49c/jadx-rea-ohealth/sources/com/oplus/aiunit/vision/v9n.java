package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.fitness.DBThirdPartFitCourse;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface v9n {
    @Update
    int a(DBThirdPartFitCourse dBThirdPartFitCourse);

    @Update
    int b(List<DBThirdPartFitCourse> list);

    @Query("select MAX(modified_timestamp) from DBThirdPartFitCourse where ssoid = :ssoid")
    long c(String str);

    @Insert(onConflict = 1)
    long d(DBThirdPartFitCourse dBThirdPartFitCourse);

    @Query("select * from DBThirdPartFitCourse where ssoid = :ssoid and course_id = :courseId")
    DBThirdPartFitCourse e(String str, String str2);

    @Query("select * from DBThirdPartFitCourse where ssoid = :ssoid and sport_mode = :sportMod and deleted != 1")
    List<DBThirdPartFitCourse> f(String str, int i);

    @Query("select * from DBThirdPartFitCourse where ssoid = :ssoid and sync_status = 0")
    List<DBThirdPartFitCourse> h(String str);
}
