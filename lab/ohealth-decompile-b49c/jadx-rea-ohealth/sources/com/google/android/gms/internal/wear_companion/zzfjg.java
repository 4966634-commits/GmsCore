package com.google.android.gms.internal.wear_companion;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
public class zzfjg extends zzjyb {
    private final zzjyb zza;
    private final zzjyb zzb;

    @Retention(RetentionPolicy.RUNTIME)
    public @interface zza {
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface zzb {
    }

    public zzfjg(zzjyb zzjybVar, zzjyb zzjybVar2) {
        this.zza = zzjybVar;
        this.zzb = zzjybVar2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyb
    public zzjyc<ResponseBody, ?> zza(Type type, Annotation[] annotationArr, zzkaf zzkafVar) {
        for (Annotation annotation : annotationArr) {
            if (annotation instanceof zza) {
                return this.zza.zza(type, annotationArr, zzkafVar);
            }
            if (annotation instanceof zzb) {
                return this.zzb.zza(type, annotationArr, zzkafVar);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyb
    public zzjyc<?, RequestBody> zzb(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, zzkaf zzkafVar) {
        for (Annotation annotation : annotationArr) {
            if (annotation instanceof zza) {
                return this.zza.zzb(type, annotationArr, annotationArr2, zzkafVar);
            }
            if (annotation instanceof zzb) {
                return this.zzb.zzb(type, annotationArr, annotationArr2, zzkafVar);
            }
        }
        return null;
    }
}
