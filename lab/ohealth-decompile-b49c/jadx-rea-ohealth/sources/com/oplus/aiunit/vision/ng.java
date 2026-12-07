package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.oplus.accountsdk.open.core.storage.table.AcOpenSQLKeyValue;

@Dao
/* loaded from: classes11.dex */
public interface ng {
    @Insert(onConflict = 1)
    void a(AcOpenSQLKeyValue acOpenSQLKeyValue);

    @Query("SELECT * FROM ac_open_sql_config_tb WHERE sqlKey = :key")
    AcOpenSQLKeyValue b(String str);

    @Query("DELETE FROM ac_open_sql_config_tb WHERE sqlKey = :key")
    int delete(String str);
}
