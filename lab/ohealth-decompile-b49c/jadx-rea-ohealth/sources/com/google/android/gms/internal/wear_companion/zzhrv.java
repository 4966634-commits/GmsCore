package com.google.android.gms.internal.wear_companion;

import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Upsert;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Dao
/* loaded from: classes3.dex */
public interface zzhrv {
    @Upsert(entity = zzhru.class)
    Object zza(zzhrt zzhrtVar, Continuation continuation);

    @Update(entity = zzhru.class)
    Object zzb(zzhrs zzhrsVar, Continuation continuation);

    @Update(entity = zzhru.class)
    Object zzc(zzhrr zzhrrVar, Continuation continuation);

    @Query("SELECT setup_status FROM watch_setup_status where address==:address")
    Object zzd(String str, Continuation continuation);

    @Query("SELECT setup_status FROM watch_setup_status where address==:address")
    Flow zze(String str);

    @Query("SELECT * FROM watch_setup_status where address==:address")
    Flow zzf(String str);

    @Query("DELETE FROM watch_setup_status where address NOT IN (:addresses)")
    Object zzg(List list, Continuation continuation);
}
