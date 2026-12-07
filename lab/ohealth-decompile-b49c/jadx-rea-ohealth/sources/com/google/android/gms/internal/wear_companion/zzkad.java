package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzkad implements InvocationHandler {
    final /* synthetic */ Class zza;
    final /* synthetic */ zzkaf zzb;
    private final zzjzx zzc;
    private final Object[] zzd;

    public zzkad(zzkaf zzkafVar, Class cls) {
        this.zza = cls;
        Objects.requireNonNull(zzkafVar);
        this.zzb = zzkafVar;
        this.zzc = zzjzx.zzb();
        this.zzd = new Object[0];
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr);
        }
        if (objArr == null) {
            objArr = this.zzd;
        }
        return method.isDefault() ? this.zzc.zzc(method, this.zza, obj, objArr) : this.zzb.zzb(method).zzb(objArr);
    }
}
