package com.google.android.gms.internal.wear_companion;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
final class zzjyi extends zzjxs {
    private final Executor zza;

    public zzjyi(Executor executor) {
        this.zza = executor;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxs
    public final zzjxt zza(Type type, Annotation[] annotationArr, zzkaf zzkafVar) {
        if (zzkam.zzd(type) != zzjxr.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new zzjyd(this, zzkam.zzm(0, (ParameterizedType) type), zzkam.zzk(annotationArr, zzkah.class) ? null : this.zza);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
