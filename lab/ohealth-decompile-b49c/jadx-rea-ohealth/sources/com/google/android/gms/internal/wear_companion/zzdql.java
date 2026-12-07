package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdql {
    private final zzbpg zza = new zzbpg(null);
    private final Map zzb = new LinkedHashMap();

    public final ValueStream zza() {
        return this.zza.zzc();
    }

    public final void zzb(String peerId, EsimDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Map map = this.zzb;
        map.put(peerId, deviceInfo);
        this.zza.zzb(map);
    }
}
