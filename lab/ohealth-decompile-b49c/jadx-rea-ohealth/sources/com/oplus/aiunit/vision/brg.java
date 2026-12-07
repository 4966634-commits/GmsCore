package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0011\u001a\u00020\u000e2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0015\u001a\u0004\u0018\u00010\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00190\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\"0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR$\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030$0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001f¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/brg;", "", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "clazz", "e", "(Ljava/lang/Class;)Ljava/lang/Object;", "", "className", "fieldName", "obj", "value", "", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "f", "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "c", "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/Class;", "Ljava/lang/reflect/Field;", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Field;", "Ljava/lang/Object;", "REFLECT_LOCK", "Ljava/util/HashMap;", "Ljava/util/HashMap;", "sClassMap", "sFiledMap", "Ljava/lang/reflect/Method;", "sMethodMap", "Ljava/lang/reflect/Constructor;", "sConstructorMap", "lib_utils_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class brg {
    public static final brg f = new brg();

    /* renamed from: a, reason: from kotlin metadata */
    public static final Object REFLECT_LOCK = new Object();

    /* renamed from: b, reason: from kotlin metadata */
    public static final HashMap<String, Class<?>> sClassMap = new HashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    public static final HashMap<String, Field> sFiledMap = new HashMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    public static final HashMap<String, Method> sMethodMap = new HashMap<>();

    /* renamed from: e, reason: from kotlin metadata */
    public static final HashMap<String, Constructor<?>> sConstructorMap = new HashMap<>();

    public final Class<?> a(String className) throws ClassNotFoundException, IllegalArgumentException {
        if (TextUtils.isEmpty(className)) {
            throw new IllegalArgumentException("class name is empty when get class, not allowed!");
        }
        HashMap<String, Class<?>> map = sClassMap;
        Class<?> cls = map.get(className);
        if (cls != null) {
            return cls;
        }
        synchronized (REFLECT_LOCK) {
            Class<?> cls2 = map.get(className);
            if (cls2 != null) {
                return cls2;
            }
            Class<?> cls3 = Class.forName(className);
            map.put(className, cls3);
            return cls3;
        }
    }

    public final Field b(String className, String fieldName) throws NoSuchFieldException, ClassNotFoundException, IllegalArgumentException {
        if (TextUtils.isEmpty(className) || TextUtils.isEmpty(fieldName)) {
            throw new IllegalArgumentException("class name or field name is empty when get field, not allowed!");
        }
        String str = className + fieldName;
        HashMap<String, Field> map = sFiledMap;
        Field field = map.get(str);
        if (field != null) {
            return field;
        }
        synchronized (REFLECT_LOCK) {
            try {
                Field field2 = map.get(str);
                if (field2 != null) {
                    return field2;
                }
                Class<?> clsA = f.a(className);
                Field declaredField = clsA != null ? clsA.getDeclaredField(fieldName) : null;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    map.put(str, declaredField);
                }
                Unit unit = Unit.INSTANCE;
                return declaredField;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final Object c(@NotNull Class<?> clazz, @NotNull String fieldName, @NotNull Object obj) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Intrinsics.checkParameterIsNotNull(fieldName, "fieldName");
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        String name = clazz.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "clazz.name");
        return d(name, fieldName, obj);
    }

    @Nullable
    public final Object d(@NotNull String className, @NotNull String fieldName, @NotNull Object obj) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, IllegalArgumentException {
        Intrinsics.checkParameterIsNotNull(className, "className");
        Intrinsics.checkParameterIsNotNull(fieldName, "fieldName");
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        Field fieldB = b(className, fieldName);
        if (fieldB != null) {
            return fieldB.get(obj);
        }
        return null;
    }

    @Nullable
    public final <T> T e(@Nullable Class<T> clazz) throws IllegalAccessException, InstantiationException {
        if (clazz != null) {
            return clazz.newInstance();
        }
        return null;
    }

    public final void f(@NotNull Class<?> clazz, @NotNull String fieldName, @NotNull Object obj, @NotNull Object value) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, IllegalArgumentException {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Intrinsics.checkParameterIsNotNull(fieldName, "fieldName");
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        Intrinsics.checkParameterIsNotNull(value, "value");
        String name = clazz.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "clazz.name");
        g(name, fieldName, obj, value);
    }

    public final void g(@NotNull String className, @NotNull String fieldName, @NotNull Object obj, @NotNull Object value) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, IllegalArgumentException {
        Intrinsics.checkParameterIsNotNull(className, "className");
        Intrinsics.checkParameterIsNotNull(fieldName, "fieldName");
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        Intrinsics.checkParameterIsNotNull(value, "value");
        Field fieldB = b(className, fieldName);
        if (fieldB != null) {
            fieldB.set(obj, value);
        }
    }
}
