package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Method;

/* loaded from: classes3.dex */
final class zzjdl extends zzjdp {
    final /* synthetic */ Method zza;
    final /* synthetic */ Object zzb;

    public zzjdl(Method method, Object obj) {
        this.zza = method;
        this.zzb = obj;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjdp
    public final Object zza(Class cls) throws Exception {
        zzjdp.zzb(cls);
        return this.zza.invoke(this.zzb, cls);
    }
}
