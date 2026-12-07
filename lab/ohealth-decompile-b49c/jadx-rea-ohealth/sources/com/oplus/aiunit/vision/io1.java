package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
/* loaded from: classes2.dex */
public interface io1 {
    @Insert(onConflict = 1)
    void a(@NonNull List<w65> list);

    @Query("update blocked_lite set status = :status where mac_address = :macAddress and status_modify_time = :syncTime")
    int b(String str, int i, long j);

    @Query("delete from blocked_lite where mac_address = :macAddress")
    int c(String str);

    @Query("delete from blocked_lite where mac_address = :macAddress and status = :status and status_modify_time = :syncTime")
    int d(String str, int i, long j);

    @Query("select * from blocked_lite where mac_address =:macAddress order by blocked_id ASC")
    List<w65> query(String str);
}
