package com.google.android.gms.internal.wear_companion;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import kotlinx.coroutines.flow.Flow;

@Dao
/* loaded from: classes3.dex */
public interface zzfcn {
    @Insert(onConflict = 1)
    void zza(zzfcm zzfcmVar);

    @Query("SELECT * FROM AppEntry")
    Flow zzb();

    @Query("SELECT * FROM AppEntry WHERE package_name == :packageName AND is_work_profile == :isWorkProfile")
    zzfcm zzc(String str, boolean z);
}
