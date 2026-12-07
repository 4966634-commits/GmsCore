package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public abstract class l43 implements wse<Character> {

    public static final class a extends e {
        public static final l43 j = new a();

        public a() {
            super("CharMatcher.ascii()");
        }

        @Override // com.oplus.aiunit.vision.l43
        public boolean g(char c) {
            return c <= 127;
        }
    }

    public static abstract class b extends l43 {
        @Override // com.oplus.aiunit.vision.wse
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.b(ch);
        }
    }

    public static final class c extends b {
        public final char i;
        public final char j;

        public c(char c, char c2) {
            jse.d(c2 >= c);
            this.i = c;
            this.j = c2;
        }

        @Override // com.oplus.aiunit.vision.l43
        public boolean g(char c) {
            return this.i <= c && c <= this.j;
        }

        public String toString() {
            return "CharMatcher.inRange('" + l43.j(this.i) + "', '" + l43.j(this.j) + "')";
        }
    }

    public static final class d extends b {
        public final char i;

        public d(char c) {
            this.i = c;
        }

        @Override // com.oplus.aiunit.vision.l43
        public boolean g(char c) {
            return c == this.i;
        }

        public String toString() {
            return "CharMatcher.is('" + l43.j(this.i) + "')";
        }
    }

    public static abstract class e extends b {
        public final String i;

        public e(String str) {
            this.i = (String) jse.s(str);
        }

        public final String toString() {
            return this.i;
        }
    }

    public static final class f extends e {
        public static final l43 j = new f();

        public f() {
            super("CharMatcher.none()");
        }

        @Override // com.oplus.aiunit.vision.l43
        public int e(CharSequence charSequence, int i) {
            jse.v(i, charSequence.length());
            return -1;
        }

        @Override // com.oplus.aiunit.vision.l43
        public boolean g(char c) {
            return false;
        }

        @Override // com.oplus.aiunit.vision.l43
        public boolean h(CharSequence charSequence) {
            return charSequence.length() == 0;
        }
    }

    public static final class g extends e {
        public static final int j = Integer.numberOfLeadingZeros(31);
        public static final l43 k = new g();

        public g() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.oplus.aiunit.vision.l43
        public boolean g(char c) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c) >>> j) == c;
        }
    }

    public static l43 c() {
        return a.j;
    }

    public static l43 d(char c2, char c3) {
        return new c(c2, c3);
    }

    public static l43 f(char c2) {
        return new d(c2);
    }

    public static l43 i() {
        return f.j;
    }

    public static String j(char c2) {
        char[] cArr = new char[6];
        cArr[0] = AbstractJsonLexerKt.STRING_ESC;
        cArr[1] = AbstractJsonLexerKt.UNICODE_ESC;
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c2 & 15);
            c2 = (char) (c2 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public static l43 k() {
        return g.k;
    }

    @Deprecated
    public boolean b(Character ch) {
        return g(ch.charValue());
    }

    public int e(CharSequence charSequence, int i) {
        int length = charSequence.length();
        jse.v(i, length);
        while (i < length) {
            if (g(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public abstract boolean g(char c2);

    public boolean h(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!g(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }
}
