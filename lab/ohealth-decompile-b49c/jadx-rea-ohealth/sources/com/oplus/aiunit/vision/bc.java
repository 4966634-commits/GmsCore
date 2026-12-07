package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Query;
import com.oplus.accountsdk.open.core.storage.table.AcOldSecondaryTokenInfo;
import java.util.List;

@Dao
/* loaded from: classes11.dex */
public interface bc {
    @Query("SELECT * FROM secondary_token_tb")
    List<AcOldSecondaryTokenInfo> a();
}
