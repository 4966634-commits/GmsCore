package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.gp6;
import com.oplus.aiunit.vision.tbo;
import com.oplus.aiunit.vision.ul1;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class MinimalEncoder {
    public final String a;
    public final boolean b;
    public final gp6 c;
    public final ErrorCorrectionLevel d;

    public enum VersionSize {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");

        private final String description;

        VersionSize(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Mode.values().length];
            b = iArr;
            try {
                iArr[Mode.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Mode.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Mode.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[Mode.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[VersionSize.values().length];
            a = iArr2;
            try {
                iArr2[VersionSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[VersionSize.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[VersionSize.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public final class b {
        public final Mode a;
        public final int b;
        public final int c;
        public final int d;
        public final b e;
        public final int f;

        public /* synthetic */ b(MinimalEncoder minimalEncoder, Mode mode, int i, int i2, int i3, b bVar, tbo tboVar, a aVar) {
            this(mode, i, i2, i3, bVar, tboVar);
        }

        public b(Mode mode, int i, int i2, int i3, b bVar, tbo tboVar) {
            this.a = mode;
            this.b = i;
            Mode mode2 = Mode.BYTE;
            int i4 = (mode == mode2 || bVar == null) ? i2 : bVar.c;
            this.c = i4;
            this.d = i3;
            this.e = bVar;
            boolean z = false;
            int characterCountBits = bVar != null ? bVar.f : 0;
            if ((mode == mode2 && bVar == null && i4 != 0) || (bVar != null && i4 != bVar.c)) {
                z = true;
            }
            characterCountBits = (bVar == null || mode != bVar.a || z) ? characterCountBits + mode.getCharacterCountBits(tboVar) + 4 : characterCountBits;
            int i5 = a.b[mode.ordinal()];
            if (i5 == 1) {
                characterCountBits += 13;
            } else if (i5 == 2) {
                characterCountBits += i3 == 1 ? 6 : 11;
            } else if (i5 == 3) {
                characterCountBits += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
            } else if (i5 == 4) {
                characterCountBits += MinimalEncoder.this.c.b(MinimalEncoder.this.a.substring(i, i3 + i), i2).length * 8;
                if (z) {
                    characterCountBits += 12;
                }
            }
            this.f = characterCountBits;
        }
    }

    public final class c {
        public final List<a> a = new ArrayList();
        public final tbo b;

        public final class a {
            public final Mode a;
            public final int b;
            public final int c;
            public final int d;

            public a(Mode mode, int i, int i2, int i3) {
                this.a = mode;
                this.b = i;
                this.c = i2;
                this.d = i3;
            }

            public final void d(ul1 ul1Var) throws WriterException {
                ul1Var.c(this.a.getBits(), 4);
                if (this.d > 0) {
                    ul1Var.c(e(), this.a.getCharacterCountBits(c.this.b));
                }
                if (this.a == Mode.ECI) {
                    ul1Var.c(MinimalEncoder.this.c.d(this.c), 8);
                } else if (this.d > 0) {
                    String str = MinimalEncoder.this.a;
                    int i = this.b;
                    com.google.zxing.qrcode.encoder.a.c(str.substring(i, this.d + i), this.a, ul1Var, MinimalEncoder.this.c.c(this.c));
                }
            }

            public final int e() {
                if (this.a != Mode.BYTE) {
                    return this.d;
                }
                gp6 gp6Var = MinimalEncoder.this.c;
                String str = MinimalEncoder.this.a;
                int i = this.b;
                return gp6Var.b(str.substring(i, this.d + i), this.c).length;
            }

            public final int f(tbo tboVar) {
                int iE;
                int characterCountBits = this.a.getCharacterCountBits(tboVar);
                int i = characterCountBits + 4;
                int i2 = a.b[this.a.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        int i3 = this.d;
                        return i + ((i3 / 2) * 11) + (i3 % 2 == 1 ? 6 : 0);
                    }
                    if (i2 == 3) {
                        int i4 = this.d;
                        int i5 = i + ((i4 / 3) * 10);
                        int i6 = i4 % 3;
                        if (i6 == 1) {
                            i = 4;
                        } else if (i6 == 2) {
                            i = 7;
                        }
                        return i5 + i;
                    }
                    if (i2 != 4) {
                        return i2 != 5 ? i : characterCountBits + 12;
                    }
                    iE = e() * 8;
                } else {
                    iE = this.d * 13;
                }
                return i + iE;
            }

            public final String g(String str) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < str.length(); i++) {
                    if (str.charAt(i) < ' ' || str.charAt(i) > '~') {
                        sb.append('.');
                    } else {
                        sb.append(str.charAt(i));
                    }
                }
                return sb.toString();
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append('(');
                if (this.a == Mode.ECI) {
                    sb.append(MinimalEncoder.this.c.c(this.c).displayName());
                } else {
                    String str = MinimalEncoder.this.a;
                    int i = this.b;
                    sb.append(g(str.substring(i, this.d + i)));
                }
                sb.append(')');
                return sb.toString();
            }
        }

        public c(tbo tboVar, b bVar) {
            int i;
            int i2;
            int i3;
            b bVar2 = bVar;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (bVar2 == null) {
                    break;
                }
                int i6 = i4 + bVar2.d;
                b bVar3 = bVar2.e;
                boolean z = (bVar2.a == Mode.BYTE && bVar3 == null && bVar2.c != 0) || !(bVar3 == null || bVar2.c == bVar3.c);
                i = z ? 1 : i5;
                if (bVar3 == null || bVar3.a != bVar2.a || z) {
                    this.a.add(0, new a(bVar2.a, bVar2.b, bVar2.c, i6));
                    i3 = 0;
                } else {
                    i3 = i6;
                }
                if (z) {
                    this.a.add(0, new a(Mode.ECI, bVar2.b, bVar2.c, 0));
                }
                i5 = i;
                bVar2 = bVar3;
                i4 = i3;
            }
            if (MinimalEncoder.this.b) {
                a aVar = this.a.get(0);
                if (aVar != null) {
                    Mode mode = aVar.a;
                    int i7 = i5;
                    Mode mode2 = Mode.ECI;
                    if (mode != mode2 && i7 != 0) {
                        this.a.add(0, new a(mode2, 0, 0, 0));
                    }
                }
                this.a.add(this.a.get(0).a == Mode.ECI ? 1 : 0, new a(Mode.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int iJ = tboVar.j();
            int i8 = a.a[MinimalEncoder.m(tboVar).ordinal()];
            if (i8 == 1) {
                i2 = 9;
            } else if (i8 != 2) {
                i = 27;
                i2 = 40;
            } else {
                i = 10;
                i2 = 26;
            }
            int iD = d(tboVar);
            while (iJ < i2 && !com.google.zxing.qrcode.encoder.a.v(iD, tbo.i(iJ), MinimalEncoder.this.d)) {
                iJ++;
            }
            while (iJ > i && com.google.zxing.qrcode.encoder.a.v(iD, tbo.i(iJ - 1), MinimalEncoder.this.d)) {
                iJ--;
            }
            this.b = tbo.i(iJ);
        }

        public void b(ul1 ul1Var) throws WriterException {
            Iterator<a> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().d(ul1Var);
            }
        }

        public int c() {
            return d(this.b);
        }

        public final int d(tbo tboVar) {
            Iterator<a> it = this.a.iterator();
            int iF = 0;
            while (it.hasNext()) {
                iF += it.next().f(tboVar);
            }
            return iF;
        }

        public tbo e() {
            return this.b;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            a aVar = null;
            for (a aVar2 : this.a) {
                if (aVar != null) {
                    sb.append(Consistents.CONTACT_DOS);
                }
                sb.append(aVar2.toString());
                aVar = aVar2;
            }
            return sb.toString();
        }
    }

    public MinimalEncoder(String str, Charset charset, boolean z, ErrorCorrectionLevel errorCorrectionLevel) {
        this.a = str;
        this.b = z;
        this.c = new gp6(str, charset, -1);
        this.d = errorCorrectionLevel;
    }

    public static c i(String str, tbo tboVar, Charset charset, boolean z, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        return new MinimalEncoder(str, charset, z, errorCorrectionLevel).h(tboVar);
    }

    public static int k(Mode mode) {
        int i;
        if (mode == null || (i = a.b[mode.ordinal()]) == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        throw new IllegalStateException("Illegal mode " + mode);
    }

    public static tbo l(VersionSize versionSize) {
        int i = a.a[versionSize.ordinal()];
        return i != 1 ? i != 2 ? tbo.i(40) : tbo.i(26) : tbo.i(9);
    }

    public static VersionSize m(tbo tboVar) {
        return tboVar.j() <= 9 ? VersionSize.SMALL : tboVar.j() <= 26 ? VersionSize.MEDIUM : VersionSize.LARGE;
    }

    public static boolean n(char c2) {
        return com.google.zxing.qrcode.encoder.a.p(c2) != -1;
    }

    public static boolean o(char c2) {
        return com.google.zxing.qrcode.encoder.a.s(String.valueOf(c2));
    }

    public static boolean p(char c2) {
        return c2 >= '0' && c2 <= '9';
    }

    public void e(b[][][] bVarArr, int i, b bVar) {
        b[] bVarArr2 = bVarArr[i + bVar.d][bVar.c];
        int iK = k(bVar.a);
        b bVar2 = bVarArr2[iK];
        if (bVar2 == null || bVar2.f > bVar.f) {
            bVarArr2[iK] = bVar;
        }
    }

    public void f(tbo tboVar, b[][][] bVarArr, int i, b bVar) {
        int i2;
        int iF = this.c.f();
        int iE = this.c.e();
        if (iE < 0 || !this.c.a(this.a.charAt(i), iE)) {
            iE = 0;
        } else {
            iF = iE + 1;
        }
        int i3 = iF;
        for (int i4 = iE; i4 < i3; i4++) {
            if (this.c.a(this.a.charAt(i), i4)) {
                e(bVarArr, i, new b(this, Mode.BYTE, i, i4, 1, bVar, tboVar, null));
            }
        }
        Mode mode = Mode.KANJI;
        if (g(mode, this.a.charAt(i))) {
            e(bVarArr, i, new b(this, mode, i, 0, 1, bVar, tboVar, null));
        }
        int length = this.a.length();
        Mode mode2 = Mode.ALPHANUMERIC;
        int i5 = 2;
        if (g(mode2, this.a.charAt(i))) {
            int i6 = i + 1;
            e(bVarArr, i, new b(this, mode2, i, 0, (i6 >= length || !g(mode2, this.a.charAt(i6))) ? 1 : 2, bVar, tboVar, null));
        }
        Mode mode3 = Mode.NUMERIC;
        if (g(mode3, this.a.charAt(i))) {
            int i7 = i + 1;
            if (i7 >= length || !g(mode3, this.a.charAt(i7))) {
                i2 = 1;
            } else {
                int i8 = i + 2;
                if (i8 < length && g(mode3, this.a.charAt(i8))) {
                    i5 = 3;
                }
                i2 = i5;
            }
            e(bVarArr, i, new b(this, mode3, i, 0, i2, bVar, tboVar, null));
        }
    }

    public boolean g(Mode mode, char c2) {
        int i = a.b[mode.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i == 4 : p(c2) : n(c2) : o(c2);
    }

    public c h(tbo tboVar) throws WriterException {
        if (tboVar != null) {
            c cVarJ = j(tboVar);
            if (com.google.zxing.qrcode.encoder.a.v(cVarJ.c(), l(m(cVarJ.e())), this.d)) {
                return cVarJ;
            }
            throw new WriterException("Data too big for version" + tboVar);
        }
        tbo[] tboVarArr = {l(VersionSize.SMALL), l(VersionSize.MEDIUM), l(VersionSize.LARGE)};
        c[] cVarArr = {j(tboVarArr[0]), j(tboVarArr[1]), j(tboVarArr[2])};
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 3; i3++) {
            int iC = cVarArr[i3].c();
            if (com.google.zxing.qrcode.encoder.a.v(iC, tboVarArr[i3], this.d) && iC < i) {
                i2 = i3;
                i = iC;
            }
        }
        if (i2 >= 0) {
            return cVarArr[i2];
        }
        throw new WriterException("Data too big for any version");
    }

    public c j(tbo tboVar) throws WriterException {
        int length = this.a.length();
        b[][][] bVarArr = (b[][][]) Array.newInstance((Class<?>) b.class, length + 1, this.c.f(), 4);
        f(tboVar, bVarArr, 0, null);
        for (int i = 1; i <= length; i++) {
            for (int i2 = 0; i2 < this.c.f(); i2++) {
                for (int i3 = 0; i3 < 4; i3++) {
                    b bVar = bVarArr[i][i2][i3];
                    if (bVar != null && i < length) {
                        f(tboVar, bVarArr, i, bVar);
                    }
                }
            }
        }
        int i4 = -1;
        int i5 = Integer.MAX_VALUE;
        int i6 = -1;
        for (int i7 = 0; i7 < this.c.f(); i7++) {
            for (int i8 = 0; i8 < 4; i8++) {
                b bVar2 = bVarArr[length][i7][i8];
                if (bVar2 != null && bVar2.f < i5) {
                    i5 = bVar2.f;
                    i4 = i7;
                    i6 = i8;
                }
            }
        }
        if (i4 >= 0) {
            return new c(tboVar, bVarArr[length][i4][i6]);
        }
        throw new WriterException("Internal error: failed to encode \"" + this.a + "\"");
    }
}
