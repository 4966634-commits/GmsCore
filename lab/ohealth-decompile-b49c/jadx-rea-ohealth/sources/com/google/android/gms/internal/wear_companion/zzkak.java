package com.google.android.gms.internal.wear_companion;

import com.heytap.sporthealth.blib.Consistents;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzkak implements ParameterizedType {
    private final Type zza;
    private final Type zzb;
    private final Type[] zzc;

    public zzkak(Type type, Type type2, Type... typeArr) {
        if (type2 instanceof Class) {
            if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                throw new IllegalArgumentException();
            }
        }
        for (Type type3 : typeArr) {
            Objects.requireNonNull(type3, "typeArgument == null");
            zzkam.zzj(type3);
        }
        this.zza = type;
        this.zzb = type2;
        this.zzc = (Type[]) typeArr.clone();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && zzkam.zze(this, (ParameterizedType) obj);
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
            return zzkam.zzg(this.zzb);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(zzkam.zzg(this.zzb));
        sb.append("<");
        sb.append(zzkam.zzg(typeArr[0]));
        for (int i = 1; i < typeArr.length; i++) {
            sb.append(Consistents.SPLIT_DOS);
            sb.append(zzkam.zzg(typeArr[i]));
        }
        sb.append(">");
        return sb.toString();
    }
}
