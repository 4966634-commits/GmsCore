package com.google.android.gms.internal.wear_companion;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
public final class zzkan extends zzjyb {
    private final zzjal zza;

    private zzkan(zzjal zzjalVar) {
        this.zza = zzjalVar;
    }

    public static zzkan zzf(zzjal zzjalVar) {
        return new zzkan(zzjalVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyb
    public final zzjyc<ResponseBody, ?> zza(Type type, Annotation[] annotationArr, zzkaf zzkafVar) {
        zzjal zzjalVar = this.zza;
        return new zzkap(zzjalVar, zzjalVar.zzb(zzjgu.zzc(type)));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyb
    public final zzjyc<?, RequestBody> zzb(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, zzkaf zzkafVar) {
        zzjal zzjalVar = this.zza;
        return new zzkao(zzjalVar, zzjalVar.zzb(zzjgu.zzc(type)));
    }
}
