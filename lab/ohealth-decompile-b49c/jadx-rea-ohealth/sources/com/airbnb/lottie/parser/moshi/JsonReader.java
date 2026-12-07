package com.airbnb.lottie.parser.moshi;

import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.opd;
import com.oplus.aiunit.vision.uia;
import com.oplus.aiunit.vision.x22;
import com.oplus.aiunit.vision.y22;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.ByteString;

/* loaded from: classes9.dex */
public abstract class JsonReader implements Closeable {
    public static final String[] o = new String[128];
    public int i;
    public int[] j = new int[32];
    public String[] k = new String[32];
    public int[] l = new int[32];
    public boolean m;
    public boolean n;

    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    public static final class a {
        public final String[] a;
        public final opd b;

        public a(String[] strArr, opd opdVar) {
            this.a = strArr;
            this.b = opdVar;
        }

        public static a a(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                l22 l22Var = new l22();
                for (int i = 0; i < strArr.length; i++) {
                    JsonReader.s0(l22Var, strArr[i]);
                    l22Var.readByte();
                    byteStringArr[i] = l22Var.A();
                }
                return new a((String[]) strArr.clone(), opd.h(byteStringArr));
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    static {
        for (int i = 0; i <= 31; i++) {
            o[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = o;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public static JsonReader m0(y22 y22Var) {
        return new com.airbnb.lottie.parser.moshi.a(y22Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void s0(x22 x22Var, String str) throws IOException {
        String str2;
        String[] strArr = o;
        x22Var.u(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        x22Var.k(str, i, i2);
                    }
                    x22Var.P(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                }
                x22Var.P(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            x22Var.k(str, i, length);
        }
        x22Var.u(34);
    }

    public abstract void B() throws IOException;

    public abstract void C() throws IOException;

    public abstract void S() throws IOException;

    public abstract boolean T() throws IOException;

    public abstract boolean W() throws IOException;

    public abstract double Y() throws IOException;

    public abstract int f0() throws IOException;

    public abstract String g0() throws IOException;

    public final String getPath() {
        return uia.a(this.i, this.j, this.k, this.l);
    }

    public abstract String l0() throws IOException;

    public abstract Token n0() throws IOException;

    public final void o0(int i) {
        int i2 = this.i;
        int[] iArr = this.j;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.j = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.k;
            this.k = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.l;
            this.l = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.j;
        int i3 = this.i;
        this.i = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract int p0(a aVar) throws IOException;

    public abstract void q0() throws IOException;

    public abstract void r0() throws IOException;

    public final JsonEncodingException t0(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + getPath());
    }

    public abstract void v() throws IOException;
}
