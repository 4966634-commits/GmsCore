package com.google.android.libraries.wear.companion.deviceusagemetrics.listener;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbir;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes4.dex */
public final class zzk extends zzbir {
    final /* synthetic */ DeviceUsageMetricsSyncWorker zza;
    final /* synthetic */ String zzb;

    public zzk(DeviceUsageMetricsSyncWorker deviceUsageMetricsSyncWorker, String str) {
        this.zza = deviceUsageMetricsSyncWorker;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        if (dataEvent.getDataItem().getUri().getPath() == null) {
            String str = DeviceUsageMetricsSyncWorker.zzk;
            if (Log.isLoggable(str, 6)) {
                new StringBuilder(String.valueOf(dataEvent).length() + 25);
                dataEvent.toString();
                Iterator<String> it = StringsKt.chunked("Null path for dataEvent: ".concat(String.valueOf(dataEvent)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
                return;
            }
            return;
        }
        Object objFreeze = dataEvent.getDataItem().freeze();
        Intrinsics.checkNotNullExpressionValue(objFreeze, "freeze(...)");
        DataItem dataItem = (DataItem) objFreeze;
        DeviceUsageMetricsSyncWorker deviceUsageMetricsSyncWorker = this.zza;
        CoroutineDispatcher coroutineDispatcher = deviceUsageMetricsSyncWorker.zzc;
        if (coroutineDispatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
            coroutineDispatcher = null;
        }
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(coroutineDispatcher);
        String str2 = this.zzb;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new zzj(deviceUsageMetricsSyncWorker, str2, dataItem, null), 3, null);
        deviceUsageMetricsSyncWorker.zzk(str2, this);
    }
}
