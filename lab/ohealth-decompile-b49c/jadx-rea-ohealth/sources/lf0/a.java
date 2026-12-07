package lf0;

import com.oplus.aiunit.vision.e1q;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class a implements e1q {
    public static final String[] D = new String[32];
    public char[] A;
    public int B;
    public boolean C;
    public boolean e;
    public boolean f;
    public Writer i;
    public int j;
    public String[] l;
    public String[] m;
    public int[] n;
    public String[] p;
    public String[] q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int y;
    public int z;
    public final String a = "http://xmlpull.org/v1/doc/features.html#serializer-attvalue-use-apostrophe";
    public final String b = "http://xmlpull.org/v1/doc/features.html#names-interned";
    public final String c = "http://xmlpull.org/v1/doc/properties.html#serializer-indentation";
    public final String d = "http://xmlpull.org/v1/doc/properties.html#serializer-line-separator";
    public String g = null;
    public String h = "\n";
    public int k = 0;
    public int o = 0;
    public boolean x = false;

    static {
        int i = 0;
        while (true) {
            String[] strArr = D;
            if (i >= strArr.length) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("n");
            stringBuffer.append(i);
            strArr[i] = stringBuffer.toString().intern();
            i++;
        }
    }

    public a() {
        String[] strArr = new String[2];
        this.l = strArr;
        this.m = new String[strArr.length];
        this.n = new int[strArr.length];
        String[] strArr2 = new String[8];
        this.p = strArr2;
        this.q = new String[strArr2.length];
    }

    public static void g(StringBuffer stringBuffer, char c) {
        if (c == '\f') {
            stringBuffer.append("\\f");
            return;
        }
        if (c == '\r') {
            stringBuffer.append("\\r");
            return;
        }
        if (c == '\"') {
            stringBuffer.append("\\\"");
            return;
        }
        if (c == '\'') {
            stringBuffer.append("\\'");
            return;
        }
        if (c == '\\') {
            stringBuffer.append("\\\\");
            return;
        }
        switch (c) {
            case '\b':
                stringBuffer.append("\\b");
                break;
            case '\t':
                stringBuffer.append("\\t");
                break;
            case '\n':
                stringBuffer.append("\\n");
                break;
            default:
                if (c >= ' ' && c <= '~') {
                    stringBuffer.append(c);
                    break;
                } else {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("0000");
                    stringBuffer2.append(Integer.toString(c, 16));
                    String string = stringBuffer2.toString();
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("\\u");
                    stringBuffer3.append(string.substring(string.length() - 4, string.length()));
                    stringBuffer.append(stringBuffer3.toString());
                    break;
                }
        }
    }

    public static final String o(String str) {
        if (str == null) {
            return AbstractJsonLexerKt.NULL;
        }
        StringBuffer stringBuffer = new StringBuffer(str.length() + 16);
        stringBuffer.append("'");
        for (int i = 0; i < str.length(); i++) {
            g(stringBuffer, str.charAt(i));
        }
        stringBuffer.append("'");
        return stringBuffer.toString();
    }

    @Override // com.oplus.aiunit.vision.e1q
    public e1q a(String str, String str2) throws IOException {
        if (this.u) {
            i();
        }
        if (this.v && this.k > 0 && this.w) {
            s();
        }
        this.w = true;
        this.t = false;
        this.u = true;
        int i = this.k;
        this.k = i + 1;
        if (i + 2 >= this.m.length) {
            j();
        }
        if (this.x && this.e) {
            h(str);
        }
        this.l[this.k] = (this.e || str == null) ? str : str.intern();
        if (this.x && this.e) {
            h(str2);
        }
        this.m[this.k] = (this.e || str2 == null) ? str2 : str2.intern();
        this.i.write(60);
        if (str != null) {
            if (str.length() <= 0) {
                int i2 = this.o - 1;
                while (true) {
                    if (i2 < 0) {
                        break;
                    }
                    if (this.p[i2] == "") {
                        String str3 = this.q[i2];
                        if (str3 == null) {
                            q("", "");
                        } else if (str3.length() > 0) {
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append("start tag can not be written in empty default namespace as default namespace is currently bound to '");
                            stringBuffer.append(str3);
                            stringBuffer.append("'");
                            throw new IllegalStateException(stringBuffer.toString());
                        }
                    } else {
                        i2--;
                    }
                }
            } else {
                String strN = n(str);
                if (strN.length() > 0) {
                    this.i.write(strN);
                    this.i.write(58);
                }
            }
        }
        this.i.write(str2);
        return this;
    }

    @Override // com.oplus.aiunit.vision.e1q
    public void b() throws IOException {
        while (true) {
            int i = this.k;
            if (i <= 0) {
                this.u = true;
                this.s = true;
                this.r = true;
                this.i.flush();
                return;
            }
            c(this.l[i], this.m[i]);
        }
    }

    @Override // com.oplus.aiunit.vision.e1q
    public e1q c(String str, String str2) throws IOException {
        if (str != null) {
            if (!this.e) {
                str = str.intern();
            } else if (this.x) {
                h(str);
            }
        }
        if (str != this.l[this.k]) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("expected namespace ");
            stringBuffer.append(o(this.l[this.k]));
            stringBuffer.append(" and not ");
            stringBuffer.append(o(str));
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        if (str2 == null) {
            throw new IllegalArgumentException("end tag name can not be null");
        }
        if (this.x && this.e) {
            h(str2);
        }
        if ((!this.e && !str2.equals(this.m[this.k])) || (this.e && str2 != this.m[this.k])) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("expected element name ");
            stringBuffer2.append(o(this.m[this.k]));
            stringBuffer2.append(" and not ");
            stringBuffer2.append(o(str2));
            throw new IllegalArgumentException(stringBuffer2.toString());
        }
        if (this.u) {
            t();
            this.i.write(" />");
            this.k--;
        } else {
            this.k--;
            if (this.v && this.w) {
                s();
            }
            this.i.write("</");
            if (str != null && str.length() > 0) {
                String strN = n(str);
                if (strN.length() > 0) {
                    this.i.write(strN);
                    this.i.write(58);
                }
            }
            this.i.write(str2);
            this.i.write(62);
        }
        this.o = this.n[this.k];
        this.u = false;
        this.w = true;
        return this;
    }

    @Override // com.oplus.aiunit.vision.e1q
    public e1q d(String str, String str2, String str3) throws IOException {
        if (!this.u) {
            throw new IllegalArgumentException("startTag() must be called before attribute()");
        }
        this.i.write(32);
        if (str != null && str.length() > 0) {
            if (!this.e) {
                str = str.intern();
            } else if (this.x) {
                h(str);
            }
            String strN = n(str);
            if (strN.length() == 0) {
                strN = l(str);
            }
            this.i.write(strN);
            this.i.write(58);
        }
        this.i.write(str2);
        this.i.write(61);
        this.i.write(this.f ? 39 : 34);
        r(str3, this.i);
        this.i.write(this.f ? 39 : 34);
        return this;
    }

    @Override // com.oplus.aiunit.vision.e1q
    public void e(OutputStream outputStream, String str) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("output stream can not be null");
        }
        p();
        if (str != null) {
            this.i = new OutputStreamWriter(outputStream, str);
        } else {
            this.i = new OutputStreamWriter(outputStream);
        }
    }

    @Override // com.oplus.aiunit.vision.e1q
    public void f(String str, Boolean bool) throws IOException {
        this.i.write("<?xml version=\"1.0\"");
        if (str != null) {
            this.i.write(" encoding='");
            this.i.write(str);
            this.i.write(39);
        }
        if (bool != null) {
            if (bool.booleanValue()) {
                this.i.write(" standalone='yes'");
            } else {
                this.i.write(" standalone='no'");
            }
        }
        this.i.write("?>");
    }

    public final void h(String str) {
        if (this.e && str != str.intern()) {
            throw new IllegalArgumentException("all names passed as arguments must be internedwhen NAMES INTERNED feature is enabled");
        }
    }

    public void i() throws IOException {
        if (this.r) {
            throw new IllegalArgumentException("trying to write past already finished output");
        }
        if (this.t) {
            throw new IllegalArgumentException("startTag() must be called immediately after setPrefix()");
        }
        if (!this.u) {
            throw new IllegalArgumentException("trying to close start tag that is not opened");
        }
        t();
        this.i.write(62);
        this.n[this.k] = this.o;
        this.u = false;
    }

    public void j() {
        String[] strArr = this.m;
        int length = strArr.length;
        int i = this.k;
        int i2 = (i >= 7 ? i * 2 : 8) + 2;
        boolean z = length > 0;
        String[] strArr2 = new String[i2];
        if (z) {
            System.arraycopy(strArr, 0, strArr2, 0, length);
        }
        this.m = strArr2;
        String[] strArr3 = new String[i2];
        if (z) {
            System.arraycopy(this.l, 0, strArr3, 0, length);
        }
        this.l = strArr3;
        int[] iArr = new int[i2];
        if (z) {
            System.arraycopy(this.n, 0, iArr, 0, length);
        } else {
            iArr[0] = 0;
        }
        this.n = iArr;
    }

    public void k() {
        int i = this.o;
        int i2 = i > 7 ? i * 2 : 8;
        String[] strArr = new String[i2];
        String[] strArr2 = new String[i2];
        String[] strArr3 = this.p;
        if (strArr3 != null) {
            System.arraycopy(strArr3, 0, strArr, 0, i);
            System.arraycopy(this.q, 0, strArr2, 0, this.o);
        }
        this.p = strArr;
        this.q = strArr2;
    }

    public final String l(String str) {
        String strIntern;
        int i = this.j + 1;
        this.j = i;
        String[] strArr = D;
        if (i < strArr.length) {
            strIntern = strArr[i];
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("n");
            stringBuffer.append(this.j);
            strIntern = stringBuffer.toString().intern();
        }
        for (int i2 = this.o - 1; i2 >= 0; i2--) {
            String str2 = this.p[i2];
        }
        if (this.o >= this.p.length) {
            k();
        }
        String[] strArr2 = this.p;
        int i3 = this.o;
        strArr2[i3] = strIntern;
        this.q[i3] = str;
        this.o = i3 + 1;
        return strIntern;
    }

    public String m(String str, boolean z) {
        if (!this.e) {
            str = str.intern();
        } else if (this.x) {
            h(str);
        } else if (str == null) {
            throw new IllegalArgumentException("namespace must be not null");
        }
        for (int i = this.o - 1; i >= 0; i--) {
            if (str == this.q[i]) {
                String str2 = this.p[i];
                for (int i2 = this.o - 1; i2 > i; i2--) {
                    String str3 = this.p[i2];
                }
                return str2;
            }
        }
        if (z) {
            return l(str);
        }
        return null;
    }

    public String n(String str) {
        return m(str, true);
    }

    public void p() {
        this.i = null;
        this.j = 0;
        this.k = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.n;
            if (i >= iArr.length) {
                this.o = 0;
                String[] strArr = this.p;
                strArr[0] = "xmlns";
                String[] strArr2 = this.q;
                strArr2[0] = "http://www.w3.org/2000/xmlns/";
                this.o = 1;
                strArr[1] = "xml";
                strArr2[1] = "http://www.w3.org/XML/1998/namespace";
                this.o = 1 + 1;
                this.r = false;
                this.s = false;
                this.t = false;
                this.u = false;
                this.w = false;
                return;
            }
            this.m[i] = null;
            this.l[i] = null;
            iArr[i] = 2;
            i++;
        }
    }

    public void q(String str, String str2) throws IOException {
        if (this.u) {
            i();
        }
        if (str == null) {
            str = "";
        }
        if (!this.e) {
            str = str.intern();
        } else if (this.x) {
            h(str);
        }
        for (int i = this.n[this.k]; i < this.o; i++) {
            if (str == this.p[i]) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("duplicated prefix ");
                stringBuffer.append(o(str));
                throw new IllegalStateException(stringBuffer.toString());
            }
        }
        if (!this.e) {
            str2 = str2.intern();
        } else if (this.x) {
            h(str2);
        } else if (str2 == null) {
            throw new IllegalArgumentException("namespace must be not null");
        }
        if (this.o >= this.p.length) {
            k();
        }
        String[] strArr = this.p;
        int i2 = this.o;
        strArr[i2] = str;
        this.q[i2] = str2;
        this.o = i2 + 1;
        this.t = true;
    }

    public void r(String str, Writer writer) throws IOException {
        boolean z = this.f;
        int i = z ? 39 : 34;
        String str2 = z ? "&apos;" : "&quot;";
        int iIndexOf = str.indexOf(60);
        int iIndexOf2 = str.indexOf(38);
        int iIndexOf3 = str.indexOf(i);
        int i2 = 0;
        while (true) {
            if (iIndexOf == -1 && iIndexOf2 == -1 && iIndexOf3 == -1) {
                if (i2 > 0) {
                    writer.write(str.substring(i2));
                    return;
                } else {
                    writer.write(str);
                    return;
                }
            }
            if (iIndexOf3 != -1 && ((iIndexOf2 == -1 || (iIndexOf2 != -1 && iIndexOf3 < iIndexOf2)) && (iIndexOf == -1 || (iIndexOf != -1 && iIndexOf3 < iIndexOf)))) {
                if (i2 < iIndexOf3) {
                    writer.write(str.substring(i2, iIndexOf3));
                }
                writer.write(str2);
                i2 = iIndexOf3 + 1;
                iIndexOf3 = str.indexOf(i, i2);
            } else if (iIndexOf2 != -1 && ((iIndexOf3 == -1 || (iIndexOf3 != -1 && iIndexOf2 < iIndexOf3)) && (iIndexOf == -1 || (iIndexOf != -1 && iIndexOf2 < iIndexOf)))) {
                if (i2 < iIndexOf2) {
                    writer.write(str.substring(i2, iIndexOf2));
                }
                writer.write("&amp;");
                i2 = iIndexOf2 + 1;
                iIndexOf2 = str.indexOf(38, i2);
            } else {
                if (iIndexOf == -1 || ((iIndexOf3 != -1 && (iIndexOf3 == -1 || iIndexOf >= iIndexOf3)) || (iIndexOf2 != -1 && (iIndexOf2 == -1 || iIndexOf >= iIndexOf2)))) {
                    break;
                }
                if (i2 < iIndexOf) {
                    writer.write(str.substring(i2, iIndexOf));
                }
                writer.write("&lt;");
                i2 = iIndexOf + 1;
                iIndexOf = str.indexOf(60, i2);
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("wrong state #1 posLt=");
        stringBuffer.append(iIndexOf);
        stringBuffer.append(" posAmp=");
        stringBuffer.append(iIndexOf2);
        stringBuffer.append(" posQuot=");
        stringBuffer.append(iIndexOf3);
        stringBuffer.append(" for ");
        stringBuffer.append(str);
        throw new IllegalStateException(stringBuffer.toString());
    }

    public void s() throws IOException {
        int i = this.C ? 0 : this.y;
        int i2 = this.k;
        int i3 = this.B;
        if (i2 > i3) {
            i2 = i3;
        }
        this.i.write(this.A, i, (i2 * this.z) + this.y);
    }

    public final void t() throws IOException {
        for (int i = this.n[this.k - 1]; i < this.o; i++) {
            if (this.p[i] != "") {
                this.i.write(" xmlns:");
                this.i.write(this.p[i]);
                this.i.write(61);
            } else {
                this.i.write(" xmlns=");
            }
            int i2 = 34;
            this.i.write(this.f ? 39 : 34);
            r(this.q[i], this.i);
            Writer writer = this.i;
            if (this.f) {
                i2 = 39;
            }
            writer.write(i2);
        }
    }
}
