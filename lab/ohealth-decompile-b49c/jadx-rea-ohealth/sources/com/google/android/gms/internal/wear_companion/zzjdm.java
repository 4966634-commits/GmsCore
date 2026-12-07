package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Method;

/* loaded from: classes3.dex */
final class zzjdm extends zzjdp {
    final /* synthetic */ Method zza;
    final /* synthetic */ int zzb;

    public zzjdm(Method method, int i) {
        this.zza = method;
        this.zzb = i;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjdp
    public final Object zza(Class cls) throws Exception {
        zzjdp.zzb(cls);
        return this.zza.invoke(null, cls, Integer.valueOf(this.zzb));
    }
}
