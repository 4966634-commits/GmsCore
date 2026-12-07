package com.google.android.gms.internal.wear_companion;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
final class zzjxq extends zzjyb {
    private boolean zza = true;

    @Override // com.google.android.gms.internal.wear_companion.zzjyb
    public final zzjyc<ResponseBody, ?> zza(Type type, Annotation[] annotationArr, zzkaf zzkafVar) {
        if (type == ResponseBody.class) {
            return zzkam.zzk(annotationArr, zzkbp.class) ? zzjxm.zza : zzjxk.zza;
        }
        if (type == Void.class) {
            return zzjxp.zza;
        }
        if (!this.zza || type != Unit.class) {
            return null;
        }
        try {
            return zzjxo.zza;
        } catch (NoClassDefFoundError unused) {
            this.zza = false;
            return null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyb
    public final zzjyc<?, RequestBody> zzb(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, zzkaf zzkafVar) {
        if (RequestBody.class.isAssignableFrom(zzkam.zzd(type))) {
            return zzjxl.zza;
        }
        return null;
    }
}
