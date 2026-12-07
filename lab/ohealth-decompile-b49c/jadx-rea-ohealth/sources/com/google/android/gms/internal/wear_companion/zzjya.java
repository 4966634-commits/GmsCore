package com.google.android.gms.internal.wear_companion;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

/* loaded from: classes3.dex */
final class zzjya extends zzjxs {
    static final zzjxs zza = new zzjya();

    @Override // com.google.android.gms.internal.wear_companion.zzjxs
    public final zzjxt zza(Type type, Annotation[] annotationArr, zzkaf zzkafVar) {
        if (zzkam.zzd(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeZzm = zzkam.zzm(0, (ParameterizedType) type);
        if (zzkam.zzd(typeZzm) != zzkac.class) {
            return new zzjxw(typeZzm);
        }
        if (typeZzm instanceof ParameterizedType) {
            return new zzjxz(zzkam.zzm(0, (ParameterizedType) typeZzm));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
