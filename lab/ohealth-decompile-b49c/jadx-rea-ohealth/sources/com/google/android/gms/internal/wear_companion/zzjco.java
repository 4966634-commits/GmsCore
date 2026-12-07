package com.google.android.gms.internal.wear_companion;

import com.heytap.sporthealth.blib.Consistents;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjco implements Serializable, ParameterizedType {
    private final Type zza;
    private final Type zzb;
    private final Type[] zzc;

    public zzjco(Type type, Class cls, Type... typeArr) {
        Objects.requireNonNull(cls);
        if (type == null && !Modifier.isStatic(cls.getModifiers()) && cls.getDeclaringClass() != null) {
            throw new IllegalArgumentException("Must specify owner type for ".concat(String.valueOf(cls)));
        }
        this.zza = type == null ? null : zzjcq.zza(type);
        this.zzb = zzjcq.zza(cls);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.zzc = typeArr2;
        int length = typeArr2.length;
        for (int i = 0; i < length; i++) {
            Objects.requireNonNull(this.zzc[i]);
            zzjcq.zzh(this.zzc[i]);
            Type[] typeArr3 = this.zzc;
            typeArr3[i] = zzjcq.zza(typeArr3[i]);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && zzjcq.zzc(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.zzc.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.zza;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.zzb;
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() ^ Arrays.hashCode(this.zzc);
        Type type = this.zza;
        return (type != null ? type.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        Type[] typeArr = this.zzc;
        int length = typeArr.length;
        if (length == 0) {
            return zzjcq.zzd(this.zzb);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(zzjcq.zzd(this.zzb));
        sb.append("<");
        sb.append(zzjcq.zzd(typeArr[0]));
        for (int i = 1; i < length; i++) {
            sb.append(Consistents.SPLIT_DOS);
            sb.append(zzjcq.zzd(typeArr[i]));
        }
        sb.append(">");
        return sb.toString();
    }
}
