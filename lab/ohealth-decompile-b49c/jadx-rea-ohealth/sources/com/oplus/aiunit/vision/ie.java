package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.oplus.accountsdk.open.core.storage.table.AcOpenDeviceInfo;

@Dao
/* loaded from: classes11.dex */
public interface ie {
    @Insert(onConflict = 1)
    void a(AcOpenDeviceInfo acOpenDeviceInfo);

    @Query("SELECT * FROM ac_open_device_info_tb WHERE packageName = :pkg")
    AcOpenDeviceInfo b(String str);
}
