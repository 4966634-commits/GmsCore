package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.DBAccountInfo;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface em {
    @Update
    int b(List<DBAccountInfo> list);

    @Insert(onConflict = 1)
    Long c(DBAccountInfo dBAccountInfo);

    @Update
    int d(DBAccountInfo dBAccountInfo);

    @Query("select * from DBAccountInfo where ssoid = :ssoid")
    DBAccountInfo query(String str);

    @Query("select * from DBAccountInfo where isLogin = :login")
    List<DBAccountInfo> query(boolean z);
}
