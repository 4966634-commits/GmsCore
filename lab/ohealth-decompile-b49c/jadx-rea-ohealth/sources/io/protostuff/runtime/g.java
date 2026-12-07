package io.protostuff.runtime;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.loe;
import com.oplus.aiunit.vision.rqh;
import io.protostuff.runtime.j;
import java.lang.reflect.Field;
import java.util.IdentityHashMap;

/* loaded from: classes12.dex */
public abstract class g extends i {
    public static final j.c<?> A;
    public static final j.c<?> B;
    public static final j.c<?> C;
    public static final j.c<?> D;
    public static final j.c<?> E;
    public static final j.c<?> F;
    public static final j.c<?> G;
    public static final j.c<?> H;
    public static final j.c<?> I;
    public static final j.c<?> J;
    public static final j.c<?> K;
    public static final j.c<?> L;
    public static final j.c<?> M;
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
    public static final Field o;
    public static final Field p;
    public static final Field q;
    public static final Field r;
    public static final Field s;
    public static final Field t;
    public static final j.c<?> u;
    public static final j.c<?> v;
    public static final j.c<?> w;
    public static final j.c<?> x;
    public static final j.c<?> y;
    public static final j.c<?> z;
    public final loe<Object> b;

    public class a extends loe<Object> {
        public a(rqh rqhVar) {
            super(rqhVar);
        }
    }

    static {
        a("java.util.Collections$EmptySet", 1);
        a("java.util.Collections$EmptyList", 2);
        Class<?> clsA = a("java.util.Collections$SingletonSet", 3);
        Class<?> clsA2 = a("java.util.Collections$SingletonList", 4);
        Class<?> clsA3 = a("java.util.Collections$SetFromMap", 5);
        Class<?> clsA4 = a("java.util.Collections$CopiesList", 6);
        Class<?> clsA5 = a("java.util.Collections$UnmodifiableCollection", 7);
        Class<?> clsA6 = a("java.util.Collections$UnmodifiableSet", 8);
        Class<?> clsA7 = a("java.util.Collections$UnmodifiableSortedSet", 9);
        Class<?> clsA8 = a("java.util.Collections$UnmodifiableList", 10);
        Class<?> clsA9 = a("java.util.Collections$UnmodifiableRandomAccessList", 11);
        Class<?> clsA10 = a("java.util.Collections$SynchronizedCollection", 12);
        Class<?> clsA11 = a("java.util.Collections$SynchronizedSet", 13);
        Class<?> clsA12 = a("java.util.Collections$SynchronizedSortedSet", 14);
        Class<?> clsA13 = a("java.util.Collections$SynchronizedList", 15);
        Class<?> clsA14 = a("java.util.Collections$SynchronizedRandomAccessList", 16);
        Class<?> clsA15 = a("java.util.Collections$CheckedCollection", 17);
        Class<?> clsA16 = a("java.util.Collections$CheckedSet", 18);
        Class<?> clsA17 = a("java.util.Collections$CheckedSortedSet", 19);
        Class<?> clsA18 = a("java.util.Collections$CheckedList", 20);
        Class<?> clsA19 = a("java.util.Collections$CheckedRandomAccessList", 21);
        try {
            Field declaredField = clsA.getDeclaredField("element");
            d = declaredField;
            Field declaredField2 = clsA2.getDeclaredField("element");
            e = declaredField2;
            Field declaredField3 = clsA3.getDeclaredField(CmcdData.OBJECT_TYPE_MANIFEST);
            q = declaredField3;
            Field declaredField4 = clsA3.getDeclaredField(CmcdData.STREAMING_FORMAT_SS);
            r = declaredField4;
            Field declaredField5 = clsA4.getDeclaredField("n");
            s = declaredField5;
            Field declaredField6 = clsA4.getDeclaredField("element");
            t = declaredField6;
            Field declaredField7 = clsA5.getDeclaredField("c");
            f = declaredField7;
            Field declaredField8 = clsA7.getDeclaredField("ss");
            g = declaredField8;
            Field declaredField9 = clsA8.getDeclaredField("list");
            h = declaredField9;
            Field declaredField10 = clsA10.getDeclaredField("c");
            i = declaredField10;
            Field declaredField11 = clsA10.getDeclaredField("mutex");
            l = declaredField11;
            Field declaredField12 = clsA12.getDeclaredField("ss");
            j = declaredField12;
            Field declaredField13 = clsA13.getDeclaredField("list");
            k = declaredField13;
            Field declaredField14 = clsA15.getDeclaredField("c");
            m = declaredField14;
            Field declaredField15 = clsA15.getDeclaredField("type");
            p = declaredField15;
            Field declaredField16 = clsA17.getDeclaredField("ss");
            n = declaredField16;
            Field declaredField17 = clsA18.getDeclaredField("list");
            o = declaredField17;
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
            declaredField12.setAccessible(true);
            declaredField13.setAccessible(true);
            declaredField14.setAccessible(true);
            declaredField15.setAccessible(true);
            declaredField16.setAccessible(true);
            declaredField17.setAccessible(true);
            u = j.d(clsA);
            v = j.d(clsA2);
            L = j.d(clsA3);
            M = j.d(clsA4);
            w = j.d(clsA5);
            x = j.d(clsA6);
            y = j.d(clsA7);
            z = j.d(clsA8);
            A = j.d(clsA9);
            B = j.d(clsA10);
            C = j.d(clsA11);
            D = j.d(clsA12);
            E = j.d(clsA13);
            F = j.d(clsA14);
            G = j.d(clsA15);
            H = j.d(clsA16);
            I = j.d(clsA17);
            J = j.d(clsA18);
            K = j.d(clsA19);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public g(IdStrategy idStrategy) {
        super(idStrategy);
        this.b = new a(this);
    }

    public static Class<?> a(String str, int i2) {
        Class<?> clsC = j.c(str);
        c.put(clsC, Integer.valueOf(i2));
        return clsC;
    }
}
