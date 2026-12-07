package com.airbnb.lottie.parser.moshi;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.y22;
import java.io.EOFException;
import java.io.IOException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okio.ByteString;

/* loaded from: classes9.dex */
public final class a extends JsonReader {
    public static final ByteString v = ByteString.encodeUtf8("'\\");
    public static final ByteString w = ByteString.encodeUtf8("\"\\");
    public static final ByteString x = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    public static final ByteString y = ByteString.encodeUtf8("\n\r");
    public static final ByteString z = ByteString.encodeUtf8("*/");
    public final y22 p;
    public final l22 q;
    public int r = 0;
    public long s;
    public int t;

    @Nullable
    public String u;

    public a(y22 y22Var) {
        if (y22Var == null) {
            throw new NullPointerException("source == null");
        }
        this.p = y22Var;
        this.q = y22Var.getBufferField();
        o0(6);
    }

    public final String A0() throws IOException {
        long jI = this.p.i(x);
        l22 l22Var = this.q;
        return jI != -1 ? l22Var.q(jI) : l22Var.D();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void B() throws IOException {
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 1) {
            o0(3);
            this.r = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + n0() + " at path " + getPath());
    }

    public final int B0() throws IOException {
        String str;
        String str2;
        int i;
        byte bO0 = this.q.o0(0L);
        if (bO0 == 116 || bO0 == 84) {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (bO0 == 102 || bO0 == 70) {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (bO0 != 110 && bO0 != 78) {
                return 0;
            }
            str = AbstractJsonLexerKt.NULL;
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.p.request(i3)) {
                return 0;
            }
            byte bO02 = this.q.o0(i2);
            if (bO02 != str.charAt(i2) && bO02 != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.p.request(length + 1) && x0(this.q.o0(length))) {
            return 0;
        }
        this.q.skip(length);
        this.r = i;
        return i;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void C() throws IOException {
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + n0() + " at path " + getPath());
        }
        int i = this.i;
        this.i = i - 1;
        int[] iArr = this.l;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.r = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
    
        if (x0(r1) != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        if (r6 != 2) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        if (r7 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0093, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0095, code lost:
    
        if (r10 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0099, code lost:
    
        if (r8 != r16) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009b, code lost:
    
        if (r10 != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009d, code lost:
    
        if (r10 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a0, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a1, code lost:
    
        r19.s = r8;
        r19.q.skip(r5);
        r19.r = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ad, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ae, code lost:
    
        if (r6 == 2) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b0, code lost:
    
        if (r6 == 4) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b3, code lost:
    
        if (r6 != 7) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b6, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b7, code lost:
    
        r19.t = r5;
        r19.r = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bd, code lost:
    
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00be, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int C0() throws IOException {
        long j;
        int i;
        boolean z2 = true;
        int i2 = 0;
        char c = 0;
        long j2 = 0;
        boolean z3 = false;
        while (true) {
            int i3 = i2 + 1;
            if (!this.p.request(i3)) {
                j = 0;
                i = 0;
                break;
            }
            j = 0;
            byte bO0 = this.q.o0(i2);
            i = 0;
            if (bO0 != 43) {
                if (bO0 == 69 || bO0 == 101) {
                    if (c != 2 && c != 4) {
                        return 0;
                    }
                    c = 5;
                } else if (bO0 != 45) {
                    if (bO0 != 46) {
                        if (bO0 < 48 || bO0 > 57) {
                            break;
                        }
                        if (c == 1 || c == 0) {
                            j2 = -(bO0 - 48);
                            c = 2;
                        } else if (c == 2) {
                            if (j2 == 0) {
                                return 0;
                            }
                            long j3 = (10 * j2) - (bO0 - 48);
                            z2 &= j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2);
                            j2 = j3;
                        } else if (c == 3) {
                            c = 4;
                        } else if (c == 5 || c == 6) {
                            c = 7;
                        }
                    } else {
                        if (c != 2) {
                            return 0;
                        }
                        c = 3;
                    }
                } else if (c == 0) {
                    c = 1;
                    z3 = true;
                } else if (c != 5) {
                    return 0;
                }
                i2 = i3;
            } else if (c != 5) {
                return 0;
            }
            c = 6;
            i2 = i3;
        }
    }

    public final char D0() throws IOException {
        int i;
        if (!this.p.request(1L)) {
            throw t0("Unterminated escape sequence");
        }
        byte b = this.q.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            if (this.m) {
                return (char) b;
            }
            throw t0("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.p.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bO0 = this.q.o0(i2);
            char c2 = (char) (c << 4);
            if (bO0 >= 48 && bO0 <= 57) {
                i = bO0 - 48;
            } else if (bO0 >= 97 && bO0 <= 102) {
                i = bO0 - 87;
            } else {
                if (bO0 < 65 || bO0 > 70) {
                    throw t0("\\u" + this.q.q(4L));
                }
                i = bO0 - 55;
            }
            c = (char) (c2 + i);
        }
        this.q.skip(4L);
        return c;
    }

    public final void E0(ByteString byteString) throws IOException {
        while (true) {
            long jI = this.p.i(byteString);
            if (jI == -1) {
                throw t0("Unterminated string");
            }
            if (this.q.o0(jI) != 92) {
                this.q.skip(jI + 1);
                return;
            } else {
                this.q.skip(jI + 1);
                D0();
            }
        }
    }

    public final boolean F0() throws IOException {
        long jG = this.p.g(z);
        boolean z2 = jG != -1;
        l22 l22Var = this.q;
        l22Var.skip(z2 ? jG + r1.size() : l22Var.getSize());
        return z2;
    }

    public final void G0() throws IOException {
        long jI = this.p.i(y);
        l22 l22Var = this.q;
        l22Var.skip(jI != -1 ? jI + 1 : l22Var.getSize());
    }

    public final void H0() throws IOException {
        long jI = this.p.i(x);
        l22 l22Var = this.q;
        if (jI == -1) {
            jI = l22Var.getSize();
        }
        l22Var.skip(jI);
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void S() throws IOException {
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + n0() + " at path " + getPath());
        }
        int i = this.i;
        int i2 = i - 1;
        this.i = i2;
        this.k[i2] = null;
        int[] iArr = this.l;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.r = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean T() throws IOException {
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        return (iV0 == 2 || iV0 == 4 || iV0 == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean W() throws IOException {
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 5) {
            this.r = 0;
            int[] iArr = this.l;
            int i = this.i - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iV0 == 6) {
            this.r = 0;
            int[] iArr2 = this.l;
            int i2 = this.i - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + n0() + " at path " + getPath());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public double Y() throws IOException, NumberFormatException {
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 16) {
            this.r = 0;
            int[] iArr = this.l;
            int i = this.i - 1;
            iArr[i] = iArr[i] + 1;
            return this.s;
        }
        if (iV0 == 17) {
            this.u = this.q.q(this.t);
        } else if (iV0 == 9) {
            this.u = z0(w);
        } else if (iV0 == 8) {
            this.u = z0(v);
        } else if (iV0 == 10) {
            this.u = A0();
        } else if (iV0 != 11) {
            throw new JsonDataException("Expected a double but was " + n0() + " at path " + getPath());
        }
        this.r = 11;
        try {
            double d = Double.parseDouble(this.u);
            if (this.m || !(Double.isNaN(d) || Double.isInfinite(d))) {
                this.u = null;
                this.r = 0;
                int[] iArr2 = this.l;
                int i2 = this.i - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return d;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.u + " at path " + getPath());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.r = 0;
        this.j[0] = 8;
        this.i = 1;
        this.q.v();
        this.p.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int f0() throws IOException, NumberFormatException {
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 16) {
            long j = this.s;
            int i = (int) j;
            if (j == i) {
                this.r = 0;
                int[] iArr = this.l;
                int i2 = this.i - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new JsonDataException("Expected an int but was " + this.s + " at path " + getPath());
        }
        if (iV0 == 17) {
            this.u = this.q.q(this.t);
        } else if (iV0 == 9 || iV0 == 8) {
            String strZ0 = iV0 == 9 ? z0(w) : z0(v);
            this.u = strZ0;
            try {
                int i3 = Integer.parseInt(strZ0);
                this.r = 0;
                int[] iArr2 = this.l;
                int i4 = this.i - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iV0 != 11) {
            throw new JsonDataException("Expected an int but was " + n0() + " at path " + getPath());
        }
        this.r = 11;
        try {
            double d = Double.parseDouble(this.u);
            int i5 = (int) d;
            if (i5 == d) {
                this.u = null;
                this.r = 0;
                int[] iArr3 = this.l;
                int i6 = this.i - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new JsonDataException("Expected an int but was " + this.u + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.u + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String g0() throws IOException {
        String strZ0;
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 14) {
            strZ0 = A0();
        } else if (iV0 == 13) {
            strZ0 = z0(w);
        } else if (iV0 == 12) {
            strZ0 = z0(v);
        } else {
            if (iV0 != 15) {
                throw new JsonDataException("Expected a name but was " + n0() + " at path " + getPath());
            }
            strZ0 = this.u;
        }
        this.r = 0;
        this.k[this.i - 1] = strZ0;
        return strZ0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String l0() throws IOException {
        String strQ;
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 10) {
            strQ = A0();
        } else if (iV0 == 9) {
            strQ = z0(w);
        } else if (iV0 == 8) {
            strQ = z0(v);
        } else if (iV0 == 11) {
            strQ = this.u;
            this.u = null;
        } else if (iV0 == 16) {
            strQ = Long.toString(this.s);
        } else {
            if (iV0 != 17) {
                throw new JsonDataException("Expected a string but was " + n0() + " at path " + getPath());
            }
            strQ = this.q.q(this.t);
        }
        this.r = 0;
        int[] iArr = this.l;
        int i = this.i - 1;
        iArr[i] = iArr[i] + 1;
        return strQ;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public JsonReader.Token n0() throws IOException {
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        switch (iV0) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int p0(JsonReader.a aVar) throws IOException {
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 < 12 || iV0 > 15) {
            return -1;
        }
        if (iV0 == 15) {
            return w0(this.u, aVar);
        }
        int iQ = this.p.Q(aVar.b);
        if (iQ != -1) {
            this.r = 0;
            this.k[this.i - 1] = aVar.a[iQ];
            return iQ;
        }
        String str = this.k[this.i - 1];
        String strG0 = g0();
        int iW0 = w0(strG0, aVar);
        if (iW0 == -1) {
            this.r = 15;
            this.u = strG0;
            this.k[this.i - 1] = str;
        }
        return iW0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void q0() throws IOException {
        if (this.n) {
            throw new JsonDataException("Cannot skip unexpected " + n0() + " at " + getPath());
        }
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 14) {
            H0();
        } else if (iV0 == 13) {
            E0(w);
        } else if (iV0 == 12) {
            E0(v);
        } else if (iV0 != 15) {
            throw new JsonDataException("Expected a name but was " + n0() + " at path " + getPath());
        }
        this.r = 0;
        this.k[this.i - 1] = AbstractJsonLexerKt.NULL;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void r0() throws IOException {
        if (this.n) {
            throw new JsonDataException("Cannot skip unexpected " + n0() + " at " + getPath());
        }
        int i = 0;
        do {
            int iV0 = this.r;
            if (iV0 == 0) {
                iV0 = v0();
            }
            if (iV0 == 3) {
                o0(1);
            } else if (iV0 == 1) {
                o0(3);
            } else {
                if (iV0 == 4) {
                    i--;
                    if (i < 0) {
                        throw new JsonDataException("Expected a value but was " + n0() + " at path " + getPath());
                    }
                    this.i--;
                } else if (iV0 == 2) {
                    i--;
                    if (i < 0) {
                        throw new JsonDataException("Expected a value but was " + n0() + " at path " + getPath());
                    }
                    this.i--;
                } else if (iV0 == 14 || iV0 == 10) {
                    H0();
                } else if (iV0 == 9 || iV0 == 13) {
                    E0(w);
                } else if (iV0 == 8 || iV0 == 12) {
                    E0(v);
                } else if (iV0 == 17) {
                    this.q.skip(this.t);
                } else if (iV0 == 18) {
                    throw new JsonDataException("Expected a value but was " + n0() + " at path " + getPath());
                }
                this.r = 0;
            }
            i++;
            this.r = 0;
        } while (i != 0);
        int[] iArr = this.l;
        int i2 = this.i;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.k[i2 - 1] = AbstractJsonLexerKt.NULL;
    }

    public String toString() {
        return "JsonReader(" + this.p + ")";
    }

    public final void u0() throws IOException {
        if (!this.m) {
            throw t0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void v() throws IOException {
        int iV0 = this.r;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 3) {
            o0(1);
            this.l[this.i - 1] = 0;
            this.r = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + n0() + " at path " + getPath());
        }
    }

    public final int v0() throws IOException {
        int[] iArr = this.j;
        int i = this.i;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iY0 = y0(true);
            this.q.readByte();
            if (iY0 != 44) {
                if (iY0 != 59) {
                    if (iY0 != 93) {
                        throw t0("Unterminated array");
                    }
                    this.r = 4;
                    return 4;
                }
                u0();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5) {
                    int iY02 = y0(true);
                    this.q.readByte();
                    if (iY02 != 44) {
                        if (iY02 != 59) {
                            if (iY02 != 125) {
                                throw t0("Unterminated object");
                            }
                            this.r = 2;
                            return 2;
                        }
                        u0();
                    }
                }
                int iY03 = y0(true);
                if (iY03 == 34) {
                    this.q.readByte();
                    this.r = 13;
                    return 13;
                }
                if (iY03 == 39) {
                    this.q.readByte();
                    u0();
                    this.r = 12;
                    return 12;
                }
                if (iY03 != 125) {
                    u0();
                    if (!x0((char) iY03)) {
                        throw t0("Expected name");
                    }
                    this.r = 14;
                    return 14;
                }
                if (i2 == 5) {
                    throw t0("Expected name");
                }
                this.q.readByte();
                this.r = 2;
                return 2;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iY04 = y0(true);
                this.q.readByte();
                if (iY04 != 58) {
                    if (iY04 != 61) {
                        throw t0("Expected ':'");
                    }
                    u0();
                    if (this.p.request(1L) && this.q.o0(0L) == 62) {
                        this.q.readByte();
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (y0(false) == -1) {
                    this.r = 18;
                    return 18;
                }
                u0();
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iY05 = y0(true);
        if (iY05 == 34) {
            this.q.readByte();
            this.r = 9;
            return 9;
        }
        if (iY05 == 39) {
            u0();
            this.q.readByte();
            this.r = 8;
            return 8;
        }
        if (iY05 != 44 && iY05 != 59) {
            if (iY05 == 91) {
                this.q.readByte();
                this.r = 3;
                return 3;
            }
            if (iY05 != 93) {
                if (iY05 == 123) {
                    this.q.readByte();
                    this.r = 1;
                    return 1;
                }
                int iB0 = B0();
                if (iB0 != 0) {
                    return iB0;
                }
                int iC0 = C0();
                if (iC0 != 0) {
                    return iC0;
                }
                if (!x0(this.q.o0(0L))) {
                    throw t0("Expected value");
                }
                u0();
                this.r = 10;
                return 10;
            }
            if (i2 == 1) {
                this.q.readByte();
                this.r = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            throw t0("Unexpected value");
        }
        u0();
        this.r = 7;
        return 7;
    }

    public final int w0(String str, JsonReader.a aVar) {
        int length = aVar.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(aVar.a[i])) {
                this.r = 0;
                this.k[this.i - 1] = str;
                return i;
            }
        }
        return -1;
    }

    public final boolean x0(int i) throws IOException {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        u0();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        r6.q.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2 != 47) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r6.p.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        u0();
        r3 = r6.q.o0(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r3 == 42) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6.q.readByte();
        r6.q.readByte();
        G0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r6.q.readByte();
        r6.q.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (F0() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        throw t0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (r2 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        u0();
        G0();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int y0(boolean z2) throws IOException {
        byte bO0;
        while (true) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (!this.p.request(i2)) {
                    if (z2) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bO0 = this.q.o0(i);
                if (bO0 != 10 && bO0 != 32 && bO0 != 13 && bO0 != 9) {
                    break;
                }
                i = i2;
            }
        }
        return bO0;
    }

    public final String z0(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jI = this.p.i(byteString);
            if (jI == -1) {
                throw t0("Unterminated string");
            }
            if (this.q.o0(jI) != 92) {
                if (sb == null) {
                    String strQ = this.q.q(jI);
                    this.q.readByte();
                    return strQ;
                }
                sb.append(this.q.q(jI));
                this.q.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.q.q(jI));
            this.q.readByte();
            sb.append(D0());
        }
    }
}
