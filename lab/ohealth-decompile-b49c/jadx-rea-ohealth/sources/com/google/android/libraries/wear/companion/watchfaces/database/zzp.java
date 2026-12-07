package com.google.android.libraries.wear.companion.watchfaces.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import kotlin.coroutines.Continuation;

@Dao
/* loaded from: classes4.dex */
public interface zzp {
    @Insert(onConflict = 1)
    Object zza(zzo zzoVar, Continuation continuation);

    @Query("SELECT * from WatchFacePhotosMetadata WHERE node_id=:nodeId")
    Object zzb(String str, Continuation continuation);

    @Query("SELECT * from WatchFacePhotosMetadata WHERE node_id=:nodeId and favorite_id=:favoriteId")
    Object zzc(String str, int i, Continuation continuation);

    @Query("SELECT EXISTS(SELECT * FROM WatchFacePhotosMetadata WHERE node_id=:nodeId and favorite_id=:favoriteId and photo_id=:photoId)")
    Object zzd(String str, int i, String str2, Continuation continuation);

    @Query("DELETE from WatchFacePhotosMetadata WHERE node_id=:nodeId and favorite_id=:favoriteId and photo_id=:photoId")
    Object zze(String str, int i, String str2, Continuation continuation);

    @Query("DELETE from WatchFacePhotosMetadata WHERE node_id=:nodeId")
    Object zzf(String str, Continuation continuation);

    @Query("DELETE from WatchFacePhotosMetadata WHERE node_id=:nodeId and favorite_id=:favoriteId")
    Object zzg(String str, int i, Continuation continuation);
}
