package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Dao
/* loaded from: classes4.dex */
public interface v1s {
    @Insert(onConflict = 1)
    Object a(ihq ihqVar, Continuation continuation);

    @Insert(onConflict = 1)
    Object b(trq trqVar, Continuation continuation);

    @Query("SELECT `value` FROM bool_setting WHERE `path` = :path")
    Object zza(String str, Continuation continuation);

    @Query("SELECT `value` FROM bool_setting WHERE `path` = :path")
    Flow zzb(String str);

    @Query("SELECT `value` FROM int_setting WHERE `path` = :path")
    Object zzc(String str, Continuation continuation);

    @Query("SELECT `value` FROM int_setting WHERE `path` = :path")
    Flow zzd(String str);
}
