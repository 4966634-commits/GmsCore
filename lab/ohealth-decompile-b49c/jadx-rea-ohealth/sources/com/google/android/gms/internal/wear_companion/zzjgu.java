package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* loaded from: classes3.dex */
public class zzjgu<T> {
    private final Class zza;
    private final Type zzb;
    private final int zzc;

    public zzjgu() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == zzjgu.class) {
                Type typeZza = zzjcq.zza(parameterizedType.getActualTypeArguments()[0]);
                if (!Objects.equals(System.getProperty("gson.allowCapturingTypeVariables"), "true")) {
                    zze(typeZza);
                }
                this.zzb = typeZza;
                this.zza = zzjcq.zzb(typeZza);
                this.zzc = typeZza.hashCode();
                return;
            }
        } else if (genericSuperclass == zzjgu.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#type-token-raw");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public static zzjgu zzc(Type type) {
        return new zzjgu(type);
    }

    public static zzjgu zzd(Class cls) {
        return new zzjgu(cls);
    }

    private static void zze(Type type) {
        if (type instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type;
            String name = typeVariable.getName();
            String strValueOf = String.valueOf(typeVariable.getGenericDeclaration());
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 94 + strValueOf.length() + 88);
            sb.append("TypeToken type argument must not contain a type variable; captured type variable ");
            sb.append(name);
            sb.append(" declared by ");
            sb.append(strValueOf);
            sb.append("\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#typetoken-type-variable");
            throw new IllegalArgumentException(sb.toString());
        }
        if (type instanceof GenericArrayType) {
            zze(((GenericArrayType) type).getGenericComponentType());
            return;
        }
        int i = 0;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            if (ownerType != null) {
                zze(ownerType);
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            while (i < length) {
                zze(actualTypeArguments[i]);
                i++;
            }
            return;
        }
        if (!(type instanceof WildcardType)) {
            if (type == null) {
                throw new IllegalArgumentException("TypeToken captured `null` as type argument; probably a compiler / runtime bug");
            }
            return;
        }
        WildcardType wildcardType = (WildcardType) type;
        for (Type type2 : wildcardType.getLowerBounds()) {
            zze(type2);
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        int length2 = upperBounds.length;
        while (i < length2) {
            zze(upperBounds[i]);
            i++;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzjgu) && zzjcq.zzc(this.zzb, ((zzjgu) obj).zzb);
    }

    public final int hashCode() {
        return this.zzc;
    }

    public final String toString() {
        return zzjcq.zzd(this.zzb);
    }

    public final Class zza() {
        return this.zza;
    }

    public final Type zzb() {
        return this.zzb;
    }

    private zzjgu(Type type) {
        Objects.requireNonNull(type);
        Type typeZza = zzjcq.zza(type);
        this.zzb = typeZza;
        this.zza = zzjcq.zzb(typeZza);
        this.zzc = typeZza.hashCode();
    }
}
