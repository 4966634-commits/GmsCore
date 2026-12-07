package com.google.android.gms.internal.wear_companion;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
final class zzjzc extends zzjyb {
    static final zzjyb zza = new zzjzc();

    @Override // com.google.android.gms.internal.wear_companion.zzjyb
    public final zzjyc<ResponseBody, ?> zza(Type type, Annotation[] annotationArr, zzkaf zzkafVar) {
        if (zzjyb.zze(type) != Optional.class) {
            return null;
        }
        return new zzjzb(zzkafVar.zzd(null, zzjyb.zzd(0, (ParameterizedType) type), annotationArr));
    }
}
