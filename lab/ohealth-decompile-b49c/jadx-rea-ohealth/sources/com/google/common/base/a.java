package com.google.common.base;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.jse;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public final class a {

    public static final class b {
        public final String a;
        public final C0210b b;
        public C0210b c;
        public boolean d;
        public boolean e;

        /* renamed from: com.google.common.base.a$b$a, reason: collision with other inner class name */
        public static final class C0209a extends C0210b {
            public C0209a() {
            }
        }

        /* renamed from: com.google.common.base.a$b$b, reason: collision with other inner class name */
        public static class C0210b {
            public String a;
            public Object b;
            public C0210b c;
        }

        public static boolean l(Object obj) {
            return obj instanceof CharSequence ? ((CharSequence) obj).length() == 0 : obj instanceof Collection ? ((Collection) obj).isEmpty() : obj instanceof Map ? ((Map) obj).isEmpty() : obj instanceof Optional ? !((Optional) obj).isPresent() : obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        public b a(String str, double d) {
            return j(str, String.valueOf(d));
        }

        public b b(String str, int i) {
            return j(str, String.valueOf(i));
        }

        public b c(String str, long j) {
            return j(str, String.valueOf(j));
        }

        public b d(String str, Object obj) {
            return h(str, obj);
        }

        public b e(String str, boolean z) {
            return j(str, String.valueOf(z));
        }

        public final C0210b f() {
            C0210b c0210b = new C0210b();
            this.c.c = c0210b;
            this.c = c0210b;
            return c0210b;
        }

        public final b g(Object obj) {
            f().b = obj;
            return this;
        }

        public final b h(String str, Object obj) {
            C0210b c0210bF = f();
            c0210bF.b = obj;
            c0210bF.a = (String) jse.s(str);
            return this;
        }

        public final C0209a i() {
            C0209a c0209a = new C0209a();
            this.c.c = c0209a;
            this.c = c0209a;
            return c0209a;
        }

        public final b j(String str, Object obj) {
            C0209a c0209aI = i();
            c0209aI.b = obj;
            c0209aI.a = (String) jse.s(str);
            return this;
        }

        public b k(Object obj) {
            return g(obj);
        }

        public b m() {
            this.d = true;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            boolean z = this.d;
            boolean z2 = this.e;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.a);
            sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
            String str = "";
            for (C0210b c0210b = this.b.c; c0210b != null; c0210b = c0210b.c) {
                Object obj = c0210b.b;
                if (c0210b instanceof C0209a) {
                    sb.append(str);
                    String str2 = c0210b.a;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = Consistents.SPLIT_DOS;
                } else if (obj == null) {
                    if (!z) {
                    }
                } else if (!z2 || !l(obj)) {
                }
            }
            sb.append(AbstractJsonLexerKt.END_OBJ);
            return sb.toString();
        }

        public b(String str) {
            C0210b c0210b = new C0210b();
            this.b = c0210b;
            this.c = c0210b;
            this.d = false;
            this.e = false;
            this.a = (String) jse.s(str);
        }
    }

    public static <T> T a(T t, T t2) {
        if (t != null) {
            return t;
        }
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b b(Class<?> cls) {
        return new b(cls.getSimpleName());
    }

    public static b c(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }

    public static b d(String str) {
        return new b(str);
    }
}
