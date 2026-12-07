package com.google.android.libraries.wear.protogen.manager;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes4.dex */
public interface a {
    SingleValueStream zza(SharedSetting sharedSetting, Object obj);

    SingleValueStream zzb(SharedSetting sharedSetting);

    ValueStream zzc(SharedSetting sharedSetting);

    SingleValueStream zzd(WatchSpecificSetting watchSpecificSetting, String str, Object obj);

    SingleValueStream zze(WatchSpecificSetting watchSpecificSetting, String str);

    ValueStream zzf(WatchSpecificSetting watchSpecificSetting, String str);

    void zzg(ValueStream valueStream);

    default Flow zzh(ValueStream valueStream) {
        Intrinsics.checkNotNullParameter(valueStream, "<this>");
        return FlowKt.callbackFlow(new zzc(valueStream, this, null));
    }
}
