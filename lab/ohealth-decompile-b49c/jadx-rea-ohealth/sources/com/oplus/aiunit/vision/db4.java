package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Upsert;
import java.util.List;

@Dao
/* loaded from: classes2.dex */
public interface db4 {
    @Query("DELETE FROM creationrecord WHERE mac_address = :macAddress")
    void delete(String str);

    @Query("DELETE FROM creationrecord WHERE mac_address = :macAddress AND packageName = :packageName")
    void delete(String str, String str2);

    @Delete
    int j(List<dc4> list);

    @Query("SELECT position FROM creationrecord order by position limit 1")
    int k();

    @Query("SELECT * FROM creationrecord WHERE type = :type AND mac_address=:macAddress AND unique_flag=:uniqueFlag AND isDelete = 0 limit 1")
    dc4 l(int i, String str, String str2);

    @Update
    int m(dc4 dc4Var);

    @Query("SELECT * FROM creationrecord WHERE mac_address = :macAddress AND isLinkageTemplate = 1 ORDER BY position DESC")
    List<dc4> n(String str);

    @Insert(onConflict = 1)
    void o(dc4 dc4Var);

    @Delete
    int p(dc4 dc4Var);

    @Query("SELECT * FROM creationrecord WHERE type = :type AND mac_address=:macAddress order by position")
    List<dc4> q(int i, String str);

    @Upsert
    void r(dc4 dc4Var);

    @Query("SELECT * FROM creationrecord WHERE  mac_address=:macAddress AND packageName=:packageName limit 1")
    dc4 s(String str, String str2);

    @Query("SELECT COUNT(position) FROM creationrecord WHERE type = :type AND mac_address = :macAddress")
    int t(int i, String str);

    @Query("SELECT COUNT(position) FROM creationrecord WHERE  mac_address = :macAddress")
    int u(String str);

    @Query("SELECT * FROM creationrecord WHERE type = :type AND mac_address=:macAddress AND unique_flag=:uniqueFlag limit 1")
    dc4 v(int i, String str, String str2);

    @Query("SELECT * FROM creationrecord WHERE type = :type AND mac_address=:macAddress AND isDelete = 0 order by position")
    List<dc4> w(int i, String str);

    @Query("SELECT COUNT(position) FROM creationrecord WHERE type = :type AND mac_address = :macAddress AND isDelete = 0")
    int x(int i, String str);

    @Query("SELECT COUNT(*) FROM creationrecord WHERE mac_address = :macAddress AND isLinkageTemplate = 1")
    int y(String str);
}
