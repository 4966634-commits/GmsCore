package com.oplus.aiunit.vision;

import com.google.common.collect.Ordering;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class ua8 {
    public static final Ordering<List<Class<?>>> a;
    public static final Ordering<Constructor<?>> b;

    static {
        Ordering<List<Class<?>>> orderingReverse = Ordering.natural().onResultOf(new f98() { // from class: com.oplus.aiunit.vision.ra8
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return Boolean.valueOf(((List) obj).contains(String.class));
            }
        }).compound(Ordering.natural().onResultOf(new f98() { // from class: com.oplus.aiunit.vision.sa8
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return Boolean.valueOf(((List) obj).contains(Throwable.class));
            }
        })).reverse();
        a = orderingReverse;
        b = orderingReverse.onResultOf(new f98() { // from class: com.oplus.aiunit.vision.ta8
            @Override // com.oplus.aiunit.vision.f98
            public final Object apply(Object obj) {
                return Arrays.asList(((Constructor) obj).getParameterTypes());
            }
        });
    }

    public static void d(Class<? extends Exception> cls) {
        jse.m(f(cls), "Futures.getChecked exception type (%s) must not be a RuntimeException", cls);
        jse.m(e(cls), "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", cls);
    }

    public static boolean e(Class<? extends Exception> cls) {
        try {
            h(cls, new Exception());
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean f(Class<? extends Exception> cls) {
        return !RuntimeException.class.isAssignableFrom(cls);
    }

    public static <X> X g(Constructor<X> constructor, Throwable th) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        Object[] objArr = new Object[parameterTypes.length];
        for (int i = 0; i < parameterTypes.length; i++) {
            Class<?> cls = parameterTypes[i];
            if (cls.equals(String.class)) {
                objArr[i] = th.toString();
            } else {
                if (!cls.equals(Throwable.class)) {
                    return null;
                }
                objArr[i] = th;
            }
        }
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public static <X extends Exception> X h(Class<X> cls, Throwable th) {
        Iterator it = i(Arrays.asList(cls.getConstructors())).iterator();
        while (it.hasNext()) {
            X x = (X) g((Constructor) it.next(), th);
            if (x != null) {
                if (x.getCause() == null) {
                    x.initCause(th);
                }
                return x;
            }
        }
        throw new IllegalArgumentException("No appropriate constructor for exception of type " + cls + " in response to chained exception", th);
    }

    public static <X extends Exception> List<Constructor<X>> i(List<Constructor<X>> list) {
        return (List<Constructor<X>>) b.sortedCopy(list);
    }
}
