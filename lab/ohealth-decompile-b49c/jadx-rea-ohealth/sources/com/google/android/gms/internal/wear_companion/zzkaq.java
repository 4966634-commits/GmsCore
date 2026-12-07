package com.google.android.gms.internal.wear_companion;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.simpleframework.xml.Serializer;

@Deprecated
/* loaded from: classes3.dex */
public final class zzkaq extends zzjyb {
    private final Serializer zza;

    private zzkaq(Serializer serializer, boolean z) {
        this.zza = serializer;
    }

    public static zzkaq zzf(Serializer serializer) {
        return new zzkaq(serializer, false);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyb
    public final zzjyc<ResponseBody, ?> zza(Type type, Annotation[] annotationArr, zzkaf zzkafVar) {
        if (type instanceof Class) {
            return new zzkas((Class) type, this.zza, false);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyb
    public final zzjyc<?, RequestBody> zzb(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, zzkaf zzkafVar) {
        if (type instanceof Class) {
            return new zzkar(this.zza);
        }
        return null;
    }
}
