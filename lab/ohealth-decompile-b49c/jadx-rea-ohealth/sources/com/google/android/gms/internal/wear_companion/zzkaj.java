package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import okhttp3.HttpUrl;

/* loaded from: classes3.dex */
final class zzkaj implements GenericArrayType {
    private final Type zza;

    public zzkaj(Type type) {
        this.zza = type;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && zzkam.zze(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return String.valueOf(zzkam.zzg(this.zza)).concat(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
    }
}
