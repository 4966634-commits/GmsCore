package com.google.android.libraries.wear.companion.watchfaces.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import kotlin.coroutines.Continuation;

@Dao
/* loaded from: classes4.dex */
public interface zza {
    @Insert(onConflict = 1)
    Object zza(zzn zznVar, Continuation continuation);

    @Query("SELECT * from StyleSchemaEntity WHERE component_name=:componentName")
    Object zzb(String str, Continuation continuation);

    @Query("SELECT * from StyleSchemaEntity WHERE component_name=:componentName and digest_hash=:digestHash")
    Object zzc(String str, String str2, Continuation continuation);

    @Query("SELECT EXISTS(SELECT * FROM StyleSchemaEntity WHERE component_name=:componentName)")
    Object zzd(String str, Continuation continuation);

    @Query("SELECT EXISTS(SELECT * FROM StyleSchemaEntity WHERE component_name=:componentName and digest_hash=:digestHash)")
    Object zze(String str, String str2, Continuation continuation);

    @Query("SELECT EXISTS (SELECT 1 FROM StyleSchemaEntity)")
    Object zzf(Continuation continuation);

    @Query("DELETE from StyleSchemaEntity WHERE component_name=:componentName")
    Object zzg(String str, Continuation continuation);

    @Query("DELETE FROM StyleSchemaEntity")
    Object zzh(Continuation continuation);
}
