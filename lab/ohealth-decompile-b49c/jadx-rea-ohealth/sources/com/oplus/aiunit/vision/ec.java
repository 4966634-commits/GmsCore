package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountInfo;
import java.util.List;

@Dao
/* loaded from: classes11.dex */
public interface ec {
    @Transaction
    default void a(AcOpenAccountInfo acOpenAccountInfo) {
        delete();
        b(acOpenAccountInfo);
    }

    @Insert(onConflict = 1)
    void b(AcOpenAccountInfo acOpenAccountInfo);

    @Query("SELECT * FROM ac_open_account_info_tb")
    List<AcOpenAccountInfo> c();

    @Query("DELETE FROM ac_open_account_info_tb")
    void delete();
}
