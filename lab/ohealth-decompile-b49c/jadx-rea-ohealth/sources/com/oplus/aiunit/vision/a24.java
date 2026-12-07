package com.oplus.aiunit.vision;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
/* loaded from: classes2.dex */
public interface a24 {
    @Insert(onConflict = 1)
    void a(List<a75> list);

    @Query("update contact_lite set status = :status where mac_address = :macAddress and status_modify_time = :syncTime")
    int b(String str, int i, long j);

    @Query("delete from contact_lite where mac_address = :macAddress")
    int c(String str);

    @Query("select count(*) = 0 from contact_lite where mac_address =:macAddress and status <> 0")
    LiveData<Boolean> d(String str);

    @Query("delete from contact_lite where mac_address = :macAddress and status = :status and status_modify_time = :syncTime")
    int e(String str, int i, long j);

    @Query("select * from contact_lite where mac_address =:macAddress and contact_id=:contactId")
    a75 f(String str, long j);

    @Query("select * from contact_lite where mac_address =:macAddress order by contact_id asc")
    List<a75> query(String str);
}
