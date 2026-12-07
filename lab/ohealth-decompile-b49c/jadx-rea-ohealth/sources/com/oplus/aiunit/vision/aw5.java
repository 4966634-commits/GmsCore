package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
/* loaded from: classes12.dex */
public interface aw5 {
    @Query("SELECT * FROM device_info")
    List<sx5> b();

    @Insert(onConflict = 1)
    long c(sx5 sx5Var);

    @Query("SELECT * FROM device_info WHERE NODE_ID=:nodeId")
    sx5 d(String str);

    @Query("DELETE FROM device_info WHERE NODE_ID=:nodeId")
    int delete(String str);
}
