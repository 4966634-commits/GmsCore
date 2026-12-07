package com.google.android.gms.internal.wear_companion;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;
import okhttp3.HttpUrl;

/* loaded from: classes3.dex */
final class zzjcn implements Serializable, GenericArrayType {
    private final Type zza;

    public zzjcn(Type type) {
        Objects.requireNonNull(type);
        this.zza = zzjcq.zza(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && zzjcq.zzc(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return String.valueOf(zzjcq.zzd(this.zza)).concat(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
    }
}
