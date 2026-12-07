package com.google.android.gms.internal.wear_companion;

import androidx.annotation.WorkerThread;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import com.google.android.gms.wearable.DataMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public interface zzbjd {
    zzbjb zza(DataItem dataItem);

    @WorkerThread
    Object zzb(String str, Continuation continuation);

    @WorkerThread
    Object zzc(String str, String str2, Continuation continuation);

    @WorkerThread
    Object zzd(String str, Continuation continuation);

    @WorkerThread
    Object zze(String str, Continuation continuation);

    @WorkerThread
    Object zzf(String str, String str2, Continuation continuation);

    @WorkerThread
    Object zzg(String str, Continuation continuation);

    DataMap zzh(DataItem dataItem);

    Object zzi(Asset asset, Continuation continuation);

    Object zzj(DataItemAsset dataItemAsset, Continuation continuation);
}
