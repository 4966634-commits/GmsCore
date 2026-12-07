package com.google.android.gms.internal.wear_companion;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import kotlin.coroutines.Continuation;

@Dao
/* loaded from: classes3.dex */
public interface zzdco {
    @Insert(onConflict = 1)
    Object zza(zzdcn zzdcnVar, Continuation continuation);

    @Query("DELETE FROM EsimProfileCache Where peer_id == :peerId")
    Object zzb(String str, Continuation continuation);

    @Query("SELECT * FROM EsimProfileCache Where peer_id == :peerId")
    Object zzc(String str, Continuation continuation);

    @Query("DELETE FROM EsimProfileCache WHERE iccid == :iccid")
    Object zzd(String str, Continuation continuation);

    @Query("UPDATE EsimProfileCache SET enabled = 1 WHERE iccid == :iccid")
    Object zze(String str, Continuation continuation);

    @Query("UPDATE EsimProfileCache SET enabled = 0 Where peer_id == :peerId")
    Object zzf(String str, Continuation continuation);
}
