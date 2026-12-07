package com.oplus.aiunit.vision;

import com.heytap.health.base.reflect.ReflectException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class xqg {
    public final Object a;
    public final boolean b = true;

    public static class a {
    }

    public xqg(Class<?> cls) {
        this.a = cls;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T extends AccessibleObject> T a(T t) throws SecurityException {
        if (t == null) {
            return null;
        }
        if (t instanceof Member) {
            Member member = (Member) t;
            if (!Modifier.isPublic(member.getModifiers()) || !Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                if (!t.isAccessible()) {
                    t.setAccessible(true);
                }
            }
        }
        return t;
    }

    public static Class<?> f(String str) throws ReflectException {
        try {
            return Class.forName(str);
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    public static xqg j(Class<?> cls) {
        return new xqg(cls);
    }

    public static xqg k(Object obj) {
        return new xqg(obj);
    }

    public static xqg l(String str) throws ReflectException {
        return j(f(str));
    }

    public static xqg m(Method method, Object obj, Object... objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException, ReflectException {
        try {
            a(method);
            if (method.getReturnType() != Void.TYPE) {
                return k(method.invoke(obj, objArr));
            }
            method.invoke(obj, objArr);
            return k(obj);
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    public static Class<?>[] p(Object... objArr) {
        if (objArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            clsArr[i] = obj == null ? a.class : obj.getClass();
        }
        return clsArr;
    }

    public static Class<?> q(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return cls.isPrimitive() ? Boolean.TYPE == cls ? Boolean.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : Byte.TYPE == cls ? Byte.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Character.TYPE == cls ? Character.class : Void.TYPE == cls ? Void.class : cls : cls;
    }

    public xqg b(String str, Object... objArr) throws ReflectException {
        Class<?>[] clsArrP = p(objArr);
        try {
            try {
                return m(c(str, clsArrP), this.a, objArr);
            } catch (NoSuchMethodException e) {
                throw new ReflectException(e);
            }
        } catch (NoSuchMethodException unused) {
            return m(this.n(str, clsArrP), this.a, objArr);
        }
    }

    public final Method c(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> clsO = o();
        try {
            return clsO.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            do {
                try {
                    return clsO.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException unused2) {
                    clsO = clsO.getSuperclass();
                }
            } while (clsO != null);
            throw new NoSuchMethodException();
        }
    }

    public xqg d(String str) throws ReflectException {
        try {
            return k(e(str).get(this.a));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    public final Field e(String str) throws ReflectException {
        Class<?> clsO = o();
        try {
            return (Field) a(clsO.getField(str));
        } catch (NoSuchFieldException e) {
            do {
                try {
                    return (Field) a(clsO.getDeclaredField(str));
                } catch (NoSuchFieldException unused) {
                    clsO = clsO.getSuperclass();
                    if (clsO == null) {
                        throw new ReflectException(e);
                    }
                }
            } while (clsO == null);
            throw new ReflectException(e);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof xqg) {
            return this.a.equals(((xqg) obj).g());
        }
        return false;
    }

    public <T> T g() {
        return (T) this.a;
    }

    public final boolean h(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && i(method.getParameterTypes(), clsArr);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final boolean i(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (clsArr2[i] != a.class && !q(clsArr[i]).isAssignableFrom(q(clsArr2[i]))) {
                return false;
            }
        }
        return true;
    }

    public final Method n(String str, Class<?>[] clsArr) throws NoSuchMethodException, SecurityException {
        Class<?> clsO = o();
        for (Method method : clsO.getMethods()) {
            if (h(method, str, clsArr)) {
                return method;
            }
        }
        do {
            for (Method method2 : clsO.getDeclaredMethods()) {
                if (h(method2, str, clsArr)) {
                    return method2;
                }
            }
            clsO = clsO.getSuperclass();
        } while (clsO != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + o() + ".");
    }

    public Class<?> o() {
        return this.b ? (Class) this.a : this.a.getClass();
    }

    public String toString() {
        return this.a.toString();
    }

    public xqg(Object obj) {
        this.a = obj;
    }
}
