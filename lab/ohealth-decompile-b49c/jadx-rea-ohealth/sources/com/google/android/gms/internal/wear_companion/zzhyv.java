package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataItemAsset;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public interface zzhyv {
    void zza(String str, Function2 function2, Function1 function1);

    void zzb(String str, Function1 function1, Function1 function12);

    void zzc(String str, Function1 function1);

    void zzd(String str, Function1 function1);

    void zze(String str, Function1 function1, Function1 function12);

    void zzf(String str, Function1 function1);

    Object zzg(String str, Continuation continuation);

    Object zzh(Asset asset, Continuation continuation);

    Object zzi(DataItemAsset dataItemAsset, Continuation continuation);

    void zzj(String str);

    void zzk(String str, ComponentName componentName, String str2);

    void zzl(String str, int i);

    void zzm(String str, List list);

    SingleValueStream zzn(String str, int i);

    Object zzo(String str, ComponentName componentName, Continuation continuation);
}
