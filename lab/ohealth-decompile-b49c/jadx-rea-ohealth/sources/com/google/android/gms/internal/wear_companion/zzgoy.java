package com.google.android.gms.internal.wear_companion;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
import kotlin.coroutines.Continuation;

@Dao
/* loaded from: classes3.dex */
public interface zzgoy {
    @Insert(onConflict = 1)
    Object zza(zzgpf zzgpfVar, Continuation continuation);

    @Query("SELECT * FROM connection_type where address==:address")
    Object zzb(String str, Continuation continuation);

    @Query("DELETE FROM connection_type where address NOT IN (:addresses)")
    Object zzc(List list, Continuation continuation);
}
