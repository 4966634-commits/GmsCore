package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Method;

/* loaded from: classes3.dex */
final class zzjdn extends zzjdp {
    final /* synthetic */ Method zza;

    public zzjdn(Method method) {
        this.zza = method;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjdp
    public final Object zza(Class cls) throws Exception {
        zzjdp.zzb(cls);
        return this.zza.invoke(null, cls, Object.class);
    }
}
