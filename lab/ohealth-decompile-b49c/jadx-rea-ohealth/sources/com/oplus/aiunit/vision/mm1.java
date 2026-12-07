package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.v8n;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class mm1 implements dc6 {
    public final a i;
    public bn0<e9n> j;
    public final om1 k;
    public boolean l;
    public boolean m;
    public boolean n;

    public static class a {
        public String a;
        public String[] b;
        public rm7 c;
        public boolean d;
        public float e;
        public float f;
        public float g;
        public float h;
        public float i;
        public float k;
        public float l;
        public float m;
        public boolean q;
        public b s;
        public float t;
        public float j = 1.0f;
        public float n = 1.0f;
        public float o = 1.0f;
        public float p = 1.0f;
        public final b[][] r = new b[128][];
        public float u = 1.0f;
        public char[] v = {'x', 'e', 'a', 'o', 'n', 's', 'r', 'c', AbstractJsonLexerKt.UNICODE_ESC, 'm', 'v', 'w', 'z'};
        public char[] w = {'M', 'N', 'B', 'D', 'C', 'E', 'F', 'K', 'A', 'G', 'H', 'I', 'J', 'L', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

        public a(rm7 rm7Var, boolean z) throws Throwable {
            this.c = rm7Var;
            this.d = z;
            e(rm7Var, z);
        }

        public b a() {
            for (b[] bVarArr : this.r) {
                if (bVarArr != null) {
                    for (b bVar : bVarArr) {
                        if (bVar != null && bVar.e != 0 && bVar.d != 0) {
                            return bVar;
                        }
                    }
                }
            }
            throw new GdxRuntimeException("No glyphs found.");
        }

        public b b(char c) {
            b[] bVarArr = this.r[c / 512];
            if (bVarArr != null) {
                return bVarArr[c & 511];
            }
            return null;
        }

        public String c(int i) {
            return this.b[i];
        }

        public String[] d() {
            return this.b;
        }

        public void e(rm7 rm7Var, boolean z) throws Throwable {
            int iMax;
            String line;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            BufferedReader bufferedReader;
            float f7;
            BufferedReader bufferedReader2;
            float f8;
            int i;
            String str;
            if (this.b != null) {
                throw new IllegalStateException("Already loaded.");
            }
            this.a = rm7Var.h();
            BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(rm7Var.m()), 512);
            try {
                try {
                    String line2 = bufferedReader3.readLine();
                    try {
                        if (line2 == null) {
                            throw new GdxRuntimeException("File is empty.");
                        }
                        String strSubstring = line2.substring(line2.indexOf("padding=") + 8);
                        boolean z2 = false;
                        if (strSubstring.substring(0, strSubstring.indexOf(32)).split(Consistents.CONTACT_DOS, 4).length != 4) {
                            throw new GdxRuntimeException("Invalid padding.");
                        }
                        this.e = Integer.parseInt(r2[0]);
                        boolean z3 = true;
                        this.f = Integer.parseInt(r2[1]);
                        this.g = Integer.parseInt(r2[2]);
                        this.h = Integer.parseInt(r2[3]);
                        float f9 = this.e + this.g;
                        String line3 = bufferedReader3.readLine();
                        if (line3 == null) {
                            throw new GdxRuntimeException("Missing common header.");
                        }
                        String[] strArrSplit = line3.split(" ", 9);
                        if (strArrSplit.length < 3) {
                            throw new GdxRuntimeException("Invalid common header.");
                        }
                        if (!strArrSplit[1].startsWith("lineHeight=")) {
                            throw new GdxRuntimeException("Missing: lineHeight");
                        }
                        this.i = Integer.parseInt(strArrSplit[1].substring(11));
                        if (!strArrSplit[2].startsWith("base=")) {
                            throw new GdxRuntimeException("Missing: base");
                        }
                        float f10 = Integer.parseInt(strArrSplit[2].substring(5));
                        if (strArrSplit.length < 6 || (str = strArrSplit[5]) == null || !str.startsWith("pages=")) {
                            iMax = 1;
                        } else {
                            try {
                                iMax = Math.max(1, Integer.parseInt(strArrSplit[5].substring(6)));
                            } catch (NumberFormatException unused) {
                            }
                        }
                        this.b = new String[iMax];
                        for (int i2 = 0; i2 < iMax; i2++) {
                            String line4 = bufferedReader3.readLine();
                            if (line4 == null) {
                                throw new GdxRuntimeException("Missing additional page definitions.");
                            }
                            Matcher matcher = Pattern.compile(".*id=(\\d+)").matcher(line4);
                            if (matcher.find()) {
                                String strGroup = matcher.group(1);
                                try {
                                    if (Integer.parseInt(strGroup) != i2) {
                                        throw new GdxRuntimeException("Page IDs must be indices starting at 0: " + strGroup);
                                    }
                                } catch (NumberFormatException e) {
                                    throw new GdxRuntimeException("Invalid page id: " + strGroup, e);
                                }
                            }
                            Matcher matcher2 = Pattern.compile(".*file=\"?([^\"]+)\"?").matcher(line4);
                            if (!matcher2.find()) {
                                throw new GdxRuntimeException("Missing: file");
                            }
                            this.b[i2] = rm7Var.i().a(matcher2.group(1)).j().replaceAll("\\\\", "/");
                        }
                        float f11 = 0.0f;
                        this.l = 0.0f;
                        while (true) {
                            String line5 = bufferedReader3.readLine();
                            if (line5 == null || line5.startsWith("kernings ") || line5.startsWith("metrics ")) {
                                break;
                            }
                            BufferedReader bufferedReader4 = bufferedReader3;
                            float f12 = f9;
                            if (line5.startsWith("char ")) {
                                b bVar = new b();
                                StringTokenizer stringTokenizer = new StringTokenizer(line5, " =");
                                stringTokenizer.nextToken();
                                stringTokenizer.nextToken();
                                int i3 = Integer.parseInt(stringTokenizer.nextToken());
                                if (i3 <= 0) {
                                    this.s = bVar;
                                } else if (i3 <= 65535) {
                                    f(i3, bVar);
                                }
                                bVar.a = i3;
                                stringTokenizer.nextToken();
                                bVar.b = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                bVar.c = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                bVar.d = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                bVar.e = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                bVar.j = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                if (z) {
                                    bVar.k = Integer.parseInt(stringTokenizer.nextToken());
                                } else {
                                    bVar.k = -(bVar.e + Integer.parseInt(stringTokenizer.nextToken()));
                                }
                                stringTokenizer.nextToken();
                                bVar.l = Integer.parseInt(stringTokenizer.nextToken());
                                if (stringTokenizer.hasMoreTokens()) {
                                    stringTokenizer.nextToken();
                                }
                                if (stringTokenizer.hasMoreTokens()) {
                                    try {
                                        bVar.n = Integer.parseInt(stringTokenizer.nextToken());
                                    } catch (NumberFormatException unused2) {
                                    }
                                }
                                if (bVar.d > 0 && bVar.e > 0) {
                                    this.l = Math.min(bVar.k + f10, this.l);
                                }
                            }
                            bufferedReader3 = bufferedReader4;
                            f9 = f12;
                            z2 = false;
                        }
                        this.l += this.g;
                        while (true) {
                            line = bufferedReader3.readLine();
                            if (line == null || !line.startsWith("kerning ")) {
                                break;
                            }
                            BufferedReader bufferedReader5 = bufferedReader3;
                            float f13 = f9;
                            StringTokenizer stringTokenizer2 = new StringTokenizer(line, " =");
                            stringTokenizer2.nextToken();
                            stringTokenizer2.nextToken();
                            int i4 = Integer.parseInt(stringTokenizer2.nextToken());
                            stringTokenizer2.nextToken();
                            int i5 = Integer.parseInt(stringTokenizer2.nextToken());
                            if (i4 >= 0 && i4 <= 65535 && i5 >= 0 && i5 <= 65535) {
                                b bVarB = b((char) i4);
                                stringTokenizer2.nextToken();
                                int i6 = Integer.parseInt(stringTokenizer2.nextToken());
                                if (bVarB != null) {
                                    bVarB.a(i5, i6);
                                }
                            }
                            bufferedReader3 = bufferedReader5;
                            f9 = f13;
                            z2 = false;
                        }
                        if (line == null || !line.startsWith("metrics ")) {
                            z3 = z2;
                            f = 0.0f;
                            f2 = 0.0f;
                            f3 = 0.0f;
                            f4 = 0.0f;
                            f5 = 0.0f;
                            f6 = 0.0f;
                        } else {
                            StringTokenizer stringTokenizer3 = new StringTokenizer(line, " =");
                            stringTokenizer3.nextToken();
                            stringTokenizer3.nextToken();
                            float f14 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f2 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f3 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f4 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f5 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f6 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f = Float.parseFloat(stringTokenizer3.nextToken());
                            f11 = f14;
                        }
                        b bVarB2 = b(' ');
                        if (bVarB2 == null) {
                            bVarB2 = new b();
                            bVarB2.a = 32;
                            b bVarB3 = b('l');
                            if (bVarB3 == null) {
                                bVarB3 = a();
                            }
                            bVarB2.l = bVarB3.l;
                            f(32, bVarB2);
                        }
                        if (bVarB2.d == 0) {
                            float f15 = this.h;
                            bVarB2.d = (int) (bVarB2.l + f15 + this.f);
                            bVarB2.j = (int) (-f15);
                        }
                        this.t = bVarB2.l;
                        b bVarA = null;
                        for (char c : this.v) {
                            bVarA = b(c);
                            if (bVarA != null) {
                                break;
                            }
                        }
                        if (bVarA == null) {
                            bVarA = a();
                        }
                        this.u = bVarA.e - f9;
                        b bVarB4 = null;
                        for (char c2 : this.w) {
                            bVarB4 = b(c2);
                            if (bVarB4 != null) {
                                break;
                            }
                        }
                        if (bVarB4 == null) {
                            b[][] bVarArr = this.r;
                            int length = bVarArr.length;
                            int i7 = 0;
                            while (i7 < length) {
                                b[] bVarArr2 = bVarArr[i7];
                                if (bVarArr2 == null) {
                                    bufferedReader2 = bufferedReader3;
                                    f8 = f9;
                                } else {
                                    bufferedReader2 = bufferedReader3;
                                    int length2 = bVarArr2.length;
                                    f8 = f9;
                                    int i8 = 0;
                                    while (i8 < length2) {
                                        int i9 = length2;
                                        b bVar2 = bVarArr2[i8];
                                        if (bVar2 != null) {
                                            i = i8;
                                            int i10 = bVar2.e;
                                            if (i10 != 0 && bVar2.d != 0) {
                                                this.j = Math.max(this.j, i10);
                                            }
                                        } else {
                                            i = i8;
                                        }
                                        i8 = i + 1;
                                        length2 = i9;
                                    }
                                }
                                i7++;
                                bufferedReader3 = bufferedReader2;
                                f9 = f8;
                            }
                            bufferedReader = bufferedReader3;
                            f7 = f9;
                        } else {
                            bufferedReader = bufferedReader3;
                            f7 = f9;
                            this.j = bVarB4.e;
                        }
                        float f16 = this.j - f7;
                        this.j = f16;
                        float f17 = f10 - f16;
                        this.k = f17;
                        float f18 = -this.i;
                        this.m = f18;
                        if (z) {
                            this.k = -f17;
                            this.m = -f18;
                        }
                        if (z3) {
                            this.k = f11;
                            this.l = f2;
                            this.m = f3;
                            this.j = f4;
                            this.i = f5;
                            this.t = f6;
                            this.u = f;
                        }
                        ygl.a(bufferedReader);
                    } catch (Exception e2) {
                        e = e2;
                        throw new GdxRuntimeException("Error loading font file: " + rm7Var, e);
                    }
                } catch (Throwable th) {
                    th = th;
                    ygl.a(bufferedReader3);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                ygl.a(bufferedReader3);
                throw th;
            }
        }

        public void f(int i, b bVar) {
            b[][] bVarArr = this.r;
            int i2 = i / 512;
            b[] bVarArr2 = bVarArr[i2];
            if (bVarArr2 == null) {
                bVarArr2 = new b[512];
                bVarArr[i2] = bVarArr2;
            }
            bVarArr2[i & 511] = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x006c A[PHI: r1 r11
  0x006c: PHI (r1v4 float) = (r1v3 float), (r1v22 float) binds: [B:7:0x004a, B:12:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x006c: PHI (r11v1 float) = (r11v0 float), (r11v6 float) binds: [B:7:0x004a, B:12:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void g(b bVar, e9n e9nVar) {
            float f;
            float f2;
            Texture textureF = e9nVar.f();
            float fD = 1.0f / textureF.D();
            float fA = 1.0f / textureF.A();
            float f3 = e9nVar.b;
            float f4 = e9nVar.c;
            float fC = e9nVar.c();
            float fB = e9nVar.b();
            float f5 = 0.0f;
            if (e9nVar instanceof v8n.a) {
                v8n.a aVar = (v8n.a) e9nVar;
                f = aVar.j;
                f2 = (aVar.o - aVar.m) - aVar.k;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            int i = bVar.b;
            float f6 = i;
            int i2 = bVar.d;
            float f7 = i + i2;
            int i3 = bVar.c;
            float f8 = i3;
            int i4 = bVar.e;
            float f9 = i3 + i4;
            if (f > 0.0f) {
                f6 -= f;
                if (f6 < 0.0f) {
                    bVar.d = (int) (i2 + f6);
                    bVar.j = (int) (bVar.j - f6);
                    f6 = 0.0f;
                }
                f7 -= f;
                if (f7 > fC) {
                    bVar.d = (int) (bVar.d - (f7 - fC));
                } else {
                    fC = f7;
                }
            }
            if (f2 > 0.0f) {
                float f10 = f8 - f2;
                if (f10 < 0.0f) {
                    int i5 = (int) (i4 + f10);
                    bVar.e = i5;
                    if (i5 < 0) {
                        bVar.e = 0;
                    }
                } else {
                    f5 = f10;
                }
                f9 -= f2;
                if (f9 > fB) {
                    float f11 = f9 - fB;
                    bVar.e = (int) (bVar.e - f11);
                    bVar.k = (int) (bVar.k + f11);
                    f8 = f5;
                } else {
                    f8 = f5;
                    fB = f9;
                }
            } else {
                fB = f9;
            }
            bVar.f = (f6 * fD) + f3;
            bVar.h = f3 + (fC * fD);
            if (this.d) {
                bVar.g = (f8 * fA) + f4;
                bVar.i = f4 + (fB * fA);
            } else {
                bVar.i = (f8 * fA) + f4;
                bVar.g = f4 + (fB * fA);
            }
        }

        public void h(float f) {
            i(f, f);
        }

        public void i(float f, float f2) {
            if (f == 0.0f) {
                throw new IllegalArgumentException("scaleX cannot be 0.");
            }
            if (f2 == 0.0f) {
                throw new IllegalArgumentException("scaleY cannot be 0.");
            }
            float f3 = f / this.o;
            float f4 = f2 / this.p;
            this.i *= f4;
            this.t *= f3;
            this.u *= f4;
            this.j *= f4;
            this.k *= f4;
            this.l *= f4;
            this.m *= f4;
            this.h *= f3;
            this.f *= f3;
            this.e *= f4;
            this.g *= f4;
            this.o = f;
            this.p = f2;
        }

        public String toString() {
            String str = this.a;
            return str != null ? str : super.toString();
        }
    }

    public static class b {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public float f;
        public float g;
        public float h;
        public float i;
        public int j;
        public int k;
        public int l;
        public byte[][] m;
        public int n = 0;

        public void a(int i, int i2) {
            if (this.m == null) {
                this.m = new byte[128][];
            }
            byte[][] bArr = this.m;
            int i3 = i >>> 9;
            byte[] bArr2 = bArr[i3];
            if (bArr2 == null) {
                bArr2 = new byte[512];
                bArr[i3] = bArr2;
            }
            bArr2[i & 511] = (byte) i2;
        }

        public String toString() {
            return Character.toString((char) this.a);
        }
    }

    public mm1() {
        this(ec8.e.e("com/badlogic/gdx/utils/lsans-15.fnt"), ec8.e.e("com/badlogic/gdx/utils/lsans-15.png"), false, true);
    }

    public float b() {
        return this.i.j;
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        if (!this.n) {
            return;
        }
        int i = 0;
        while (true) {
            bn0<e9n> bn0Var = this.j;
            if (i >= bn0Var.j) {
                return;
            }
            bn0Var.get(i).f().dispose();
            i++;
        }
    }

    public a h() {
        return this.i;
    }

    public void m(a aVar) {
        for (b[] bVarArr : aVar.r) {
            if (bVarArr != null) {
                for (b bVar : bVarArr) {
                    if (bVar != null) {
                        aVar.g(bVar, this.j.get(bVar.n));
                    }
                }
            }
        }
        b bVar2 = aVar.s;
        if (bVar2 != null) {
            aVar.g(bVar2, this.j.get(bVar2.n));
        }
    }

    public om1 n() {
        return new om1(this, this.m);
    }

    public void o(boolean z) {
        this.m = z;
        this.k.a(z);
    }

    public String toString() {
        String str = this.i.a;
        return str != null ? str : super.toString();
    }

    public mm1(rm7 rm7Var, e9n e9nVar) {
        this(rm7Var, e9nVar, false);
    }

    public mm1(rm7 rm7Var, e9n e9nVar, boolean z) {
        this(new a(rm7Var, z), e9nVar, true);
    }

    public mm1(rm7 rm7Var, boolean z) {
        this(new a(rm7Var, z), (e9n) null, true);
    }

    public mm1(rm7 rm7Var, rm7 rm7Var2, boolean z) {
        this(rm7Var, rm7Var2, z, true);
    }

    public mm1(rm7 rm7Var, rm7 rm7Var2, boolean z, boolean z2) {
        this(new a(rm7Var, z), new e9n(new Texture(rm7Var2, false)), z2);
        this.n = true;
    }

    public mm1(a aVar, e9n e9nVar, boolean z) {
        this(aVar, (bn0<e9n>) (e9nVar != null ? bn0.o(e9nVar) : null), z);
    }

    public mm1(a aVar, bn0<e9n> bn0Var, boolean z) {
        rm7 rm7VarC;
        this.l = aVar.d;
        this.i = aVar;
        this.m = z;
        if (bn0Var != null && bn0Var.j != 0) {
            this.j = bn0Var;
            this.n = false;
        } else {
            String[] strArr = aVar.b;
            if (strArr != null) {
                int length = strArr.length;
                this.j = new bn0<>(length);
                for (int i = 0; i < length; i++) {
                    rm7 rm7Var = aVar.c;
                    if (rm7Var == null) {
                        rm7VarC = ec8.e.a(aVar.b[i]);
                    } else {
                        rm7VarC = ec8.e.c(aVar.b[i], rm7Var.t());
                    }
                    this.j.a(new e9n(new Texture(rm7VarC, false)));
                }
                this.n = true;
            } else {
                throw new IllegalArgumentException("If no regions are specified, the font data must have an images path.");
            }
        }
        this.k = n();
        m(aVar);
    }
}
