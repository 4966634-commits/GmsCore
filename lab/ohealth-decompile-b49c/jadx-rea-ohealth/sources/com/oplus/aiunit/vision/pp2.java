package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
/* loaded from: classes2.dex */
public interface pp2 {
    @Insert(onConflict = 1)
    void a(@NonNull List<x65> list);

    @Query("update calls_lite set status = :status where mac_address = :macAddress and status_modify_time = :syncTime")
    int b(String str, int i, long j);

    @Query("delete from calls_lite where mac_address = :macAddress")
    int c(String str);

    @Query("delete from calls_lite where mac_address = :macAddress and status = :status and status_modify_time = :syncTime")
    int d(String str, int i, long j);

    @Query("select * from calls_lite where mac_address =:macAddress order by date DESC")
    List<x65> query(String str);
}
