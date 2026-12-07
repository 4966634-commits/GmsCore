package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzjyo {
    private final Method zza;
    private final List zzb;

    public zzjyo(Method method, List list) {
        this.zza = method;
        this.zzb = Collections.unmodifiableList(list);
    }

    public final String toString() {
        Method method = this.zza;
        return String.format("%s.%s() %s", method.getDeclaringClass().getName(), method.getName(), this.zzb);
    }

    public final Method zza() {
        return this.zza;
    }
}
