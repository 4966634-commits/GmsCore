package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.l22;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
final class zzkam {
    static final Type[] zza = new Type[0];

    public static RuntimeException zza(Method method, Throwable th, String str, Object... objArr) {
        String str2 = String.format(str, objArr);
        String simpleName = method.getDeclaringClass().getSimpleName();
        String name = method.getName();
        int length = str2.length();
        StringBuilder sb = new StringBuilder(length + 16 + simpleName.length() + 1 + String.valueOf(name).length());
        sb.append(str2);
        sb.append("\n    for method ");
        sb.append(simpleName);
        sb.append(".");
        sb.append(name);
        return new IllegalArgumentException(sb.toString(), th);
    }

    public static RuntimeException zzb(Method method, Throwable th, int i, String str, Object... objArr) {
        int i2 = i + 1;
        StringBuilder sb = new StringBuilder(str.length() + 13 + String.valueOf(i2).length() + 1);
        sb.append(str);
        sb.append(" (parameter #");
        sb.append(i2);
        sb.append(")");
        return zza(method, th, sb.toString(), objArr);
    }

    public static RuntimeException zzc(Method method, int i, String str, Object... objArr) {
        int i2 = i + 1;
        StringBuilder sb = new StringBuilder(str.length() + 13 + String.valueOf(i2).length() + 1);
        sb.append(str);
        sb.append(" (parameter #");
        sb.append(i2);
        sb.append(")");
        return zza(method, null, sb.toString(), objArr);
    }

    public static Class zzd(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) zzd(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return zzd(((WildcardType) type).getUpperBounds()[0]);
        }
        String strValueOf = String.valueOf(type);
        String name = type.getClass().getName();
        StringBuilder sb = new StringBuilder(strValueOf.length() + 76 + name.length());
        sb.append("Expected a Class, ParameterizedType, or GenericArrayType, but <");
        sb.append(strValueOf);
        sb.append("> is of type ");
        sb.append(name);
        throw new IllegalArgumentException(sb.toString());
    }

    public static boolean zze(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return zze(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static Type zzf(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class<?> cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return zzf(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return zzf(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static String zzg(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static Type zzh(Type type, Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return zzi(type, cls, zzf(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Type zzi(Type type, Class cls, Type type2) {
        Type type3;
        Type type4 = type2;
        while (type4 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type4;
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls2 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls2 == null) {
                type3 = typeVariable;
            } else {
                Type typeZzf = zzf(type, cls, cls2);
                if (typeZzf instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls2.getTypeParameters();
                    for (int i = 0; i < typeParameters.length; i++) {
                        if (typeVariable.equals(typeParameters[i])) {
                            type3 = ((ParameterizedType) typeZzf).getActualTypeArguments()[i];
                        }
                    }
                    throw new NoSuchElementException();
                }
            }
            if (type3 == typeVariable) {
                return type3;
            }
            type4 = type3;
        }
        if (type4 instanceof Class) {
            Class cls3 = (Class) type4;
            if (cls3.isArray()) {
                Class<?> componentType = cls3.getComponentType();
                Type typeZzi = zzi(type, cls, componentType);
                return componentType == typeZzi ? cls3 : new zzkaj(typeZzi);
            }
        }
        if (type4 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type4;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeZzi2 = zzi(type, cls, genericComponentType);
            return genericComponentType == typeZzi2 ? genericArrayType : new zzkaj(typeZzi2);
        }
        if (type4 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type4;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeZzi3 = zzi(type, cls, ownerType);
            boolean z = typeZzi3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i2 = 0; i2 < length; i2++) {
                Type typeZzi4 = zzi(type, cls, actualTypeArguments[i2]);
                if (typeZzi4 != actualTypeArguments[i2]) {
                    if (!z) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                    }
                    actualTypeArguments[i2] = typeZzi4;
                    z = true;
                }
            }
            return z ? new zzkak(typeZzi3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z2 = type4 instanceof WildcardType;
        Type type5 = type4;
        if (z2) {
            WildcardType wildcardType = (WildcardType) type4;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeZzi5 = zzi(type, cls, lowerBounds[0]);
                type5 = wildcardType;
                if (typeZzi5 != lowerBounds[0]) {
                    return new zzkal(new Type[]{Object.class}, new Type[]{typeZzi5});
                }
            } else {
                type5 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeZzi6 = zzi(type, cls, upperBounds[0]);
                    type5 = wildcardType;
                    if (typeZzi6 != upperBounds[0]) {
                        return new zzkal(new Type[]{typeZzi6}, zza);
                    }
                }
            }
        }
        return type5;
    }

    public static void zzj(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    public static boolean zzk(Annotation[] annotationArr, Class cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    public static ResponseBody zzl(ResponseBody responseBody) throws IOException {
        l22 l22Var = new l22();
        responseBody.source().X(l22Var);
        return ResponseBody.create(responseBody.contentType(), responseBody.contentLength(), l22Var);
    }

    public static Type zzm(int i, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i >= 0 && i < actualTypeArguments.length) {
            Type type = actualTypeArguments[i];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        int length = actualTypeArguments.length;
        String strValueOf = String.valueOf(parameterizedType);
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 23 + String.valueOf(length).length() + 6 + strValueOf.length());
        sb.append("Index ");
        sb.append(i);
        sb.append(" not in range [0,");
        sb.append(length);
        sb.append(") for ");
        sb.append(strValueOf);
        throw new IllegalArgumentException(sb.toString());
    }

    public static boolean zzn(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (zzn(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            return zzn(((GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return true;
        }
        String name = type == null ? AbstractJsonLexerKt.NULL : type.getClass().getName();
        String strValueOf = String.valueOf(type);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 76 + name.length());
        sb.append("Expected a Class, ParameterizedType, or GenericArrayType, but <");
        sb.append(strValueOf);
        sb.append("> is of type ");
        sb.append(name);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void zzo(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}
