package com.oplus.aiunit.vision;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
/* loaded from: classes2.dex */
public interface jmc {
    @Insert(onConflict = 1)
    void a(List<wmc> list);

    @Query("SELECT * FROM music_record WHERE mac_address = :macAddress ORDER BY `index` ASC")
    LiveData<List<wmc>> b(String str);

    @Delete
    void c(wmc wmcVar);

    @Query("DELETE from music_record WHERE mac_address = :macAddress")
    void e(String str);

    @Query("SELECT * FROM music_record WHERE mac_address = :macAddress ORDER BY `index` ASC")
    List<wmc> query(String str);
}
