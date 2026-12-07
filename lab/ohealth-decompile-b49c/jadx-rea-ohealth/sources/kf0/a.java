package kf0;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.language.Soundex;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes6.dex */
public class a implements XmlPullParser {
    public static final char[] k0 = {'v', 'e', 'r', 's', 'i', 'o', 'n'};
    public static final char[] l0 = {'n', 'c', 'o', 'd', 'i', 'n', 'g'};
    public static final char[] m0 = {'t', 'a', 'n', 'd', 'a', 'l', 'o', 'n', 'e'};
    public static final char[] n0 = {'y', 'e', 's'};
    public static final char[] o0 = {'n', 'o'};
    public static boolean[] p0 = new boolean[1024];
    public static boolean[] q0 = new boolean[1024];
    public String[] A;
    public int B;
    public String[] C;
    public char[][] D;
    public int[] E;
    public char[][] F;
    public String[] G;
    public Reader H;
    public String I;
    public int J = 95;
    public char[] K;
    public int L;
    public boolean M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public char[] T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a;
    public boolean a0;
    public boolean b;
    public boolean b0;
    public boolean c;
    public boolean c0;
    public int d;
    public boolean d0;
    public int e;
    public String e0;
    public boolean f;
    public String f0;
    public boolean g;
    public String g0;
    public int h;
    public Boolean h0;
    public boolean i;
    public String i0;
    public int j;
    public char[] j0;
    public char[][] k;
    public int[] l;
    public int[] m;
    public String[] n;
    public String[] o;
    public String[] p;
    public int[] q;
    public int r;
    public String[] s;
    public int[] t;
    public String[] u;
    public String[] v;
    public String[] w;
    public int x;
    public String[] y;
    public int[] z;

