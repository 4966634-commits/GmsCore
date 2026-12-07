package io.protostuff.runtime;

import com.oplus.aiunit.vision.q52;
import com.oplus.aiunit.vision.wdh;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import sun.misc.Unsafe;

/* loaded from: classes12.dex */
public final class l {
    public static final Unsafe a = a();
    public static final wdh<Character> b = new k(3);
    public static final wdh<Short> c = new C0637l(4);
    public static final wdh<Byte> d = new m(2);
    public static final wdh<Integer> e = new n(5);
    public static final wdh<Long> f = new o(6);
    public static final wdh<Float> g = new p(7);
    public static final wdh<Double> h = new q(8);
    public static final wdh<Boolean> i = new r(1);
    public static final wdh<String> j = new s(9);
    public static final wdh<q52> k = new a(10);
    public static final wdh<byte[]> l = new b(11);
    public static final wdh<Integer> m = new c(24);
    public static final wdh<Object> n = new d(127);
    public static final wdh<Object> o = new e(0);
    public static final wdh<Object> p = new f(16);
    public static final wdh<BigDecimal> q = new g(12);
    public static final wdh<BigInteger> r = new h(13);
    public static final wdh<Date> s = new i(14);
    public static final wdh<Object> t = new j(30);

    public static class a extends wdh<q52> {
        public a(int i) {
            super(i);
        }
    }

    public static class b extends wdh<byte[]> {
        public b(int i) {
            super(i);
        }
    }

    public static class c extends wdh<Integer> {
        public c(int i) {
            super(i);
        }
    }

    public static class d extends wdh<Object> {
        public d(int i) {
            super(i);
        }
    }

    public static class e extends wdh<Object> {
        public e(int i) {
            super(i);
        }
    }

    public static class f extends wdh<Object> {
        public f(int i) {
            super(i);
        }
    }

    public static class g extends wdh<BigDecimal> {
        public g(int i) {
            super(i);
        }
    }

    public static class h extends wdh<BigInteger> {
        public h(int i) {
            super(i);
        }
    }

    public static class i extends wdh<Date> {
        public i(int i) {
            super(i);
        }
    }

    public static class j extends wdh<Object> {
        public j(int i) {
            super(i);
        }
    }

    public static class k extends wdh<Character> {
        public k(int i) {
            super(i);
        }
    }

    /* renamed from: io.protostuff.runtime.l$l, reason: collision with other inner class name */
    public static class C0637l extends wdh<Short> {
        public C0637l(int i) {
            super(i);
        }
    }

    public static class m extends wdh<Byte> {
        public m(int i) {
            super(i);
        }
    }

    public static class n extends wdh<Integer> {
        public n(int i) {
            super(i);
        }
    }

    public static class o extends wdh<Long> {
        public o(int i) {
            super(i);
        }
    }

    public static class p extends wdh<Float> {
        public p(int i) {
            super(i);
        }
    }

    public static class q extends wdh<Double> {
        public q(int i) {
            super(i);
        }
    }

    public static class r extends wdh<Boolean> {
        public r(int i) {
            super(i);
        }
    }

    public static class s extends wdh<String> {
        public s(int i) {
            super(i);
        }
    }

    public static Unsafe a() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return (Unsafe) declaredField.get(null);
        } catch (Exception unused) {
            return Unsafe.getUnsafe();
        }
    }
}
