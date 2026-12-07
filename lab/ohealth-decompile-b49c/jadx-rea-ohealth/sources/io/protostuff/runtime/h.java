package io.protostuff.runtime;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.loe;
import com.oplus.aiunit.vision.rqh;
import io.protostuff.runtime.j;
import java.lang.reflect.Field;
import java.util.IdentityHashMap;

/* loaded from: classes12.dex */
public abstract class h extends i {
    public static final IdentityHashMap<Class<?>, Integer> c = new IdentityHashMap<>();
    public static final Field d;
    public static final Field e;
    public static final Field f;
    public static final Field g;
    public static final Field h;
    public static final Field i;
    public static final Field j;
    public static final Field k;
    public static final Field l;
    public static final Field m;
    public static final Field n;
    public static final j.c<?> o;
    public static final j.c<?> p;
    public static final j.c<?> q;
    public static final j.c<?> r;
    public static final j.c<?> s;
    public static final j.c<?> t;
    public static final j.c<?> u;
    public final loe<Object> b;

    public class a extends loe<Object> {
        public a(rqh rqhVar) {
            super(rqhVar);
        }
    }

    static {
        a("java.util.Collections$EmptyMap", 1);
        Class<?> clsA = a("java.util.Collections$SingletonMap", 2);
        Class<?> clsA2 = a("java.util.Collections$UnmodifiableMap", 3);
        Class<?> clsA3 = a("java.util.Collections$UnmodifiableSortedMap", 4);
        Class<?> clsA4 = a("java.util.Collections$SynchronizedMap", 5);
        Class<?> clsA5 = a("java.util.Collections$SynchronizedSortedMap", 6);
        Class<?> clsA6 = a("java.util.Collections$CheckedMap", 7);
        Class<?> clsA7 = a("java.util.Collections$CheckedSortedMap", 8);
        try {
            Field declaredField = clsA.getDeclaredField("k");
            d = declaredField;
            Field declaredField2 = clsA.getDeclaredField("v");
            e = declaredField2;
            Field declaredField3 = clsA2.getDeclaredField(CmcdData.OBJECT_TYPE_MANIFEST);
            f = declaredField3;
            Field declaredField4 = clsA3.getDeclaredField("sm");
            g = declaredField4;
            Field declaredField5 = clsA4.getDeclaredField(CmcdData.OBJECT_TYPE_MANIFEST);
            h = declaredField5;
            Field declaredField6 = clsA5.getDeclaredField("sm");
            i = declaredField6;
            Field declaredField7 = clsA4.getDeclaredField("mutex");
            j = declaredField7;
            Field declaredField8 = clsA6.getDeclaredField(CmcdData.OBJECT_TYPE_MANIFEST);
            k = declaredField8;
            Field declaredField9 = clsA7.getDeclaredField("sm");
            l = declaredField9;
            Field declaredField10 = clsA6.getDeclaredField("keyType");
            m = declaredField10;
            Field declaredField11 = clsA6.getDeclaredField("valueType");
            n = declaredField11;
            o = j.d(clsA);
            p = j.d(clsA2);
            q = j.d(clsA3);
            r = j.d(clsA4);
            s = j.d(clsA5);
            t = j.d(clsA6);
            u = j.d(clsA7);
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            declaredField3.setAccessible(true);
            declaredField4.setAccessible(true);
            declaredField5.setAccessible(true);
            declaredField6.setAccessible(true);
            declaredField7.setAccessible(true);
            declaredField8.setAccessible(true);
            declaredField9.setAccessible(true);
            declaredField10.setAccessible(true);
            declaredField11.setAccessible(true);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public h(IdStrategy idStrategy) {
        super(idStrategy);
        this.b = new a(this);
    }

    private static Class<?> a(String str, int i2) {
        Class<?> clsC = j.c(str);
        c.put(clsC, Integer.valueOf(i2));
        return clsC;
    }
}
