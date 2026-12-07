package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ql;
import io.protostuff.runtime.IdStrategy;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public abstract class wdh<V> implements pi5<V> {
    public static final HashMap<String, wdh<?>> b;
    public static final wdh<BigDecimal> c;
    public static final wdh<BigInteger> d;
    public static final wdh<Boolean> e;
    public static final wdh<Byte> f;
    public static final wdh<q52> g;
    public static final wdh<byte[]> h;
    public static final wdh<Character> i;
    public static final wdh<Date> j;
    public static final wdh<Double> k;
    public static final wdh<Float> l;
    public static final wdh<Integer> m;
    public static final wdh<Long> n;
    public static final wdh<Short> o;
    public static final wdh<String> p;
    public static final wdh<Integer> q;
    public static final wdh<Object> r;
    public static final wdh<Object> s;
    public static final wdh<Object> t;
    public static final wdh<Collection<?>> u;
    public static final wdh<Object> v;
    public static final ql.a w;
    public final int a;

    public static class a extends wdh<Collection<?>> {
        public a(int i) {
            super(i);
        }
    }

    static {
        HashMap<String, wdh<?>> map = new HashMap<>();
        b = map;
        u = new a(25);
        if (io.protostuff.runtime.j.j) {
            c = io.protostuff.runtime.l.q;
            d = io.protostuff.runtime.l.r;
            e = io.protostuff.runtime.l.i;
            f = io.protostuff.runtime.l.d;
            g = io.protostuff.runtime.l.k;
            h = io.protostuff.runtime.l.l;
            i = io.protostuff.runtime.l.b;
            j = io.protostuff.runtime.l.s;
            k = io.protostuff.runtime.l.h;
            l = io.protostuff.runtime.l.g;
            m = io.protostuff.runtime.l.e;
            n = io.protostuff.runtime.l.f;
            o = io.protostuff.runtime.l.c;
            p = io.protostuff.runtime.l.j;
            q = io.protostuff.runtime.l.m;
            r = io.protostuff.runtime.l.p;
            s = io.protostuff.runtime.l.n;
            t = io.protostuff.runtime.l.o;
            v = io.protostuff.runtime.l.t;
            w = y1o.a;
        } else {
            c = io.protostuff.runtime.k.p;
            d = io.protostuff.runtime.k.q;
            e = io.protostuff.runtime.k.h;
            f = io.protostuff.runtime.k.c;
            g = io.protostuff.runtime.k.j;
            h = io.protostuff.runtime.k.k;
            i = io.protostuff.runtime.k.a;
            j = io.protostuff.runtime.k.r;
            k = io.protostuff.runtime.k.g;
            l = io.protostuff.runtime.k.f;
            m = io.protostuff.runtime.k.d;
            n = io.protostuff.runtime.k.e;
            o = io.protostuff.runtime.k.b;
            p = io.protostuff.runtime.k.i;
            q = io.protostuff.runtime.k.l;
            r = io.protostuff.runtime.k.o;
            s = io.protostuff.runtime.k.m;
            t = io.protostuff.runtime.k.n;
            v = io.protostuff.runtime.k.s;
            w = yqg.a;
        }
        String name = Integer.TYPE.getName();
        wdh<Integer> wdhVar = m;
        map.put(name, wdhVar);
        map.put(Integer.class.getName(), wdhVar);
        String name2 = Long.TYPE.getName();
        wdh<Long> wdhVar2 = n;
        map.put(name2, wdhVar2);
        map.put(Long.class.getName(), wdhVar2);
        String name3 = Float.TYPE.getName();
        wdh<Float> wdhVar3 = l;
        map.put(name3, wdhVar3);
        map.put(Float.class.getName(), wdhVar3);
        String name4 = Double.TYPE.getName();
        wdh<Double> wdhVar4 = k;
        map.put(name4, wdhVar4);
        map.put(Double.class.getName(), wdhVar4);
        String name5 = Boolean.TYPE.getName();
        wdh<Boolean> wdhVar5 = e;
        map.put(name5, wdhVar5);
        map.put(Boolean.class.getName(), wdhVar5);
        String name6 = Character.TYPE.getName();
        wdh<Character> wdhVar6 = i;
        map.put(name6, wdhVar6);
        map.put(Character.class.getName(), wdhVar6);
        String name7 = Short.TYPE.getName();
        wdh<Short> wdhVar7 = o;
        map.put(name7, wdhVar7);
        map.put(Short.class.getName(), wdhVar7);
        String name8 = Byte.TYPE.getName();
        wdh<Byte> wdhVar8 = f;
        map.put(name8, wdhVar8);
        map.put(Byte.class.getName(), wdhVar8);
        map.put(String.class.getName(), p);
        map.put(q52.class.getName(), g);
        map.put(byte[].class.getName(), h);
        map.put(BigInteger.class.getName(), d);
        map.put(BigDecimal.class.getName(), c);
        map.put(Date.class.getName(), j);
    }

    public wdh(int i2) {
        this.a = i2;
    }

    public static wdh<?> a(Class<?> cls, IdStrategy idStrategy) {
        if (idStrategy.d(cls)) {
            return v;
        }
        wdh<?> wdhVar = b.get(cls.getName());
        return wdhVar != null ? wdhVar : r4c.class.isAssignableFrom(cls) ? s : cls.isEnum() ? q : (cls.isArray() || Object.class == cls || Number.class == cls || Class.class == cls || Enum.class == cls) ? r : idStrategy.e(cls) ? cls.isInterface() ? s : t : Throwable.class.isAssignableFrom(cls) ? r : Map.class.isAssignableFrom(cls) ? xdh.a : Collection.class.isAssignableFrom(cls) ? u : cls.isInterface() ? r : t;
    }

    public static boolean b(Class<?> cls, vec vecVar, IdStrategy idStrategy) {
        if (Modifier.isFinal(cls.getModifiers())) {
            return true;
        }
        return Modifier.isAbstract(cls.getModifiers()) ? idStrategy.e(cls) : vecVar != null ? !vecVar.value() : (idStrategy.a & 8) == 0;
    }
}
