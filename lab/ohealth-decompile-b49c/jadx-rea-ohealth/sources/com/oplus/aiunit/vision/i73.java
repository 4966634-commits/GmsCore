package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.reflect.ReflectionException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* loaded from: classes9.dex */
public final class i73 {
    public static Class a(String str) throws ReflectionException {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new ReflectionException("Class not found: " + str, e);
        }
    }

    public static vz3 b(Class cls, Class... clsArr) throws ReflectionException {
        try {
            return new vz3(cls.getDeclaredConstructor(clsArr));
        } catch (NoSuchMethodException e) {
            throw new ReflectionException("Constructor not found for class: " + cls.getName(), e);
        } catch (SecurityException e2) {
            throw new ReflectionException("Security violation while getting constructor for class: " + cls.getName(), e2);
        }
    }

    public static al7[] c(Class cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        al7[] al7VarArr = new al7[declaredFields.length];
        int length = declaredFields.length;
        for (int i = 0; i < length; i++) {
            al7VarArr[i] = new al7(declaredFields[i]);
        }
        return al7VarArr;
    }

    public static String d(Class cls) {
        return cls.getSimpleName();
    }

    public static boolean e(Class cls, Class cls2) {
        return cls.isAssignableFrom(cls2);
    }

    public static boolean f(Class cls) {
        return cls.isMemberClass();
    }

    public static boolean g(Class cls) {
        return Modifier.isStatic(cls.getModifiers());
    }

    public static <T> T h(Class<T> cls) throws ReflectionException {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e) {
            throw new ReflectionException("Could not instantiate instance of class: " + cls.getName(), e);
        } catch (InstantiationException e2) {
            throw new ReflectionException("Could not instantiate instance of class: " + cls.getName(), e2);
        }
    }
}
