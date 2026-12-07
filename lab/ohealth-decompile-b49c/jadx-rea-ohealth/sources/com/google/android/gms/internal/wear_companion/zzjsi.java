package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
abstract class zzjsi implements zzjsm {
    private final Map zza;

    public zzjsi(Map map) {
        this.zza = Collections.unmodifiableMap(map);
    }

    public final Map zza() {
        return this.zza;
    }
}
