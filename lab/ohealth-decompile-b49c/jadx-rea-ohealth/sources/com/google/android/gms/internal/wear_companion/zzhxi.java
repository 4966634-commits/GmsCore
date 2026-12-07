package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public interface zzhxi extends WatchApi {
    @Override // com.google.android.libraries.wear.companion.watch.WatchApi
    ValueStream<Result<List<zzhxk>, WatchApi.PairedWatchesError>> getPairedWatches();

    Object zzb(Continuation continuation);

    @Deprecated(message = "Find by BluetoothAddress instead", replaceWith = @ReplaceWith(expression = "findWatchByBluetoothAddress(BluetoothAddress.checkAddress(address), logErrors)", imports = {}))
    zzhxk zzd(String str, boolean z);

    SingleValueStream zzf(zzhxk zzhxkVar, boolean z, boolean z2, boolean z3);

    zzhxk zzh(zzbyb zzbybVar, boolean z);
}
