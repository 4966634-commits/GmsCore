package com.google.android.libraries.wear.companion.deviceusagemetrics.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import kotlin.coroutines.Continuation;

@Dao
/* loaded from: classes4.dex */
public interface zza {
    @Insert(onConflict = 1)
    Object zza(zzn zznVar, Continuation continuation);

    @Insert(onConflict = 1)
    Object zzb(zzo zzoVar, Continuation continuation);

    @Query("SELECT * FROM DeviceUsageMetricsMetadata WHERE node_id = :nodeId and type = :type")
    Object zzc(String str, String str2, Continuation continuation);

    @Query("SELECT * FROM OnOffBodyMetricsEntry WHERE node_id = :nodeId and bucket_start_timestamp >= :firstBucketStartTime and bucket_start_timestamp <=  :lastBucketStartTime")
    Object zzd(String str, long j, long j2, Continuation continuation);

    @Query("SELECT EXISTS(SELECT * FROM OnOffBodyMetricsEntry WHERE node_id = :nodeId and  bucket_start_timestamp = :bucketStartTime)")
    Object zze(String str, long j, Continuation continuation);

    @Query("UPDATE OnOffBodyMetricsEntry SET on_duration = on_duration + :newOnDuration WHERE node_id = :nodeId and bucket_start_timestamp = :bucketStartTime")
    Object zzf(String str, long j, int i, Continuation continuation);

    @Query("DELETE from OnOffBodyMetricsEntry WHERE bucket_start_timestamp <= :timestamp")
    Object zzg(long j, Continuation continuation);
}