    static {
        J(AbstractJsonLexerKt.COLON);
        for (char c = 'A'; c <= 'Z'; c = (char) (c + 1)) {
            J(c);
        }
        J('_');
        for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
            J(c2);
        }
        for (char c3 = 192; c3 <= 767; c3 = (char) (c3 + 1)) {
            J(c3);
        }
        for (char c4 = 880; c4 <= 893; c4 = (char) (c4 + 1)) {
            J(c4);
        }
        for (char c5 = 895; c5 < 1024; c5 = (char) (c5 + 1)) {
            J(c5);
        }
        I(Soundex.SILENT_MARKER);
        I('.');
        for (char c6 = '0'; c6 <= '9'; c6 = (char) (c6 + 1)) {
            I(c6);
        }
        I(Typography.middleDot);
        for (char c7 = 768; c7 <= 879; c7 = (char) (c7 + 1)) {
            I(c7);
        }
    }

    public a() {
        char[] cArr = new char[Runtime.getRuntime().freeMemory() > 1000000 ? 8192 : 256];
        this.K = cArr;
        this.L = (this.J * cArr.length) / 100;
        this.T = new char[Runtime.getRuntime().freeMemory() <= 1000000 ? 64 : 8192];
        this.j0 = new char[1];
    }

    public static final void I(char c) {
        q0[c] = true;
    }

    public static final void J(char c) {
        p0[c] = true;
        I(c);
    }

    public static final int f(char[] cArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = (cArr[i] << 7) + cArr[(i + i2) - 1];
        if (i2 > 16) {
            i3 = (i3 << 7) + cArr[(i2 / 4) + i];
        }
        return i2 > 8 ? (i3 << 7) + cArr[i + (i2 / 2)] : i3;
    }

    public static int h(int i, char[] cArr, int i2, int i3) {
        if (i2 < i) {
            return i > i3 ? i3 : i;
        }
        if (i3 - i2 > 65) {
            i2 = i3 - 10;
        }
        int i4 = i2 + 1;
        while (true) {
            i4--;
            if (i4 <= i || i3 - i4 > 65 || (cArr[i4] == '<' && i2 - i4 > 10)) {
                break;
            }
        }
        return i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x028b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d8 A[LOOP:5: B:83:0x01d8->B:89:0x01ee, LOOP_START, PHI: r1
  0x01d8: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:36:0x00da, B:89:0x01ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A() throws XmlPullParserException, IOException {
        String strO;
        this.j++;
        int i = this.Q;
        this.R = i - 2;
        this.i = false;
        this.r = 0;
        int i2 = (i - 1) + this.N;
        if (this.K[i - 1] == ':' && this.b) {
            throw new XmlPullParserException("when namespaces processing enabled colon can not be at element name start", this, null);
        }
        int i3 = -1;
        while (true) {
            char cN = n();
            if (!i(cN)) {
                b();
                int i4 = this.Q - 1;
                int i5 = this.N;
                int i6 = i4 - (i2 - i5);
                char[][] cArr = this.k;
                int i7 = this.j;
                char[] cArr2 = cArr[i7];
                if (cArr2 == null || cArr2.length < i6) {
                    cArr[i7] = new char[i6 * 2];
                }
                System.arraycopy(this.K, i2 - i5, cArr[i7], 0, i6);
                int[] iArr = this.l;
                int i8 = this.j;
                iArr[i8] = i6;
                this.m[i8] = this.d;
                if (!this.b) {
                    this.n[i8] = o(this.K, i2 - this.N, i6);
                } else {
                    if (i3 != -1) {
                        String[] strArr = this.o;
                        strO = o(this.K, i2 - this.N, i3 - i2);
                        strArr[i8] = strO;
                        String[] strArr2 = this.n;
                        int i9 = this.j;
                        char[] cArr3 = this.K;
                        int i10 = this.N;
                        strArr2[i9] = o(cArr3, (i3 + 1) - i10, (this.Q - 2) - (i3 - i10));
                        while (true) {
                            if (!k(cN)) {
                                cN = n();
                            } else {
                                if (cN == '>') {
                                    break;
                                }
                                if (cN == '/') {
                                    if (this.i) {
                                        throw new XmlPullParserException("repeated / in tag declaration", this, null);
                                    }
                                    this.i = true;
                                    char cN2 = n();
                                    if (cN2 != '>') {
                                        StringBuffer stringBuffer = new StringBuffer();
                                        stringBuffer.append("expected > to end empty tag not ");
                                        stringBuffer.append(D(cN2));
                                        throw new XmlPullParserException(stringBuffer.toString(), this, null);
                                    }
                                } else {
                                    if (!j(cN)) {
                                        StringBuffer stringBuffer2 = new StringBuffer();
                                        stringBuffer2.append("start tag unexpected character ");
                                        stringBuffer2.append(D(cN));
                                        throw new XmlPullParserException(stringBuffer2.toString(), this, null);
                                    }
                                    r();
                                    cN = n();
                                }
                            }
                        }
                        if (this.b) {
                            for (int i11 = 1; i11 < this.r; i11++) {
                                for (int i12 = 0; i12 < i11; i12++) {
                                    if (this.a) {
                                        Object[] objArr = this.s;
                                        if (!objArr[i12].equals(objArr[i11])) {
                                            if (!this.a) {
                                                int[] iArr2 = this.t;
                                                if (iArr2[i12] == iArr2[i11]) {
                                                    Object[] objArr2 = this.s;
                                                    if (!objArr2[i12].equals(objArr2[i11])) {
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                    String[] strArr3 = this.s;
                                    String str = strArr3[i12];
                                    String str2 = strArr3[i11];
                                    StringBuffer stringBuffer3 = new StringBuffer();
                                    stringBuffer3.append("duplicated attributes ");
                                    stringBuffer3.append(str);
                                    stringBuffer3.append(" and ");
                                    stringBuffer3.append(str2);
                                    throw new XmlPullParserException(stringBuffer3.toString(), this, null);
                                }
                            }
                        } else {
                            String namespace = getNamespace(strO);
                            if (namespace == null) {
                                if (strO != null) {
                                    StringBuffer stringBuffer4 = new StringBuffer();
                                    stringBuffer4.append("could not determine namespace bound to element prefix ");
                                    stringBuffer4.append(strO);
                                    throw new XmlPullParserException(stringBuffer4.toString(), this, null);
                                }
                                namespace = "";
                            }
                            this.p[this.j] = namespace;
                            for (int i13 = 0; i13 < this.r; i13++) {
                                String str3 = this.u[i13];
                                if (str3 != null) {
                                    String namespace2 = getNamespace(str3);
                                    if (namespace2 == null) {
                                        StringBuffer stringBuffer5 = new StringBuffer();
                                        stringBuffer5.append("could not determine namespace bound to attribute prefix ");
                                        stringBuffer5.append(str3);
                                        throw new XmlPullParserException(stringBuffer5.toString(), this, null);
                                    }
                                    this.v[i13] = namespace2;
                                } else {
                                    this.v[i13] = "";
                                }
                            }
                            for (int i14 = 1; i14 < this.r; i14++) {
                                for (int i15 = 0; i15 < i14; i15++) {
                                    String[] strArr4 = this.v;
                                    if (strArr4[i15] == strArr4[i14]) {
                                        if (this.a) {
                                            Object[] objArr3 = this.s;
                                            if (!objArr3[i15].equals(objArr3[i14])) {
                                            }
                                            String string = this.s[i15];
                                            if (this.v[i15] != null) {
                                                StringBuffer stringBuffer6 = new StringBuffer();
                                                stringBuffer6.append(this.v[i15]);
                                                stringBuffer6.append(":");
                                                stringBuffer6.append(string);
                                                string = stringBuffer6.toString();
                                            }
                                            String string2 = this.s[i14];
                                            if (this.v[i14] != null) {
                                                StringBuffer stringBuffer7 = new StringBuffer();
                                                stringBuffer7.append(this.v[i14]);
                                                stringBuffer7.append(":");
                                                stringBuffer7.append(string2);
                                                string2 = stringBuffer7.toString();
                                            }
                                            StringBuffer stringBuffer8 = new StringBuffer();
                                            stringBuffer8.append("duplicated attributes ");
                                            stringBuffer8.append(string);
                                            stringBuffer8.append(" and ");
                                            stringBuffer8.append(string2);
                                            throw new XmlPullParserException(stringBuffer8.toString(), this, null);
                                        }
                                        if (this.a) {
                                            continue;
                                        } else {
                                            int[] iArr3 = this.t;
                                            if (iArr3[i15] == iArr3[i14]) {
                                                Object[] objArr4 = this.s;
                                                if (objArr4[i15].equals(objArr4[i14])) {
                                                    String string3 = this.s[i15];
                                                    if (this.v[i15] != null) {
                                                    }
                                                    String string22 = this.s[i14];
                                                    if (this.v[i14] != null) {
                                                    }
                                                    StringBuffer stringBuffer82 = new StringBuffer();
                                                    stringBuffer82.append("duplicated attributes ");
                                                    stringBuffer82.append(string3);
                                                    stringBuffer82.append(" and ");
                                                    stringBuffer82.append(string22);
                                                    throw new XmlPullParserException(stringBuffer82.toString(), this, null);
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        this.q[this.j] = this.x;
                        this.S = this.Q;
                        this.h = 2;
                        return 2;
                    }
                    this.o[i8] = null;
                    this.n[i8] = o(this.K, i2 - this.N, i6);
                }
                strO = null;
                while (true) {
                    if (!k(cN)) {
                    }
                }
                if (this.b) {
                }
                this.q[this.j] = this.x;
                this.S = this.Q;
                this.h = 2;
                return 2;
            }
            if (cN == ':' && this.b) {
                if (i3 != -1) {
                    throw new XmlPullParserException("only one colon is allowed in name of element when namespaces are enabled", this, null);
                }
                i3 = (this.Q - 1) + this.N;
            }
        }
    }

    public void B(char c) throws XmlPullParserException, IOException {
        this.M = true;
        this.O = 0;
        char cK = K(F(K(c), k0));
        if (cK != '=') {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("expected equals sign (=) after version and not ");
            stringBuffer.append(D(cK));
            throw new XmlPullParserException(stringBuffer.toString(), this, null);
        }
        char cK2 = K(n());
        if (cK2 != '\'' && cK2 != '\"') {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("expected apostrophe (') or quotation mark (\") after version and not ");
            stringBuffer2.append(D(cK2));
            throw new XmlPullParserException(stringBuffer2.toString(), this, null);
        }
        int i = this.Q;
        char cN = n();
        while (cN != cK2) {
            if ((cN < 'a' || cN > 'z') && ((cN < 'A' || cN > 'Z') && !((cN >= '0' && cN <= '9') || cN == '_' || cN == '.' || cN == ':' || cN == '-'))) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("<?xml version value expected to be in ([a-zA-Z0-9_.:] | '-') not ");
                stringBuffer3.append(D(cN));
                throw new XmlPullParserException(stringBuffer3.toString(), this, null);
            }
            cN = n();
        }
        C(i, this.Q - 1);
        this.M = false;
    }

    public void C(int i, int i2) throws XmlPullParserException, IOException {
        char cF;
        int i3 = i2 - i;
        if (i3 == 3) {
            char[] cArr = this.K;
            if (cArr[i] == '1' && cArr[i + 1] == '.') {
                char c = '0';
                if (cArr[i + 2] == '0') {
                    this.g0 = o(cArr, i, i3);
                    char cK = K(n());
                    if (cK == 'e') {
                        char cK2 = K(F(n(), l0));
                        if (cK2 != '=') {
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append("expected equals sign (=) after encoding and not ");
                            stringBuffer.append(D(cK2));
                            throw new XmlPullParserException(stringBuffer.toString(), this, null);
                        }
                        char cK3 = K(n());
                        if (cK3 != '\'' && cK3 != '\"') {
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("expected apostrophe (') or quotation mark (\") after encoding and not ");
                            stringBuffer2.append(D(cK3));
                            throw new XmlPullParserException(stringBuffer2.toString(), this, null);
                        }
                        int i4 = this.Q;
                        char cN = n();
                        if ((cN < 'a' || cN > 'z') && (cN < 'A' || cN > 'Z')) {
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append("<?xml encoding name expected to start with [A-Za-z] not ");
                            stringBuffer3.append(D(cN));
                            throw new XmlPullParserException(stringBuffer3.toString(), this, null);
                        }
                        char cN2 = n();
                        while (cN2 != cK3) {
                            if ((cN2 < 'a' || cN2 > 'z') && ((cN2 < 'A' || cN2 > 'Z') && !((cN2 >= c && cN2 <= '9') || cN2 == '.' || cN2 == '_' || cN2 == '-'))) {
                                StringBuffer stringBuffer4 = new StringBuffer();
                                stringBuffer4.append("<?xml encoding value expected to be in ([A-Za-z0-9._] | '-') not ");
                                stringBuffer4.append(D(cN2));
                                throw new XmlPullParserException(stringBuffer4.toString(), this, null);
                            }
                            cN2 = n();
                            c = '0';
                        }
                        this.I = o(this.K, i4, (this.Q - 1) - i4);
                        cK = n();
                    }
                    char cK4 = K(cK);
                    if (cK4 == 's') {
                        char cK5 = K(F(n(), m0));
                        if (cK5 != '=') {
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append("expected equals sign (=) after standalone and not ");
                            stringBuffer5.append(D(cK5));
                            throw new XmlPullParserException(stringBuffer5.toString(), this, null);
                        }
                        char cK6 = K(n());
                        if (cK6 != '\'' && cK6 != '\"') {
                            StringBuffer stringBuffer6 = new StringBuffer();
                            stringBuffer6.append("expected apostrophe (') or quotation mark (\") after encoding and not ");
                            stringBuffer6.append(D(cK6));
                            throw new XmlPullParserException(stringBuffer6.toString(), this, null);
                        }
                        char cN3 = n();
                        if (cN3 == 'y') {
                            cF = F(cN3, n0);
                            this.h0 = new Boolean(true);
                        } else {
                            if (cN3 != 'n') {
                                StringBuffer stringBuffer7 = new StringBuffer();
                                stringBuffer7.append("expected 'yes' or 'no' after standalone and not ");
                                stringBuffer7.append(D(cN3));
                                throw new XmlPullParserException(stringBuffer7.toString(), this, null);
                            }
                            cF = F(cN3, o0);
                            this.h0 = new Boolean(false);
                        }
                        if (cF != cK6) {
                            StringBuffer stringBuffer8 = new StringBuffer();
                            stringBuffer8.append("expected ");
                            stringBuffer8.append(cK6);
                            stringBuffer8.append(" after standalone value not ");
                            stringBuffer8.append(D(cF));
                            throw new XmlPullParserException(stringBuffer8.toString(), this, null);
                        }
                        cK4 = n();
                    }
                    char cK7 = K(cK4);
                    if (cK7 != '?') {
                        StringBuffer stringBuffer9 = new StringBuffer();
                        stringBuffer9.append("expected ?> as last part of <?xml not ");
                        stringBuffer9.append(D(cK7));
                        throw new XmlPullParserException(stringBuffer9.toString(), this, null);
                    }
                    char cN4 = n();
                    if (cN4 == '>') {
                        return;
                    }
                    StringBuffer stringBuffer10 = new StringBuffer();
                    stringBuffer10.append("expected ?> as last part of <?xml not ");
                    stringBuffer10.append(D(cN4));
                    throw new XmlPullParserException(stringBuffer10.toString(), this, null);
                }
            }
        }
        StringBuffer stringBuffer11 = new StringBuffer();
        stringBuffer11.append("only 1.0 is supported as <?xml version not '");
        stringBuffer11.append(E(new String(this.K, i, i3)));
        stringBuffer11.append("'");
        throw new XmlPullParserException(stringBuffer11.toString(), this, null);
    }

    public String D(char c) {
        if (c == '\n') {
            return "\\n";
        }
        if (c == '\r') {
            return "\\r";
        }
        if (c == '\t') {
            return "\\t";
        }
        if (c == '\'') {
            return "\\'";
        }
        if (c > 127 || c < ' ') {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("\\u");
            stringBuffer.append(Integer.toHexString(c));
            return stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("");
        stringBuffer2.append(c);
        return stringBuffer2.toString();
    }

    public String E(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 10);
        for (int i = 0; i < length; i++) {
            stringBuffer.append(D(str.charAt(i)));
        }
        return stringBuffer.toString();
    }

    public char F(char c, char[] cArr) throws XmlPullParserException, IOException {
        for (int i = 0; i < cArr.length; i++) {
            if (c != cArr[i]) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("expected ");
                stringBuffer.append(D(cArr[i]));
                stringBuffer.append(" in ");
                stringBuffer.append(new String(cArr));
                stringBuffer.append(" and not ");
                stringBuffer.append(D(c));
                throw new XmlPullParserException(stringBuffer.toString(), this, null);
            }
            c = n();
        }
        return c;
    }

    public void G() {
        this.d = 1;
        this.e = 0;
        this.f = false;
        this.g = false;
        this.h = 0;
        this.i = false;
        this.j = 0;
        this.r = 0;
        this.x = 0;
        this.B = 0;
        this.H = null;
        this.I = null;
        this.M = false;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.S = 0;
        this.R = 0;
        this.Q = 0;
        this.U = 0;
        this.V = 0;
        this.W = false;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.a0 = false;
        this.b0 = false;
        this.c0 = false;
        this.g0 = null;
        this.h0 = null;
        this.i0 = null;
        H();
    }

    public void H() {
    }

    public char K(char c) throws XmlPullParserException, IOException {
        while (k(c)) {
            c = n();
        }
        return c;
    }

    public void a(int i) {
        String[] strArr = this.s;
        int length = strArr != null ? strArr.length : 0;
        if (i >= length) {
            int i2 = i > 7 ? i * 2 : 8;
            boolean z = length > 0;
            String[] strArr2 = new String[i2];
            if (z) {
                System.arraycopy(strArr, 0, strArr2, 0, length);
            }
            this.s = strArr2;
            String[] strArr3 = new String[i2];
            if (z) {
                System.arraycopy(this.u, 0, strArr3, 0, length);
            }
            this.u = strArr3;
            String[] strArr4 = new String[i2];
            if (z) {
                System.arraycopy(this.v, 0, strArr4, 0, length);
            }
            this.v = strArr4;
            String[] strArr5 = new String[i2];
            if (z) {
                System.arraycopy(this.w, 0, strArr5, 0, length);
            }
            this.w = strArr5;
            if (this.a) {
                return;
            }
            int[] iArr = new int[i2];
            if (z) {
                System.arraycopy(this.t, 0, iArr, 0, length);
            }
            this.t = iArr;
        }
    }

    public void b() {
        String[] strArr = this.n;
        int length = strArr != null ? strArr.length : 0;
        int i = this.j;
        if (i + 1 >= length) {
            int i2 = (i >= 7 ? i * 2 : 8) + 2;
            boolean z = length > 0;
            String[] strArr2 = new String[i2];
            if (z) {
                System.arraycopy(strArr, 0, strArr2, 0, length);
            }
            this.n = strArr2;
            String[] strArr3 = new String[i2];
            if (z) {
                System.arraycopy(this.o, 0, strArr3, 0, length);
            }
            this.o = strArr3;
            String[] strArr4 = new String[i2];
            if (z) {
                System.arraycopy(this.p, 0, strArr4, 0, length);
            }
            this.p = strArr4;
            int[] iArr = new int[i2];
            if (z) {
                System.arraycopy(this.q, 0, iArr, 0, length);
            } else {
                iArr[0] = 0;
            }
            this.q = iArr;
            int[] iArr2 = new int[i2];
            if (z) {
                System.arraycopy(this.l, 0, iArr2, 0, length);
            }
            this.l = iArr2;
            int[] iArr3 = new int[i2];
            if (z) {
                System.arraycopy(this.m, 0, iArr3, 0, length);
            }
            this.m = iArr3;
            char[][] cArr = new char[i2][];
            if (z) {
                System.arraycopy(this.k, 0, cArr, 0, length);
            }
            this.k = cArr;
        }
    }

    public void c() {
        char[][] cArr = this.F;
        int length = cArr != null ? cArr.length : 0;
        int i = this.B;
        if (i >= length) {
            int i2 = i > 7 ? i * 2 : 8;
            String[] strArr = new String[i2];
            char[][] cArr2 = new char[i2][];
            String[] strArr2 = new String[i2];
            char[][] cArr3 = new char[i2][];
            String[] strArr3 = this.C;
            if (strArr3 != null) {
                System.arraycopy(strArr3, 0, strArr, 0, i);
                System.arraycopy(this.F, 0, strArr2, 0, this.B);
                System.arraycopy(this.G, 0, strArr2, 0, this.B);
                System.arraycopy(this.F, 0, cArr3, 0, this.B);
            }
            this.C = strArr;
            this.D = cArr2;
            this.G = strArr2;
            this.F = cArr3;
            if (this.a) {
                return;
            }
            int[] iArr = new int[i2];
            int[] iArr2 = this.E;
            if (iArr2 != null) {
                System.arraycopy(iArr2, 0, iArr, 0, this.B);
            }
            this.E = iArr;
        }
    }

    public void d(int i) {
        String[] strArr = this.y;
        if (i >= (strArr != null ? strArr.length : 0)) {
            int i2 = i > 7 ? i * 2 : 8;
            String[] strArr2 = new String[i2];
            String[] strArr3 = new String[i2];
            if (strArr != null) {
                System.arraycopy(strArr, 0, strArr2, 0, this.x);
                System.arraycopy(this.A, 0, strArr3, 0, this.x);
            }
            this.y = strArr2;
            this.A = strArr3;
            if (this.a) {
                return;
            }
            int[] iArr = new int[i2];
            int[] iArr2 = this.z;
            if (iArr2 != null) {
                System.arraycopy(iArr2, 0, iArr, 0, this.x);
            }
            this.z = iArr;
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void defineEntityReplacementText(String str, String str2) throws XmlPullParserException {
        c();
        this.C[this.B] = o(str.toCharArray(), 0, str.length());
        this.D[this.B] = str.toCharArray();
        String[] strArr = this.G;
        int i = this.B;
        strArr[i] = str2;
        this.F[i] = str2.toCharArray();
        if (!this.a) {
            int[] iArr = this.E;
            int i2 = this.B;
            char[] cArr = this.D[i2];
            iArr[i2] = f(cArr, 0, cArr.length);
        }
        this.B++;
    }

    public void e(int i) {
        char[] cArr = new char[i > 8192 ? i * 2 : 16384];
        System.arraycopy(this.T, 0, cArr, 0, this.V);
        this.T = cArr;
    }

    public void g() throws XmlPullParserException, IOException {
        boolean z;
        if (this.H == null) {
            throw new XmlPullParserException("reader must be set before parsing is started");
        }
        int i = this.P;
        int i2 = this.L;
        if (i > i2) {
            int i3 = this.O;
            boolean z2 = i3 > i2;
            if (this.M) {
                z = true;
                z2 = false;
            } else if (z2) {
                z = false;
            } else if (i3 < this.K.length / 2) {
                z = true;
            } else {
                z2 = true;
                z = false;
            }
            if (z2) {
                char[] cArr = this.K;
                System.arraycopy(cArr, i3, cArr, 0, i - i3);
            } else {
                if (!z) {
                    throw new XmlPullParserException("internal error in fillBuffer()");
                }
                char[] cArr2 = this.K;
                char[] cArr3 = new char[cArr2.length * 2];
                System.arraycopy(cArr2, i3, cArr3, 0, i - i3);
                this.K = cArr3;
                int i4 = this.J;
                if (i4 > 0) {
                    this.L = (i4 * cArr3.length) / 100;
                }
            }
            int i5 = this.P;
            int i6 = this.O;
            this.P = i5 - i6;
            this.Q -= i6;
            this.R -= i6;
            this.S -= i6;
            this.N += i6;
            this.O = 0;
        }
        char[] cArr4 = this.K;
        int length = cArr4.length;
        int i7 = this.P;
        int i8 = this.H.read(cArr4, i7, length - i7 <= 8192 ? cArr4.length - i7 : 8192);
        if (i8 > 0) {
            this.P += i8;
            return;
        }
        if (i8 != -1) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("error reading input, returned ");
            stringBuffer.append(i8);
            throw new IOException(stringBuffer.toString());
        }
        if (this.N == 0 && this.Q == 0) {
            throw new EOFException("input contained no data");
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        if (this.j > 0) {
            stringBuffer2.append(" - expected end tag");
            if (this.j > 1) {
                stringBuffer2.append(CmcdData.STREAMING_FORMAT_SS);
            }
            stringBuffer2.append(" ");
            for (int i9 = this.j; i9 > 0; i9--) {
                String str = new String(this.k[i9], 0, this.l[i9]);
                stringBuffer2.append("</");
                stringBuffer2.append(str);
                stringBuffer2.append(Typography.greater);
            }
            stringBuffer2.append(" to close");
            for (int i10 = this.j; i10 > 0; i10--) {
                if (i10 != this.j) {
                    stringBuffer2.append(" and");
                }
                String str2 = new String(this.k[i10], 0, this.l[i10]);
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(" start tag <");
                stringBuffer3.append(str2);
                stringBuffer3.append(">");
                stringBuffer2.append(stringBuffer3.toString());
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(" from line ");
                stringBuffer4.append(this.m[i10]);
                stringBuffer2.append(stringBuffer4.toString());
            }
            stringBuffer2.append(", parser stopped on");
        }
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append("no more data available");
        stringBuffer5.append(stringBuffer2.toString());
        stringBuffer5.append(getPositionDescription());
        throw new EOFException(stringBuffer5.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getAttributeCount() {
        if (this.h != 2) {
            return -1;
        }
        return this.r;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeName(int i) {
        if (this.h != 2) {
            throw new IndexOutOfBoundsException("only START_TAG can have attributes");
        }
        if (i >= 0 && i < this.r) {
            return this.s[i];
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("attribute position must be 0..");
        stringBuffer.append(this.r - 1);
        stringBuffer.append(" and not ");
        stringBuffer.append(i);
        throw new IndexOutOfBoundsException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeNamespace(int i) {
        if (this.h != 2) {
            throw new IndexOutOfBoundsException("only START_TAG can have attributes");
        }
        if (!this.b) {
            return "";
        }
        if (i >= 0 && i < this.r) {
            return this.v[i];
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("attribute position must be 0..");
        stringBuffer.append(this.r - 1);
        stringBuffer.append(" and not ");
        stringBuffer.append(i);
        throw new IndexOutOfBoundsException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributePrefix(int i) {
        if (this.h != 2) {
            throw new IndexOutOfBoundsException("only START_TAG can have attributes");
        }
        if (!this.b) {
            return null;
        }
        if (i >= 0 && i < this.r) {
            return this.u[i];
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("attribute position must be 0..");
        stringBuffer.append(this.r - 1);
        stringBuffer.append(" and not ");
        stringBuffer.append(i);
        throw new IndexOutOfBoundsException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeType(int i) {
        if (this.h != 2) {
            throw new IndexOutOfBoundsException("only START_TAG can have attributes");
        }
        if (i >= 0 && i < this.r) {
            return "CDATA";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("attribute position must be 0..");
        stringBuffer.append(this.r - 1);
        stringBuffer.append(" and not ");
        stringBuffer.append(i);
        throw new IndexOutOfBoundsException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeValue(int i) {
        if (this.h != 2) {
            throw new IndexOutOfBoundsException("only START_TAG can have attributes");
        }
        if (i >= 0 && i < this.r) {
            return this.w[i];
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("attribute position must be 0..");
        stringBuffer.append(this.r - 1);
        stringBuffer.append(" and not ");
        stringBuffer.append(i);
        throw new IndexOutOfBoundsException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getColumnNumber() {
        return this.e;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getDepth() {
        return this.j;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getEventType() throws XmlPullParserException {
        return this.h;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean getFeature(String str) {
        if (str == null) {
            throw new IllegalArgumentException("feature name should not be nulll");
        }
        if (XmlPullParser.FEATURE_PROCESS_NAMESPACES.equals(str)) {
            return this.b;
        }
        if ("http://xmlpull.org/v1/doc/features.html#names-interned".equals(str) || XmlPullParser.FEATURE_PROCESS_DOCDECL.equals(str) || !"http://xmlpull.org/v1/doc/features.html#xml-roundtrip".equals(str)) {
            return false;
        }
        return this.c;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getInputEncoding() {
        return this.I;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getLineNumber() {
        return this.d;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getName() {
        int i = this.h;
        if (i != 2 && i != 3) {
            if (i != 6) {
                return null;
            }
            if (this.f0 == null) {
                char[] cArr = this.K;
                int i2 = this.R;
                this.f0 = o(cArr, i2, this.S - i2);
            }
            return this.f0;
        }
        return this.n[this.j];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespace(String str) {
        if (str == null) {
            for (int i = this.x - 1; i >= 0; i--) {
                if (this.y[i] == null) {
                    return this.A[i];
                }
            }
            return null;
        }
        for (int i2 = this.x - 1; i2 >= 0; i2--) {
            if (str.equals(this.y[i2])) {
                return this.A[i2];
            }
        }
        if ("xml".equals(str)) {
            return "http://www.w3.org/XML/1998/namespace";
        }
        if ("xmlns".equals(str)) {
            return "http://www.w3.org/2000/xmlns/";
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getNamespaceCount(int i) throws XmlPullParserException {
        if (!this.b || i == 0) {
            return 0;
        }
        if (i >= 0 && i <= this.j) {
            return this.q[i];
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("napespace count mayt be for depth 0..");
        stringBuffer.append(this.j);
        stringBuffer.append(" not ");
        stringBuffer.append(i);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespacePrefix(int i) throws XmlPullParserException {
        if (i < this.x) {
            return this.y[i];
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("position ");
        stringBuffer.append(i);
        stringBuffer.append(" exceeded number of available namespaces ");
        stringBuffer.append(this.x);
        throw new XmlPullParserException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespaceUri(int i) throws XmlPullParserException {
        if (i < this.x) {
            return this.A[i];
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("position ");
        stringBuffer.append(i);
        stringBuffer.append(" exceedded number of available namespaces ");
        stringBuffer.append(this.x);
        throw new XmlPullParserException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getPositionDescription() {
        String string;
        int i = this.R;
        int i2 = this.Q;
        if (i <= i2) {
            int iH = h(0, this.K, i, i2);
            int i3 = this.Q;
            str = iH < i3 ? new String(this.K, iH, i3 - iH) : null;
            if (this.N > 0 || iH > 0) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("...");
                stringBuffer.append(str);
                str = stringBuffer.toString();
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(" ");
        stringBuffer2.append(XmlPullParser.TYPES[this.h]);
        if (str != null) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(" seen ");
            stringBuffer3.append(E(str));
            stringBuffer3.append("...");
            string = stringBuffer3.toString();
        } else {
            string = "";
        }
        stringBuffer2.append(string);
        stringBuffer2.append(" @");
        stringBuffer2.append(getLineNumber());
        stringBuffer2.append(":");
        stringBuffer2.append(getColumnNumber());
        return stringBuffer2.toString();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getPrefix() {
        int i = this.h;
        if (i == 2 || i == 3) {
            return this.o[this.j];
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public Object getProperty(String str) {
        if (str == null) {
            throw new IllegalArgumentException("property name should not be nulll");
        }
        if ("http://xmlpull.org/v1/doc/properties.html#xmldecl-version".equals(str)) {
            return this.g0;
        }
        if ("http://xmlpull.org/v1/doc/properties.html#xmldecl-standalone".equals(str)) {
            return this.h0;
        }
        if ("http://xmlpull.org/v1/doc/properties.html#xmldecl-content".equals(str)) {
            return this.i0;
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getText() {
        int i = this.h;
        if (i == 0 || i == 1) {
            return null;
        }
        if (i == 6) {
            return this.e0;
        }
        if (this.e0 == null) {
            if (!this.W || i == 2 || i == 3) {
                char[] cArr = this.K;
                int i2 = this.R;
                this.e0 = new String(cArr, i2, this.S - i2);
            } else {
                char[] cArr2 = this.T;
                int i3 = this.U;
                this.e0 = new String(cArr2, i3, this.V - i3);
            }
        }
        return this.e0;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public char[] getTextCharacters(int[] iArr) {
        int i = this.h;
        if (i == 4) {
            if (this.W) {
                int i2 = this.U;
                iArr[0] = i2;
                iArr[1] = this.V - i2;
                return this.T;
            }
            int i3 = this.R;
            iArr[0] = i3;
            iArr[1] = this.S - i3;
            return this.K;
        }
        if (i == 2 || i == 3 || i == 5 || i == 9 || i == 6 || i == 8 || i == 7 || i == 10) {
            int i4 = this.R;
            iArr[0] = i4;
            iArr[1] = this.S - i4;
            return this.K;
        }
        if (i == 0 || i == 1) {
            iArr[1] = -1;
            iArr[0] = -1;
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("unknown text eventType: ");
        stringBuffer.append(this.h);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public boolean i(char c) {
        if (c < 1024 && q0[c]) {
            return true;
        }
        if (c >= 1024 && c <= 8231) {
            return true;
        }
        if (c < 8234 || c > 8591) {
            return c >= 10240 && c <= 65519;
        }
        return true;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isAttributeDefault(int i) {
        if (this.h != 2) {
            throw new IndexOutOfBoundsException("only START_TAG can have attributes");
        }
        if (i >= 0 && i < this.r) {
            return false;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("attribute position must be 0..");
        stringBuffer.append(this.r - 1);
        stringBuffer.append(" and not ");
        stringBuffer.append(i);
        throw new IndexOutOfBoundsException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isEmptyElementTag() throws XmlPullParserException {
        if (this.h == 2) {
            return this.i;
        }
        throw new XmlPullParserException("parser must be on START_TAG to check for empty element", this, null);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isWhitespace() throws XmlPullParserException {
        int i = this.h;
        if (i != 4 && i != 5) {
            if (i == 7) {
                return true;
            }
            throw new XmlPullParserException("no content available to check for whitespaces");
        }
        if (this.W) {
            for (int i2 = this.U; i2 < this.V; i2++) {
                if (!k(this.T[i2])) {
                    return false;
                }
            }
            return true;
        }
        for (int i3 = this.R; i3 < this.S; i3++) {
            if (!k(this.K[i3])) {
                return false;
            }
        }
        return true;
    }

    public boolean j(char c) {
        if (c < 1024 && p0[c]) {
            return true;
        }
        if (c >= 1024 && c <= 8231) {
            return true;
        }
        if (c < 8234 || c > 8591) {
            return c >= 10240 && c <= 65519;
        }
        return true;
    }

    public boolean k(char c) {
        return c == ' ' || c == '\n' || c == '\r' || c == '\t';
    }

    public void l() {
        int i = this.S - this.R;
        int i2 = this.V + i + 1;
        if (i2 >= this.T.length) {
            e(i2);
        }
        System.arraycopy(this.K, this.R, this.T, this.V, i);
        this.V += i;
        this.W = true;
    }

    public char[] m(int i) throws XmlPullParserException, IOException {
        if (this.a) {
            char[] cArr = this.K;
            int i2 = this.R;
            this.f0 = o(cArr, i2, this.S - i2);
            for (int i3 = this.B - 1; i3 >= 0; i3--) {
                if (this.f0 == this.C[i3]) {
                    if (this.d0) {
                        this.e0 = this.G[i3];
                    }
                    return this.F[i3];
                }
            }
            return null;
        }
        char[] cArr2 = this.K;
        int i4 = this.R;
        int iF = f(cArr2, i4, this.S - i4);
        for (int i5 = this.B - 1; i5 >= 0; i5--) {
            if (iF == this.E[i5]) {
                char[] cArr3 = this.D[i5];
                if (i == cArr3.length) {
                    for (int i6 = 0; i6 < i; i6++) {
                        if (this.K[this.R + i6] != cArr3[i6]) {
                            break;
                        }
                    }
                    if (this.d0) {
                        this.e0 = this.G[i5];
                    }
                    return this.F[i5];
                }
                continue;
            }
        }
        return null;
    }

    public char n() throws XmlPullParserException, IOException {
        if (this.Q >= this.P) {
            g();
        }
        char[] cArr = this.K;
        int i = this.Q;
        this.Q = i + 1;
        char c = cArr[i];
        if (c != '\n') {
            this.e++;
            return c;
        }
        this.d++;
        this.e = 1;
        return c;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int next() throws XmlPullParserException, IOException {
        this.d0 = false;
        return q();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextTag() throws XmlPullParserException, IOException {
        next();
        if (this.h == 4 && isWhitespace()) {
            next();
        }
        int i = this.h;
        if (i == 2 || i == 3) {
            return i;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("expected START_TAG or END_TAG not ");
        stringBuffer.append(XmlPullParser.TYPES[getEventType()]);
        throw new XmlPullParserException(stringBuffer.toString(), this, null);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String nextText() throws XmlPullParserException, IOException {
        if (getEventType() != 2) {
            throw new XmlPullParserException("parser must be on START_TAG to read next text", this, null);
        }
        int next = next();
        if (next != 4) {
            if (next == 3) {
                return "";
            }
            throw new XmlPullParserException("parser must be on START_TAG or TEXT to read text", this, null);
        }
        String text = getText();
        if (next() == 3) {
            return text;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("TEXT must be immediately followed by END_TAG and not ");
        stringBuffer.append(XmlPullParser.TYPES[getEventType()]);
        throw new XmlPullParserException(stringBuffer.toString(), this, null);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextToken() throws XmlPullParserException, IOException {
        this.d0 = true;
        return q();
    }

    public String o(char[] cArr, int i, int i2) {
        return new String(cArr, i, i2);
    }

    public String p(char[] cArr, int i, int i2) {
        return new String(cArr, i, i2).intern();
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int q() throws XmlPullParserException, IOException {
        char cN;
        boolean z;
        this.e0 = null;
        this.U = 0;
        this.V = 0;
        this.W = false;
        this.O = this.S;
        if (this.Z) {
            this.Z = false;
            int i = this.j - 1;
            this.j = i;
            this.x = this.q[i];
        }
        if (this.i) {
            this.i = false;
            this.Z = true;
            this.h = 3;
            return 3;
        }
        if (this.j <= 0) {
            return this.f ? x() : z();
        }
        if (this.X) {
            this.X = false;
            int iA = A();
            this.h = iA;
            return iA;
        }
        if (this.Y) {
            this.Y = false;
            int iV = v();
            this.h = iV;
            return iV;
        }
        if (this.b0) {
            this.b0 = false;
            cN = '<';
        } else if (this.a0) {
            this.a0 = false;
            cN = '&';
        } else {
            cN = n();
        }
        this.R = this.Q - 1;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (cN == '<') {
                if (z2 && this.d0) {
                    this.b0 = true;
                    this.h = 4;
                    return 4;
                }
                char cN2 = n();
                if (cN2 == '/') {
                    if (this.d0 || !z2) {
                        int iV2 = v();
                        this.h = iV2;
                        return iV2;
                    }
                    this.Y = true;
                    this.h = 4;
                    return 4;
                }
                if (cN2 == '!') {
                    char cN3 = n();
                    if (cN3 == '-') {
                        t();
                        if (this.d0) {
                            this.h = 9;
                            return 9;
                        }
                        if (this.W || !z2) {
                            this.R = this.Q;
                        } else {
                            z3 = true;
                        }
                    } else {
                        if (cN3 != '[') {
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append("unexpected character in markup ");
                            stringBuffer.append(D(cN3));
                            throw new XmlPullParserException(stringBuffer.toString(), this, null);
                        }
                        s(z2);
                        if (this.d0) {
                            this.h = 5;
                            return 5;
                        }
                        if (this.S - this.R > 0 && !this.W) {
                            z2 = true;
                            z3 = true;
                        }
                    }
                } else {
                    if (cN2 != '?') {
                        if (!j(cN2)) {
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("unexpected character in markup ");
                            stringBuffer2.append(D(cN2));
                            throw new XmlPullParserException(stringBuffer2.toString(), this, null);
                        }
                        if (this.d0 || !z2) {
                            int iA2 = A();
                            this.h = iA2;
                            return iA2;
                        }
                        this.X = true;
                        this.h = 4;
                        return 4;
                    }
                    y();
                    if (this.d0) {
                        this.h = 8;
                        return 8;
                    }
                    if (this.W || !z2) {
                        this.R = this.Q;
                    }
                }
            } else if (cN != '&') {
                if (z3) {
                    l();
                    z3 = false;
                }
                boolean z4 = (this.d0 && this.c) ? false : true;
                boolean z5 = false;
                do {
                    if (z4) {
                        if (cN == '\r') {
                            int i2 = this.Q - 1;
                            this.S = i2;
                            if (!this.W) {
                                if (i2 > this.R) {
                                    l();
                                } else {
                                    this.W = true;
                                    this.V = 0;
                                    this.U = 0;
                                }
                            }
                            int i3 = this.V;
                            if (i3 >= this.T.length) {
                                e(i3);
                            }
                            char[] cArr = this.T;
                            int i4 = this.V;
                            this.V = i4 + 1;
                            cArr[i4] = '\n';
                            z5 = true;
                        } else {
                            if (cN == '\n') {
                                if (!z5 && this.W) {
                                    int i5 = this.V;
                                    if (i5 >= this.T.length) {
                                        e(i5);
                                    }
                                    char[] cArr2 = this.T;
                                    int i6 = this.V;
                                    this.V = i6 + 1;
                                    cArr2[i6] = '\n';
                                }
                            } else if (this.W) {
                                int i7 = this.V;
                                if (i7 >= this.T.length) {
                                    e(i7);
                                }
                                char[] cArr3 = this.T;
                                int i8 = this.V;
                                this.V = i8 + 1;
                                cArr3[i8] = cN;
                            }
                            z5 = false;
                        }
                    }
                    cN = n();
                    if (cN == '<') {
                        break;
                    }
                } while (cN != '&');
                this.S = this.Q - 1;
                z2 = true;
            } else {
                if (this.d0 && z2) {
                    this.a0 = true;
                    this.h = 4;
                    return 4;
                }
                int i9 = this.R;
                int i10 = this.N;
                int i11 = i9 + i10;
                int i12 = this.S + i10;
                char[] cArrW = w();
                if (this.d0) {
                    this.h = 6;
                    return 6;
                }
                if (cArrW == null) {
                    if (this.f0 == null) {
                        char[] cArr4 = this.K;
                        int i13 = this.R;
                        this.f0 = o(cArr4, i13, this.S - i13);
                    }
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("could not resolve entity named '");
                    stringBuffer3.append(E(this.f0));
                    stringBuffer3.append("'");
                    throw new XmlPullParserException(stringBuffer3.toString(), this, null);
                }
                int i14 = this.N;
                this.R = i11 - i14;
                this.S = i12 - i14;
                if (this.W) {
                    z = z3;
                    for (char c : cArrW) {
                        int i15 = this.V;
                        if (i15 >= this.T.length) {
                            e(i15);
                        }
                        char[] cArr5 = this.T;
                        int i16 = this.V;
                        this.V = i16 + 1;
                        cArr5[i16] = c;
                    }
                    z3 = z;
                } else if (z2) {
                    l();
                    z = false;
                    while (i < cArrW.length) {
                    }
                    z3 = z;
                } else {
                    this.W = true;
                    this.V = 0;
                    this.U = 0;
                    z = z3;
                    while (i < cArrW.length) {
                    }
                    z3 = z;
                }
            }
            cN = n();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0368 A[PHI: r2 r10
  0x0368: PHI (r2v35 boolean) = (r2v5 boolean), (r2v37 boolean) binds: [B:162:0x0320, B:189:0x0354] A[DONT_GENERATE, DONT_INLINE]
  0x0368: PHI (r10v12 int) = (r10v1 int), (r10v14 int) binds: [B:162:0x0320, B:189:0x0354] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public char r() throws XmlPullParserException, IOException {
        String strO;
        String strP;
        String string;
        int i;
        int i2 = this.R;
        int i3 = this.N;
        int i4 = i2 + i3;
        int i5 = this.Q;
        int i6 = (i5 - 1) + i3;
        char c = this.K[i5 - 1];
        if (c == ':' && this.b) {
            throw new XmlPullParserException("when namespaces processing enabled colon can not be at attribute name start", this, null);
        }
        boolean z = this.b && c == 'x';
        char cN = n();
        int iHashCode = -1;
        int i7 = 0;
        int i8 = -1;
        while (i(cN)) {
            if (this.b) {
                if (z && i7 < 5) {
                    i7++;
                    if (i7 == 1) {
                        if (cN != 'm') {
                            z = false;
                        }
                    } else if (i7 == 2) {
                        if (cN != 'l') {
                        }
                    } else if (i7 == 3) {
                        if (cN != 'n') {
                        }
                    } else if (i7 == 4) {
                        if (cN != 's') {
                        }
                    } else if (i7 == 5 && cN != ':') {
                        throw new XmlPullParserException("after xmlns in attribute name must be colonwhen namespaces are enabled", this, null);
                    }
                }
                if (cN == ':') {
                    i = -1;
                    if (i8 != -1) {
                        throw new XmlPullParserException("only one colon is allowed in attribute name when namespaces are enabled", this, null);
                    }
                    i8 = this.N + (this.Q - 1);
                }
            } else {
                i = -1;
            }
            iHashCode = i;
            cN = n();
        }
        a(this.r);
        if (this.b) {
            if (i7 < 4) {
                z = false;
            }
            if (!z) {
                if (i8 != iHashCode) {
                    this.u[this.r] = o(this.K, i6 - this.N, i8 - i6);
                    int i9 = this.Q - 2;
                    int i10 = this.N;
                    String[] strArr = this.s;
                    int i11 = this.r;
                    strO = o(this.K, (i8 - i10) + 1, i9 - (i8 - i10));
                    strArr[i11] = strO;
                } else {
                    String[] strArr2 = this.u;
                    int i12 = this.r;
                    strArr2[i12] = null;
                    String[] strArr3 = this.s;
                    char[] cArr = this.K;
                    int i13 = this.N;
                    strO = o(cArr, i6 - i13, (this.Q - 1) - (i6 - i13));
                    strArr3[i12] = strO;
                }
                if (!this.a) {
                    this.t[this.r] = strO.hashCode();
                }
            } else if (i8 != iHashCode) {
                int i14 = this.Q - 2;
                int i15 = this.N;
                int i16 = i14 - (i8 - i15);
                if (i16 == 0) {
                    throw new XmlPullParserException("namespace prefix is required after xmlns:  when namespaces are enabled", this, null);
                }
                strO = o(this.K, (i8 - i15) + 1, i16);
            } else {
                strO = null;
            }
        } else {
            String[] strArr4 = this.s;
            int i17 = this.r;
            char[] cArr2 = this.K;
            int i18 = this.N;
            strO = o(cArr2, i6 - i18, (this.Q - 1) - (i6 - i18));
            strArr4[i17] = strO;
            if (!this.a) {
                this.t[this.r] = strO.hashCode();
            }
        }
        while (k(cN)) {
            cN = n();
            iHashCode = -1;
        }
        if (cN != '=') {
            throw new XmlPullParserException("expected = after attribute name", this, null);
        }
        char cN2 = n();
        while (k(cN2)) {
            cN2 = n();
            iHashCode = -1;
        }
        if (cN2 != '\"' && cN2 != '\'') {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("attribute value must start with quotation or apostrophe not ");
            stringBuffer.append(D(cN2));
            throw new XmlPullParserException(stringBuffer.toString(), this, null);
        }
        this.W = false;
        this.U = this.V;
        this.R = this.Q;
        boolean z2 = false;
        while (true) {
            char cN3 = n();
            if (cN3 == cN2) {
                if (this.b && z) {
                    if (this.W) {
                        char[] cArr3 = this.T;
                        int i19 = this.U;
                        strP = p(cArr3, i19, this.V - i19);
                    } else {
                        char[] cArr4 = this.K;
                        int i20 = this.R;
                        strP = p(cArr4, i20, (this.Q - 1) - i20);
                    }
                    d(this.x);
                    if (i8 == iHashCode) {
                        String[] strArr5 = this.y;
                        int i21 = this.x;
                        strArr5[i21] = null;
                        if (!this.a) {
                            this.z[i21] = iHashCode;
                        }
                    } else {
                        if (strP.length() == 0) {
                            throw new XmlPullParserException("non-default namespace can not be declared to be empty string", this, null);
                        }
                        String[] strArr6 = this.y;
                        int i22 = this.x;
                        strArr6[i22] = strO;
                        if (!this.a) {
                            int[] iArr = this.z;
                            iHashCode = strO.hashCode();
                            iArr[i22] = iHashCode;
                        }
                    }
                    this.A[this.x] = strP;
                    int i23 = this.q[this.j - 1];
                    for (int i24 = r7 - 1; i24 >= i23; i24--) {
                        boolean z3 = this.a;
                        if (((z3 || strO == null) && this.y[i24] == strO) || (!z3 && strO != null && this.z[i24] == iHashCode && strO.equals(this.y[i24]))) {
                            if (strO == null) {
                                string = "default";
                            } else {
                                StringBuffer stringBuffer2 = new StringBuffer();
                                stringBuffer2.append("'");
                                stringBuffer2.append(strO);
                                stringBuffer2.append("'");
                                string = stringBuffer2.toString();
                            }
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append("duplicated namespace declaration for ");
                            stringBuffer3.append(string);
                            stringBuffer3.append(" prefix");
                            throw new XmlPullParserException(stringBuffer3.toString(), this, null);
                        }
                    }
                    this.x++;
                } else {
                    if (this.W) {
                        String[] strArr7 = this.w;
                        int i25 = this.r;
                        char[] cArr5 = this.T;
                        int i26 = this.U;
                        strArr7[i25] = new String(cArr5, i26, this.V - i26);
                    } else {
                        String[] strArr8 = this.w;
                        int i27 = this.r;
                        char[] cArr6 = this.K;
                        int i28 = this.R;
                        strArr8[i27] = new String(cArr6, i28, (this.Q - 1) - i28);
                    }
                    this.r++;
                }
                this.R = i4 - this.N;
                return cN3;
            }
            if (cN3 == '<') {
                throw new XmlPullParserException("markup not allowed inside attribute value - illegal < ", this, null);
            }
            if (cN3 == '&') {
                int i29 = this.Q - 1;
                this.S = i29;
                if (!this.W) {
                    if (i29 > this.R) {
                        l();
                    } else {
                        this.W = true;
                        this.V = 0;
                        this.U = 0;
                    }
                }
                char[] cArrW = w();
                if (cArrW == null) {
                    if (this.f0 == null) {
                        char[] cArr7 = this.K;
                        int i30 = this.R;
                        this.f0 = o(cArr7, i30, this.S - i30);
                    }
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append("could not resolve entity named '");
                    stringBuffer4.append(E(this.f0));
                    stringBuffer4.append("'");
                    throw new XmlPullParserException(stringBuffer4.toString(), this, null);
                }
                for (char c2 : cArrW) {
                    int i31 = this.V;
                    if (i31 >= this.T.length) {
                        e(i31);
                    }
                    char[] cArr8 = this.T;
                    int i32 = this.V;
                    this.V = i32 + 1;
                    cArr8[i32] = c2;
                }
            } else if (cN3 == '\t' || cN3 == '\n' || cN3 == '\r') {
                if (!this.W) {
                    int i33 = this.Q - 1;
                    this.S = i33;
                    if (i33 > this.R) {
                        l();
                    } else {
                        this.W = true;
                        this.U = 0;
                        this.V = 0;
                    }
                }
                int i34 = this.V;
                if (i34 >= this.T.length) {
                    e(i34);
                }
                if (cN3 != '\n' || !z2) {
                    char[] cArr9 = this.T;
                    int i35 = this.V;
                    this.V = i35 + 1;
                    cArr9[i35] = ' ';
                }
            } else if (this.W) {
                int i36 = this.V;
                if (i36 >= this.T.length) {
                    e(i36);
                }
                char[] cArr10 = this.T;
                int i37 = this.V;
                this.V = i37 + 1;
                cArr10[i37] = cN3;
            }
            z2 = cN3 == '\r';
            iHashCode = -1;
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void require(int i, String str, String str2) throws XmlPullParserException, IOException {
        String string;
        String string2;
        String string3;
        String string4;
        if (!this.b && str != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("processing namespaces must be enabled on parser (or factory) to have possible namespaces delcared on elements");
            stringBuffer.append(" (postion:");
            stringBuffer.append(getPositionDescription());
            stringBuffer.append(")");
            throw new XmlPullParserException(stringBuffer.toString());
        }
        if (i == getEventType() && ((str == null || str.equals(getNamespace())) && (str2 == null || str2.equals(getName())))) {
            return;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("expected event ");
        String[] strArr = XmlPullParser.TYPES;
        stringBuffer2.append(strArr[i]);
        String string5 = "";
        if (str2 != null) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(" with name '");
            stringBuffer3.append(str2);
            stringBuffer3.append("'");
            string = stringBuffer3.toString();
        } else {
            string = "";
        }
        stringBuffer2.append(string);
        stringBuffer2.append((str == null || str2 == null) ? "" : " and");
        if (str != null) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(" with namespace '");
            stringBuffer4.append(str);
            stringBuffer4.append("'");
            string2 = stringBuffer4.toString();
        } else {
            string2 = "";
        }
        stringBuffer2.append(string2);
        stringBuffer2.append(" but got");
        if (i != getEventType()) {
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append(" ");
            stringBuffer5.append(strArr[getEventType()]);
            string3 = stringBuffer5.toString();
        } else {
            string3 = "";
        }
        stringBuffer2.append(string3);
        if (str2 == null || getName() == null || str2.equals(getName())) {
            string4 = "";
        } else {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(" name '");
            stringBuffer6.append(getName());
            stringBuffer6.append("'");
            string4 = stringBuffer6.toString();
        }
        stringBuffer2.append(string4);
        stringBuffer2.append((str == null || str2 == null || getName() == null || str2.equals(getName()) || getNamespace() == null || str.equals(getNamespace())) ? "" : " and");
        if (str != null && getNamespace() != null && !str.equals(getNamespace())) {
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append(" namespace '");
            stringBuffer7.append(getNamespace());
            stringBuffer7.append("'");
            string5 = stringBuffer7.toString();
        }
        stringBuffer2.append(string5);
        stringBuffer2.append(" (postion:");
        stringBuffer2.append(getPositionDescription());
        stringBuffer2.append(")");
        throw new XmlPullParserException(stringBuffer2.toString());
    }

    public void s(boolean z) throws XmlPullParserException, IOException {
        if (n() != 'C') {
            throw new XmlPullParserException("expected <[CDATA[ for comment start", this, null);
        }
        if (n() != 'D') {
            throw new XmlPullParserException("expected <[CDATA[ for comment start", this, null);
        }
        if (n() != 'A') {
            throw new XmlPullParserException("expected <[CDATA[ for comment start", this, null);
        }
        if (n() != 'T') {
            throw new XmlPullParserException("expected <[CDATA[ for comment start", this, null);
        }
        if (n() != 'A') {
            throw new XmlPullParserException("expected <[CDATA[ for comment start", this, null);
        }
        if (n() != '[') {
            throw new XmlPullParserException("expected <[CDATA[ for comment start", this, null);
        }
        int i = this.Q + this.N;
        int i2 = this.d;
        int i3 = this.e;
        boolean z2 = (this.d0 && this.c) ? false : true;
        if (z2 && z) {
            try {
                if (!this.W) {
                    if (this.S > this.R) {
                        l();
                    } else {
                        this.W = true;
                        this.V = 0;
                        this.U = 0;
                    }
                }
            } catch (EOFException e) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("CDATA section started on line ");
                stringBuffer.append(i2);
                stringBuffer.append(" and column ");
                stringBuffer.append(i3);
                stringBuffer.append(" was not closed");
                throw new XmlPullParserException(stringBuffer.toString(), this, e);
            }
        }
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            char cN = n();
            if (cN == ']') {
                if (z3) {
                    z4 = true;
                } else {
                    z3 = true;
                }
            } else if (cN != '>') {
                z3 = false;
            } else {
                if (z4) {
                    break;
                }
                z3 = false;
                z4 = false;
            }
            if (z2) {
                if (cN == '\r') {
                    int i4 = i - this.N;
                    this.R = i4;
                    int i5 = this.Q;
                    this.S = i5;
                    if (!this.W) {
                        if (i5 > i4) {
                            l();
                        } else {
                            this.W = true;
                            this.V = 0;
                            this.U = 0;
                        }
                    }
                    int i6 = this.V;
                    if (i6 >= this.T.length) {
                        e(i6);
                    }
                    char[] cArr = this.T;
                    int i7 = this.V;
                    this.V = i7 + 1;
                    cArr[i7] = '\n';
                    z5 = true;
                } else {
                    if (cN == '\n') {
                        if (!z5 && this.W) {
                            int i8 = this.V;
                            if (i8 >= this.T.length) {
                                e(i8);
                            }
                            char[] cArr2 = this.T;
                            int i9 = this.V;
                            this.V = i9 + 1;
                            cArr2[i9] = '\n';
                        }
                    } else if (this.W) {
                        int i10 = this.V;
                        if (i10 >= this.T.length) {
                            e(i10);
                        }
                        char[] cArr3 = this.T;
                        int i11 = this.V;
                        this.V = i11 + 1;
                        cArr3[i11] = cN;
                    }
                    z5 = false;
                }
            }
        }
        if (z2 && this.W) {
            this.V -= 2;
        }
        this.R = i - this.N;
        this.S = this.Q - 3;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setFeature(String str, boolean z) throws XmlPullParserException {
        if (str == null) {
            throw new IllegalArgumentException("feature name should not be null");
        }
        if (XmlPullParser.FEATURE_PROCESS_NAMESPACES.equals(str)) {
            if (this.h != 0) {
                throw new XmlPullParserException("namespace processing feature can only be changed before parsing", this, null);
            }
            this.b = z;
        } else if ("http://xmlpull.org/v1/doc/features.html#names-interned".equals(str)) {
            if (z) {
                throw new XmlPullParserException("interning names in this implementation is not supported");
            }
        } else if (XmlPullParser.FEATURE_PROCESS_DOCDECL.equals(str)) {
            if (z) {
                throw new XmlPullParserException("processing DOCDECL is not supported");
            }
        } else {
            if ("http://xmlpull.org/v1/doc/features.html#xml-roundtrip".equals(str)) {
                this.c = z;
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("unsupporte feature ");
            stringBuffer.append(str);
            throw new XmlPullParserException(stringBuffer.toString());
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setInput(Reader reader) throws XmlPullParserException {
        G();
        this.H = reader;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setProperty(String str, Object obj) throws XmlPullParserException {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("unsupported property: '");
        stringBuffer.append(str);
        stringBuffer.append("'");
        throw new XmlPullParserException(stringBuffer.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        r2 = new java.lang.StringBuffer();
        r2.append("in comment after two dashes (--) next character must be > not ");
        r2.append(D(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r2.toString(), r13, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t() throws XmlPullParserException, IOException {
        boolean z;
        if (n() != '-') {
            throw new XmlPullParserException("expected <!-- for comment start", this, null);
        }
        boolean z2 = this.d0;
        if (z2) {
            this.R = this.Q;
        }
        int i = this.d;
        int i2 = this.e;
        if (z2) {
            try {
                z = !this.c;
            } catch (EOFException e) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("comment started on line ");
                stringBuffer.append(i);
                stringBuffer.append(" and column ");
                stringBuffer.append(i2);
                stringBuffer.append(" was not closed");
                throw new XmlPullParserException(stringBuffer.toString(), this, e);
            }
        }
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            char cN = n();
            if (z3 && cN != '>') {
                break;
            }
            if (cN == '-') {
                if (z4) {
                    z3 = true;
                    z4 = false;
                } else {
                    z4 = true;
                }
            } else if (cN != '>') {
                z4 = false;
            } else {
                if (z3) {
                    if (this.d0) {
                        this.S = this.Q - 3;
                        if (this.W) {
                            this.V -= 2;
                            return;
                        }
                        return;
                    }
                    return;
                }
                z3 = false;
                z4 = false;
            }
            if (z) {
                if (cN == '\r') {
                    if (!this.W) {
                        int i3 = this.Q - 1;
                        this.S = i3;
                        if (i3 > this.R) {
                            l();
                        } else {
                            this.W = true;
                            this.V = 0;
                            this.U = 0;
                        }
                    }
                    int i4 = this.V;
                    if (i4 >= this.T.length) {
                        e(i4);
                    }
                    char[] cArr = this.T;
                    int i5 = this.V;
                    this.V = i5 + 1;
                    cArr[i5] = '\n';
                    z5 = true;
                } else {
                    if (cN == '\n') {
                        if (!z5 && this.W) {
                            int i6 = this.V;
                            if (i6 >= this.T.length) {
                                e(i6);
                            }
                            char[] cArr2 = this.T;
                            int i7 = this.V;
                            this.V = i7 + 1;
                            cArr2[i7] = '\n';
                        }
                    } else if (this.W) {
                        int i8 = this.V;
                        if (i8 >= this.T.length) {
                            e(i8);
                        }
                        char[] cArr3 = this.T;
                        int i9 = this.V;
                        this.V = i9 + 1;
                        cArr3[i9] = cN;
                    }
                    z5 = false;
                }
            }
        }
    }

    public void u() throws XmlPullParserException, IOException {
        if (n() != 'O') {
            throw new XmlPullParserException("expected <!DOCTYPE", this, null);
        }
        if (n() != 'C') {
            throw new XmlPullParserException("expected <!DOCTYPE", this, null);
        }
        if (n() != 'T') {
            throw new XmlPullParserException("expected <!DOCTYPE", this, null);
        }
        if (n() != 'Y') {
            throw new XmlPullParserException("expected <!DOCTYPE", this, null);
        }
        if (n() != 'P') {
            throw new XmlPullParserException("expected <!DOCTYPE", this, null);
        }
        if (n() != 'E') {
            throw new XmlPullParserException("expected <!DOCTYPE", this, null);
        }
        this.R = this.Q;
        boolean z = this.d0 && !this.c;
        int i = 0;
        boolean z2 = false;
        while (true) {
            char cN = n();
            if (cN == '[') {
                i++;
            }
            if (cN == ']') {
                i--;
            }
            if (cN == '>' && i == 0) {
                this.S = this.Q - 1;
                return;
            }
            if (z) {
                if (cN == '\r') {
                    if (!this.W) {
                        int i2 = this.Q - 1;
                        this.S = i2;
                        if (i2 > this.R) {
                            l();
                        } else {
                            this.W = true;
                            this.V = 0;
                            this.U = 0;
                        }
                    }
                    int i3 = this.V;
                    if (i3 >= this.T.length) {
                        e(i3);
                    }
                    char[] cArr = this.T;
                    int i4 = this.V;
                    this.V = i4 + 1;
                    cArr[i4] = '\n';
                    z2 = true;
                } else {
                    if (cN == '\n') {
                        if (!z2 && this.W) {
                            int i5 = this.V;
                            if (i5 >= this.T.length) {
                                e(i5);
                            }
                            char[] cArr2 = this.T;
                            int i6 = this.V;
                            this.V = i6 + 1;
                            cArr2[i6] = '\n';
                        }
                    } else if (this.W) {
                        int i7 = this.V;
                        if (i7 >= this.T.length) {
                            e(i7);
                        }
                        char[] cArr3 = this.T;
                        int i8 = this.V;
                        this.V = i8 + 1;
                        cArr3[i8] = cN;
                    }
                    z2 = false;
                }
            }
        }
    }

    public int v() throws XmlPullParserException, IOException {
        char cN;
        char cN2 = n();
        if (!j(cN2)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("expected name start and not ");
            stringBuffer.append(D(cN2));
            throw new XmlPullParserException(stringBuffer.toString(), this, null);
        }
        int i = this.Q;
        this.R = i - 3;
        int i2 = this.N + (i - 1);
        do {
            cN = n();
        } while (i(cN));
        int i3 = i2 - this.N;
        int i4 = (this.Q - 1) - i3;
        char[][] cArr = this.k;
        int i5 = this.j;
        char[] cArr2 = cArr[i5];
        int i6 = this.l[i5];
        if (i6 != i4) {
            String str = new String(cArr2, 0, i6);
            String str2 = new String(this.K, i3, i4);
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("end tag name </");
            stringBuffer2.append(str2);
            stringBuffer2.append("> must match start tag name <");
            stringBuffer2.append(str);
            stringBuffer2.append(">");
            stringBuffer2.append(" from line ");
            stringBuffer2.append(this.m[this.j]);
            throw new XmlPullParserException(stringBuffer2.toString(), this, null);
        }
        int i7 = 0;
        while (i7 < i4) {
            int i8 = i3 + 1;
            if (this.K[i3] != cArr2[i7]) {
                String str3 = new String(cArr2, 0, i4);
                String str4 = new String(this.K, (i8 - i7) - 1, i4);
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("end tag name </");
                stringBuffer3.append(str4);
                stringBuffer3.append("> must be the same as start tag <");
                stringBuffer3.append(str3);
                stringBuffer3.append(">");
                stringBuffer3.append(" from line ");
                stringBuffer3.append(this.m[this.j]);
                throw new XmlPullParserException(stringBuffer3.toString(), this, null);
            }
            i7++;
            i3 = i8;
        }
        while (k(cN)) {
            cN = n();
        }
        if (cN == '>') {
            this.S = this.Q;
            this.Z = true;
            this.h = 3;
            return 3;
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("expected > to finsh end tag not ");
        stringBuffer4.append(D(cN));
        stringBuffer4.append(" from line ");
        stringBuffer4.append(this.m[this.j]);
        throw new XmlPullParserException(stringBuffer4.toString(), this, null);
    }

    public char[] w() throws XmlPullParserException, IOException {
        char c;
        char cN;
        int i;
        int i2;
        this.f0 = null;
        this.R = this.Q;
        if (n() == '#') {
            char cN2 = n();
            if (cN2 == 'x') {
                c = 0;
                while (true) {
                    cN = n();
                    if (cN >= '0' && cN <= '9') {
                        i = c * 16;
                        i2 = cN - '0';
                    } else if (cN >= 'a' && cN <= 'f') {
                        i = c * 16;
                        i2 = cN - 'W';
                    } else {
                        if (cN < 'A' || cN > 'F') {
                            break;
                        }
                        i = c * 16;
                        i2 = cN - '7';
                    }
                    c = (char) (i + i2);
                }
                if (cN != ';') {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("character reference (with hex value) may not contain ");
                    stringBuffer.append(D(cN));
                    throw new XmlPullParserException(stringBuffer.toString(), this, null);
                }
            } else {
                char c2 = 0;
                while (cN2 >= '0' && cN2 <= '9') {
                    c2 = (char) ((c2 * '\n') + (cN2 - '0'));
                    cN2 = n();
                }
                if (cN2 != ';') {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("character reference (with decimal value) may not contain ");
                    stringBuffer2.append(D(cN2));
                    throw new XmlPullParserException(stringBuffer2.toString(), this, null);
                }
                c = c2;
            }
            this.S = this.Q - 1;
            char[] cArr = this.j0;
            cArr[0] = c;
            if (this.d0) {
                this.e0 = o(cArr, 0, 1);
            }
            return this.j0;
        }
        while (n() != ';') {
        }
        int i3 = this.Q - 1;
        this.S = i3;
        int i4 = this.R;
        int i5 = i3 - i4;
        if (i5 == 2) {
            char[] cArr2 = this.K;
            if (cArr2[i4] == 'l' && cArr2[i4 + 1] == 't') {
                if (this.d0) {
                    this.e0 = "<";
                }
                char[] cArr3 = this.j0;
                cArr3[0] = Typography.less;
                return cArr3;
            }
        }
        if (i5 == 3) {
            char[] cArr4 = this.K;
            if (cArr4[i4] == 'a' && cArr4[i4 + 1] == 'm' && cArr4[i4 + 2] == 'p') {
                if (this.d0) {
                    this.e0 = SmartXAxisRenderer.STR;
                }
                char[] cArr5 = this.j0;
                cArr5[0] = Typography.amp;
                return cArr5;
            }
        }
        if (i5 == 2) {
            char[] cArr6 = this.K;
            if (cArr6[i4] == 'g' && cArr6[i4 + 1] == 't') {
                if (this.d0) {
                    this.e0 = ">";
                }
                char[] cArr7 = this.j0;
                cArr7[0] = Typography.greater;
                return cArr7;
            }
        }
        if (i5 == 4) {
            char[] cArr8 = this.K;
            if (cArr8[i4] == 'a' && cArr8[i4 + 1] == 'p' && cArr8[i4 + 2] == 'o' && cArr8[i4 + 3] == 's') {
                if (this.d0) {
                    this.e0 = "'";
                }
                char[] cArr9 = this.j0;
                cArr9[0] = '\'';
                return cArr9;
            }
        }
        if (i5 == 4) {
            char[] cArr10 = this.K;
            if (cArr10[i4] == 'q' && cArr10[i4 + 1] == 'u' && cArr10[i4 + 2] == 'o' && cArr10[i4 + 3] == 't') {
                if (this.d0) {
                    this.e0 = "\"";
                }
                char[] cArr11 = this.j0;
                cArr11[0] = '\"';
                return cArr11;
            }
        }
        char[] cArrM = m(i5);
        if (cArrM != null) {
            return cArrM;
        }
        if (this.d0) {
            this.e0 = null;
        }
        return null;
    }

    public int x() throws XmlPullParserException, IOException {
        if (this.h == 1) {
            throw new XmlPullParserException("already reached end of XML input", this, null);
        }
        if (this.g) {
            this.h = 1;
            return 1;
        }
        boolean z = false;
        boolean z2 = this.d0 && !this.c;
        try {
            char cN = this.b0 ? this.K[this.Q - 1] : n();
            this.b0 = false;
            this.R = this.Q - 1;
            boolean z3 = false;
            boolean z4 = false;
            while (true) {
                if (cN == '<') {
                    if (z3) {
                        try {
                            if (this.d0) {
                                this.S = this.Q - 1;
                                this.b0 = true;
                                this.h = 7;
                                return 7;
                            }
                        } catch (EOFException unused) {
                            z = z3;
                            this.g = true;
                            if (this.d0) {
                            }
                            this.h = 1;
                            return 1;
                        }
                    }
                    char cN2 = n();
                    if (cN2 == '?') {
                        y();
                        if (this.d0) {
                            this.h = 8;
                            return 8;
                        }
                    } else {
                        if (cN2 != '!') {
                            if (cN2 == '/') {
                                StringBuffer stringBuffer = new StringBuffer();
                                stringBuffer.append("end tag not allowed in epilog but got ");
                                stringBuffer.append(D(cN2));
                                throw new XmlPullParserException(stringBuffer.toString(), this, null);
                            }
                            if (j(cN2)) {
                                StringBuffer stringBuffer2 = new StringBuffer();
                                stringBuffer2.append("start tag not allowed in epilog but got ");
                                stringBuffer2.append(D(cN2));
                                throw new XmlPullParserException(stringBuffer2.toString(), this, null);
                            }
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append("in epilog expected ignorable content and not ");
                            stringBuffer3.append(D(cN2));
                            throw new XmlPullParserException(stringBuffer3.toString(), this, null);
                        }
                        char cN3 = n();
                        if (cN3 == 'D') {
                            u();
                            if (this.d0) {
                                this.h = 10;
                                return 10;
                            }
                        } else {
                            if (cN3 != '-') {
                                StringBuffer stringBuffer4 = new StringBuffer();
                                stringBuffer4.append("unexpected markup <!");
                                stringBuffer4.append(D(cN3));
                                throw new XmlPullParserException(stringBuffer4.toString(), this, null);
                            }
                            t();
                            if (this.d0) {
                                this.h = 9;
                                return 9;
                            }
                        }
                    }
                    cN = n();
                } else {
                    if (!k(cN)) {
                        StringBuffer stringBuffer5 = new StringBuffer();
                        stringBuffer5.append("in epilog non whitespace content is not allowed but got ");
                        stringBuffer5.append(D(cN));
                        throw new XmlPullParserException(stringBuffer5.toString(), this, null);
                    }
                    if (!z2) {
                        z3 = true;
                    } else if (cN == '\r') {
                        try {
                            if (!this.W) {
                                int i = this.Q - 1;
                                this.S = i;
                                if (i > this.R) {
                                    l();
                                } else {
                                    this.W = true;
                                    this.V = 0;
                                    this.U = 0;
                                }
                            }
                            int i2 = this.V;
                            if (i2 >= this.T.length) {
                                e(i2);
                            }
                            char[] cArr = this.T;
                            int i3 = this.V;
                            this.V = i3 + 1;
                            cArr[i3] = '\n';
                            z3 = true;
                            z4 = true;
                        } catch (EOFException unused2) {
                            z = true;
                            this.g = true;
                            if (this.d0 || !z) {
                                this.h = 1;
                                return 1;
                            }
                            this.S = this.Q;
                            this.h = 7;
                            return 7;
                        }
                    } else {
                        if (cN == '\n') {
                            if (!z4 && this.W) {
                                int i4 = this.V;
                                if (i4 >= this.T.length) {
                                    e(i4);
                                }
                                char[] cArr2 = this.T;
                                int i5 = this.V;
                                this.V = i5 + 1;
                                cArr2[i5] = '\n';
                            }
                        } else if (this.W) {
                            int i6 = this.V;
                            if (i6 >= this.T.length) {
                                e(i6);
                            }
                            char[] cArr3 = this.T;
                            int i7 = this.V;
                            this.V = i7 + 1;
                            cArr3[i7] = cN;
                        }
                        z3 = true;
                        z4 = false;
                    }
                    cN = n();
                }
            }
        } catch (EOFException unused3) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006c A[PHI: r8
  0x006c: PHI (r8v2 int) = (r8v1 int), (r8v1 int), (r8v6 int), (r8v6 int) binds: [B:27:0x004c, B:29:0x0052, B:31:0x005d, B:35:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fe A[Catch: EOFException -> 0x00a3, TryCatch #0 {EOFException -> 0x00a3, blocks: (B:12:0x0021, B:69:0x00d7, B:71:0x00db, B:73:0x00e5, B:75:0x00ed, B:76:0x00f7, B:78:0x00fe, B:79:0x0101, B:84:0x0118, B:86:0x011c, B:88:0x0123, B:89:0x0126, B:91:0x0133, B:93:0x0137, B:95:0x013e, B:96:0x0141, B:28:0x004e, B:30:0x0054, B:32:0x005f, B:38:0x0071, B:44:0x0083, B:54:0x009b, B:55:0x00a2, B:58:0x00a6, B:60:0x00ad, B:61:0x00b3, B:63:0x00c5, B:64:0x00cc), top: B:101:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014c  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean y() throws XmlPullParserException, IOException {
        char cN;
        boolean z;
        boolean z2;
        char[] cArr;
        char c;
        char c2;
        char c3;
        boolean z3;
        boolean z4;
        int i;
        boolean z5 = this.d0;
        if (z5) {
            this.R = this.Q;
        }
        int i2 = this.d;
        int i3 = this.e;
        int i4 = this.Q + this.N;
        ?? r6 = 1;
        boolean z6 = z5 && !this.c;
        int i5 = -1;
        int i6 = -1;
        boolean z7 = false;
        boolean z8 = false;
        while (true) {
            try {
                cN = n();
                if (cN == '?') {
                    z7 = r6;
                    z = z7;
                } else if (cN != '>') {
                    if (i6 == i5 && k(cN)) {
                        i6 = (this.Q - r6) + this.N;
                        if (i6 - i4 == 3 && ((c = (cArr = this.K)[i4]) == 'x' || c == 'X')) {
                            c2 = cArr[i4 + 1];
                            z2 = false;
                            if (c2 == 'm' || c2 == 'M') {
                                c3 = cArr[i4 + 2];
                                if (c3 == 'l') {
                                    break;
                                }
                                z = r6;
                                if (c3 == 'L') {
                                    break;
                                }
                            } else {
                                z = r6;
                            }
                        }
                        z7 = z2;
                    } else {
                        z = r6;
                        z2 = false;
                        z7 = z2;
                    }
                    if (z6) {
                        z3 = z;
                    } else if (cN != '\r') {
                        boolean z9 = z2;
                        boolean z10 = z;
                        if (cN == '\n') {
                            if (!z8 && this.W) {
                                int i7 = this.V;
                                if (i7 >= this.T.length) {
                                    e(i7);
                                }
                                char[] cArr2 = this.T;
                                int i8 = this.V;
                                this.V = i8 + 1;
                                cArr2[i8] = '\n';
                            }
                        } else if (this.W) {
                            int i9 = this.V;
                            if (i9 >= this.T.length) {
                                e(i9);
                            }
                            char[] cArr3 = this.T;
                            int i10 = this.V;
                            this.V = i10 + 1;
                            cArr3[i10] = cN;
                        }
                        z3 = z10;
                        z8 = z9;
                    } else if (this.W) {
                        z4 = z;
                        i = this.V;
                        if (i >= this.T.length) {
                        }
                        char[] cArr4 = this.T;
                        int i11 = this.V;
                        this.V = i11 + 1;
                        cArr4[i11] = '\n';
                        z3 = z4;
                        z8 = z3 ? 1 : 0;
                    } else {
                        int i12 = this.Q - 1;
                        this.S = i12;
                        if (i12 > this.R) {
                            l();
                            z4 = z;
                            i = this.V;
                            if (i >= this.T.length) {
                                e(i);
                            }
                            char[] cArr42 = this.T;
                            int i112 = this.V;
                            this.V = i112 + 1;
                            cArr42[i112] = '\n';
                            z3 = z4;
                            z8 = z3 ? 1 : 0;
                        } else {
                            z4 = z;
                            this.W = z4;
                            boolean z11 = z2;
                            this.V = z11 ? 1 : 0;
                            this.U = z11 ? 1 : 0;
                            i = this.V;
                            if (i >= this.T.length) {
                            }
                            char[] cArr422 = this.T;
                            int i1122 = this.V;
                            this.V = i1122 + 1;
                            cArr422[i1122] = '\n';
                            z3 = z4;
                            z8 = z3 ? 1 : 0;
                        }
                    }
                    i5 = -1;
                    r6 = z3;
                } else {
                    if (z7) {
                        if (this.d0) {
                            this.S = this.Q - 2;
                            if (z6) {
                                this.V -= r6;
                            }
                        }
                        return r6;
                    }
                    z = r6;
                    z7 = false;
                }
                z2 = false;
                if (z6) {
                }
                i5 = -1;
                r6 = z3;
            } catch (EOFException e) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("processing instruction started on line ");
                stringBuffer.append(i2);
                stringBuffer.append(" and column ");
                stringBuffer.append(i3);
                stringBuffer.append(" was not closed");
                throw new XmlPullParserException(stringBuffer.toString(), this, e);
            }
        }
        if (i4 > 3) {
            throw new XmlPullParserException("processing instruction can not have PITarget with reserveld xml name", this, null);
        }
        if (c != 'x' && c2 != 'm' && c3 != 'l') {
            throw new XmlPullParserException("XMLDecl must have xml name in lowercase", this, null);
        }
        B(cN);
        if (this.d0) {
            this.S = this.Q - 2;
        }
        int i13 = (i4 - this.N) + 3;
        this.i0 = o(this.K, i13, (this.Q - 2) - i13);
        return false;
    }

    public int z() throws XmlPullParserException, IOException {
        char cN = this.b0 ? this.K[this.Q - 1] : n();
        if (this.h == 0) {
            if (cN == 65534) {
                throw new XmlPullParserException("first character in input was UNICODE noncharacter (0xFFFE)- input requires int swapping", this, null);
            }
            if (cN == 65279) {
                cN = n();
            }
        }
        this.b0 = false;
        this.R = this.Q - 1;
        boolean z = this.d0 && !this.c;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (cN == '<') {
                if (z2 && this.d0) {
                    this.S = this.Q - 1;
                    this.b0 = true;
                    this.h = 7;
                    return 7;
                }
                char cN2 = n();
                if (cN2 == '?') {
                    if (!y()) {
                        this.R = this.Q;
                        z2 = false;
                    } else if (this.d0) {
                        this.h = 8;
                        return 8;
                    }
                } else {
                    if (cN2 != '!') {
                        if (cN2 == '/') {
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append("expected start tag name and not ");
                            stringBuffer.append(D(cN2));
                            throw new XmlPullParserException(stringBuffer.toString(), this, null);
                        }
                        if (j(cN2)) {
                            this.f = true;
                            return A();
                        }
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("expected start tag name and not ");
                        stringBuffer2.append(D(cN2));
                        throw new XmlPullParserException(stringBuffer2.toString(), this, null);
                    }
                    char cN3 = n();
                    if (cN3 == 'D') {
                        if (this.c0) {
                            throw new XmlPullParserException("only one docdecl allowed in XML document", this, null);
                        }
                        this.c0 = true;
                        u();
                        if (this.d0) {
                            this.h = 10;
                            return 10;
                        }
                    } else {
                        if (cN3 != '-') {
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append("unexpected markup <!");
                            stringBuffer3.append(D(cN3));
                            throw new XmlPullParserException(stringBuffer3.toString(), this, null);
                        }
                        t();
                        if (this.d0) {
                            this.h = 9;
                            return 9;
                        }
                    }
                }
            } else {
                if (!k(cN)) {
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append("only whitespace content allowed before start tag and not ");
                    stringBuffer4.append(D(cN));
                    throw new XmlPullParserException(stringBuffer4.toString(), this, null);
                }
                if (!z) {
                    z2 = true;
                } else if (cN == '\r') {
                    if (!this.W) {
                        int i = this.Q - 1;
                        this.S = i;
                        if (i > this.R) {
                            l();
                        } else {
                            this.W = true;
                            this.V = 0;
                            this.U = 0;
                        }
                    }
                    int i2 = this.V;
                    if (i2 >= this.T.length) {
                        e(i2);
                    }
                    char[] cArr = this.T;
                    int i3 = this.V;
                    this.V = i3 + 1;
                    cArr[i3] = '\n';
                    z2 = true;
                    z3 = true;
                } else {
                    if (cN == '\n') {
                        if (!z3 && this.W) {
                            int i4 = this.V;
                            if (i4 >= this.T.length) {
                                e(i4);
                            }
                            char[] cArr2 = this.T;
                            int i5 = this.V;
                            this.V = i5 + 1;
                            cArr2[i5] = '\n';
                        }
                    } else if (this.W) {
                        int i6 = this.V;
                        if (i6 >= this.T.length) {
                            e(i6);
                        }
                        char[] cArr3 = this.T;
                        int i7 = this.V;
                        this.V = i7 + 1;
                        cArr3[i7] = cN;
                    }
                    z2 = true;
                    z3 = false;
                }
            }
            cN = n();
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setInput(InputStream inputStream, String str) throws XmlPullParserException {
        InputStreamReader inputStreamReader;
        if (inputStream != null) {
            if (str != null) {
                try {
                    inputStreamReader = new InputStreamReader(inputStream, str);
                } catch (UnsupportedEncodingException e) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("could not create reader for encoding ");
                    stringBuffer.append(str);
                    stringBuffer.append(" : ");
                    stringBuffer.append(e);
                    throw new XmlPullParserException(stringBuffer.toString(), this, e);
                }
            } else {
                inputStreamReader = new InputStreamReader(inputStream);
            }
            setInput(inputStreamReader);
            this.I = str;
            return;
        }
        throw new IllegalArgumentException("input stream can not be null");
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeValue(String str, String str2) {
        if (this.h != 2) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("only START_TAG can have attributes");
            stringBuffer.append(getPositionDescription());
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        if (str2 != null) {
            int i = 0;
            if (this.b) {
                if (str == null) {
                    str = "";
                }
                String str3 = str;
                while (i < this.r) {
                    String str4 = this.v[i];
                    if ((str3 == str4 || str3.equals(str4)) && str2.equals(this.s[i])) {
                        return this.w[i];
                    }
                    i++;
                }
            } else {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str == null) {
                    while (i < this.r) {
                        if (str2.equals(this.s[i])) {
                            return this.w[i];
                        }
                        i++;
                    }
                } else {
                    throw new IllegalArgumentException("when namespaces processing is disabled attribute namespace must be null");
                }
            }
            return null;
        }
        throw new IllegalArgumentException("attribute name can not be null");
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespace() {
        int i = this.h;
        if (i == 2) {
            return this.b ? this.p[this.j] : "";
        }
        if (i == 3) {
            return this.b ? this.p[this.j] : "";
        }
        return null;
    }
}
