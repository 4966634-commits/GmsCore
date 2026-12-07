package com.oplus.aiunit.vision;

import com.oplus.wearable.linkservice.sdk.Node;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public final class m6s {
    public static final Logger a = Logger.getLogger(m6s.class.getName());
    public static final Unsafe b;
    public static final Class<?> c;
    public static final boolean d;
    public static final boolean e;
    public static final c f;
    public static final boolean g;
    public static final boolean h;
    public static final long i;
    public static final long j;
    public static final long k;
    public static final long l;
    public static final long m;
    public static final long n;
    public static final long o;
    public static final long p;
    public static final long q;
    public static final long r;
    public static final long s;
    public static final long t;
    public static final long u;
    public static final long v;
    public static final int w;
    public static final boolean x;

    public static final class a extends c {
        public a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.oplus.aiunit.vision.m6s.c
        public final byte b(Object obj, long j) {
            return m6s.x ? m6s.m(obj, j) : m6s.n(obj, j);
        }
    }

    public static final class b extends c {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.oplus.aiunit.vision.m6s.c
        public final byte b(Object obj, long j) {
            return m6s.x ? m6s.m(obj, j) : m6s.n(obj, j);
        }
    }

    public static abstract class c {
        public Unsafe a;

        public c(Unsafe unsafe) {
            this.a = unsafe;
        }

        public final int a(Object obj, long j) {
            return this.a.getInt(obj, j);
        }

        public abstract byte b(Object obj, long j);
    }

    public static final class d extends c {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.oplus.aiunit.vision.m6s.c
        public final byte b(Object obj, long j) {
            return this.a.getByte(obj, j);
        }
    }

    static {
        Unsafe unsafeE = e();
        b = unsafeE;
        c = ikr.b();
        boolean zL = l(Long.TYPE);
        d = zL;
        boolean zL2 = l(Integer.TYPE);
        e = zL2;
        c dVar = null;
        if (unsafeE != null) {
            if (!ikr.a()) {
                dVar = new d(unsafeE);
            } else if (zL) {
                dVar = new a(unsafeE);
            } else if (zL2) {
                dVar = new b(unsafeE);
            }
        }
        f = dVar;
        g = g();
        h = f();
        long jI = i(byte[].class);
        i = jI;
        j = i(boolean[].class);
        k = j(boolean[].class);
        l = i(int[].class);
        m = j(int[].class);
        n = i(long[].class);
        o = j(long[].class);
        p = i(float[].class);
        q = j(float[].class);
        r = i(double[].class);
        s = j(double[].class);
        t = i(Object[].class);
        u = j(Object[].class);
        Field fieldH = h();
        v = (fieldH == null || dVar == null) ? -1L : dVar.a.objectFieldOffset(fieldH);
        w = (int) (jI & 7);
        x = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static byte a(byte[] bArr, long j2) {
        return f.b(bArr, i + j2);
    }

    public static Field b(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean c() {
        return h;
    }

    public static boolean d() {
        return g;
    }

    public static Unsafe e() {
        try {
            return (Unsafe) AccessController.doPrivileged(new l6s());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean f() {
        Unsafe unsafe = b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            if (ikr.a()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            Logger logger = a;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb.toString());
            return false;
        }
    }

    public static boolean g() {
        Unsafe unsafe = b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (h() == null) {
                return false;
            }
            if (ikr.a()) {
                return true;
            }
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th) {
            Logger logger = a;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    public static Field h() {
        Field fieldB;
        if (ikr.a() && (fieldB = b(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldB;
        }
        Field fieldB2 = b(Buffer.class, Node.ADDRESS);
        if (fieldB2 == null || fieldB2.getType() != Long.TYPE) {
            return null;
        }
        return fieldB2;
    }

    public static int i(Class<?> cls) {
        if (h) {
            return f.a.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static int j(Class<?> cls) {
        if (h) {
            return f.a.arrayIndexScale(cls);
        }
        return -1;
    }

    public static int k(Object obj, long j2) {
        return f.a(obj, j2);
    }

    public static boolean l(Class<?> cls) {
        if (!ikr.a()) {
            return false;
        }
        try {
            Class<?> cls2 = c;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte m(Object obj, long j2) {
        return (byte) (k(obj, (-4) & j2) >>> ((int) (((~j2) & 3) << 3)));
    }

    public static byte n(Object obj, long j2) {
        return (byte) (k(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3)));
    }
}
