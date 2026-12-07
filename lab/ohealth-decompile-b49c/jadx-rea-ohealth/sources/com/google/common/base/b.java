package com.google.common.base;

import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.qi3;
import com.oplus.aiunit.vision.yae;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public final class b {
    public static final yae a = d();

    /* renamed from: com.google.common.base.b$b, reason: collision with other inner class name */
    public static final class C0211b implements yae {
        public C0211b() {
        }

        @Override // com.oplus.aiunit.vision.yae
        public qi3 a(String str) {
            return new JdkPattern(Pattern.compile(str));
        }

        @Override // com.oplus.aiunit.vision.yae
        public boolean b() {
            return true;
        }
    }

    public static qi3 a(String str) {
        jse.s(str);
        return a.a(str);
    }

    public static String b(String str) {
        if (g(str)) {
            return null;
        }
        return str;
    }

    public static String c(double d) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(d));
    }

    public static yae d() {
        return new C0211b();
    }

    public static String e(String str) {
        return str == null ? "" : str;
    }

    public static boolean f() {
        return a.b();
    }

    public static boolean g(String str) {
        return str == null || str.isEmpty();
    }
}
