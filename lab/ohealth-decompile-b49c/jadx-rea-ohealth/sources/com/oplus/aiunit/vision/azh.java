package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
/* loaded from: classes2.dex */
public interface azh {
    @Insert(onConflict = 1)
    void a(List<bn4> list);

    @Query("select * from selectcontact_lite where mac_address =:macAddress order by sort ASC")
    List<bn4> query(String str);

    @Update
    int v(List<bn4> list);

    @Query("delete from selectcontact_lite where mac_address = :macAddress and contact_id in (:id)")
    int w(String str, Long[] lArr);

    @Query("delete from selectcontact_lite where mac_address = :macAddress")
    int x(String str);
}
