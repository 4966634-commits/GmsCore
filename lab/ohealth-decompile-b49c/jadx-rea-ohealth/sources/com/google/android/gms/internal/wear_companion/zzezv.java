package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzezv {
    private final Map zza;

    public zzezv() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.zza = mapSynchronizedMap;
    }

    public final void zza(zzfbl newParsedNotification) {
        Intrinsics.checkNotNullParameter(newParsedNotification, "newParsedNotification");
        this.zza.put(newParsedNotification.getKey(), zzezu.zza.zza(newParsedNotification));
    }

    public final zzezu zzb(String notificationKey) {
        Intrinsics.checkNotNullParameter(notificationKey, "notificationKey");
        return (zzezu) this.zza.get(notificationKey);
    }

    public final void zzc(String notificationKey) {
        Intrinsics.checkNotNullParameter(notificationKey, "notificationKey");
        this.zza.remove(notificationKey);
    }
}
