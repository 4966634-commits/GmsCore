package com.heytap.accessory.base.database;

import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
/* loaded from: classes3.dex */
public interface f {
    @Update
    int a(h hVar);

    @Query("SELECT * FROM Device WHERE hmacTransportAddress = (:hmacTransportAddress)")
    List<h> a(String str);

    @Query("SELECT * FROM Device WHERE hmacTransportAddress = (:hmacTransportAddress) and transportId=(:transportType) and uuidType=(:uuid)")
    List<h> a(String str, int i, int i2);
}
