package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import java.util.List;

@Dao
/* loaded from: classes11.dex */
public interface jc {
    @Query("SELECT * FROM ac_open_account_token_tb")
    List<AcOpenAccountToken> a();

    @Transaction
    default void b(AcOpenAccountToken acOpenAccountToken) {
        delete();
        c(acOpenAccountToken);
    }

    @Insert(onConflict = 1)
    void c(AcOpenAccountToken acOpenAccountToken);

    @Query("DELETE FROM ac_open_account_token_tb")
    void delete();
}
