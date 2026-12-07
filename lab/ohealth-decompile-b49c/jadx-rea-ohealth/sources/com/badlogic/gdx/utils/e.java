package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.JsonValue;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.fb1;
import com.oplus.aiunit.vision.rm7;
import com.oplus.aiunit.vision.ygl;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import kotlin.io.encoding.Base64;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class e implements fb1 {
    public static final byte[] e = d();
    public static final short[] f = h();
    public static final char[] g = l();
    public static final byte[] h = j();
    public static final byte[] i = i();
    public static final short[] j = f();
    public static final byte[] k = g();
    public static final byte[] l = m();
    public static final byte[] m = k();
    public static final byte[] n = e();
    public final bn0<JsonValue> a = new bn0<>(8);
    public JsonValue b;
    public JsonValue c;
    public boolean d;

    public static byte[] d() {
        return new byte[]{0, 1, 1, 1, 2, 1, 3, 1, 4, 1, 5, 1, 6, 1, 7, 1, 8, 2, 0, 7, 2, 0, 8, 2, 1, 3, 2, 1, 5};
    }

    public static byte[] e() {
        return new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0};
    }

    public static short[] f() {
        return new short[]{0, 0, 11, 14, 16, 19, 28, 34, 40, 43, 54, 62, 70, 79, 81, 90, 93, 96, 105, 108, 111, 113, 116, 119, 130, 138, 146, 157, 159, 170, 173, 176, 187, 190, 193, 196, 201, 206, 207};
    }

    public static byte[] g() {
        return new byte[]{1, 1, 2, 3, 4, 3, 5, 3, 6, 1, 0, 7, 7, 3, 8, 3, 9, 9, 3, 11, 11, 12, 13, 14, 3, 15, 11, 10, 16, 16, 17, 18, 16, 3, 19, 19, 20, 21, 19, 3, 22, 22, 3, 21, 21, 24, 3, 25, 3, 26, 3, 27, 21, 23, 28, 29, 29, 28, 30, 31, 32, 3, 33, 34, 34, 33, 13, FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_SEEKER, 15, 3, 34, 34, 12, FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_PROVIDER, 37, 3, 15, 34, 10, 16, 3, FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_PROVIDER, FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_PROVIDER, 12, 3, 38, 3, 3, FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_PROVIDER, 10, 39, 39, 3, 40, 40, 3, 13, 13, 12, 3, 41, 3, 15, 13, 10, 42, 42, 3, 43, 43, 3, 28, 3, 44, 44, 3, 45, 45, 3, 47, 47, 48, 49, 50, 3, 51, 52, 53, 47, 46, 54, 55, 55, 54, 56, 57, 58, 3, 59, 60, 60, 59, 49, Base64.padSymbol, 52, 3, 60, 60, 48, 62, 63, 3, 51, 52, 53, 60, 46, 54, 3, 62, 62, 48, 3, 64, 3, 51, 3, 53, 62, 46, 65, 65, 3, 66, 66, 3, 49, 49, 48, 3, 67, 3, 51, 52, 53, 49, 46, 68, 68, 3, 69, 69, 3, 70, 70, 3, 8, 8, 71, 8, 3, 72, 72, 73, 72, 3, 3, 3, 0};
    }

    public static short[] h() {
        return new short[]{0, 0, 11, 13, 14, 16, 25, 31, 37, 39, 50, 57, 64, 73, 74, 83, 85, 87, 96, 98, 100, 101, 103, 105, 116, 123, 130, 141, 142, 153, 155, 157, 168, 170, 172, 174, 179, 184, 184};
    }

    public static byte[] i() {
        return new byte[]{0, 1, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0};
    }

    public static byte[] j() {
        return new byte[]{0, 9, 2, 1, 2, 7, 4, 4, 2, 9, 7, 7, 7, 1, 7, 2, 2, 7, 2, 2, 1, 2, 2, 9, 7, 7, 9, 1, 9, 2, 2, 9, 2, 2, 2, 3, 3, 0, 0};
    }

    public static byte[] k() {
        return new byte[]{13, 0, 15, 0, 0, 7, 3, 11, 1, 11, 17, 0, 20, 0, 0, 5, 1, 1, 1, 0, 0, 0, 11, 13, 15, 0, 7, 3, 1, 1, 1, 1, 23, 0, 0, 0, 0, 0, 0, 11, 11, 0, 11, 11, 11, 11, 13, 0, 15, 0, 0, 7, 9, 3, 1, 1, 1, 1, 26, 0, 0, 0, 0, 0, 0, 11, 11, 0, 11, 11, 11, 1, 0, 0};
    }

    public static char[] l() {
        return new char[]{'\r', ' ', '\"', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.COLON, AbstractJsonLexerKt.BEGIN_LIST, AbstractJsonLexerKt.END_LIST, AbstractJsonLexerKt.BEGIN_OBJ, '\t', '\n', '*', '/', '\"', '*', '/', '\r', ' ', '\"', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.COLON, AbstractJsonLexerKt.END_OBJ, '\t', '\n', '\r', ' ', '/', AbstractJsonLexerKt.COLON, '\t', '\n', '\r', ' ', '/', AbstractJsonLexerKt.COLON, '\t', '\n', '*', '/', '\r', ' ', '\"', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.COLON, AbstractJsonLexerKt.BEGIN_LIST, AbstractJsonLexerKt.END_LIST, AbstractJsonLexerKt.BEGIN_OBJ, '\t', '\n', '\t', '\n', '\r', ' ', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.END_OBJ, '\t', '\n', '\r', ' ', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.END_OBJ, '\r', ' ', '\"', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.COLON, AbstractJsonLexerKt.END_OBJ, '\t', '\n', '\"', '\r', ' ', '\"', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.COLON, AbstractJsonLexerKt.END_OBJ, '\t', '\n', '*', '/', '*', '/', '\r', ' ', '\"', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.COLON, AbstractJsonLexerKt.END_OBJ, '\t', '\n', '*', '/', '*', '/', '\"', '*', '/', '*', '/', '\r', ' ', '\"', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.COLON, AbstractJsonLexerKt.BEGIN_LIST, AbstractJsonLexerKt.END_LIST, AbstractJsonLexerKt.BEGIN_OBJ, '\t', '\n', '\t', '\n', '\r', ' ', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.END_LIST, '\t', '\n', '\r', ' ', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.END_LIST, '\r', ' ', '\"', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.COLON, AbstractJsonLexerKt.BEGIN_LIST, AbstractJsonLexerKt.END_LIST, AbstractJsonLexerKt.BEGIN_OBJ, '\t', '\n', '\"', '\r', ' ', '\"', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.COLON, AbstractJsonLexerKt.BEGIN_LIST, AbstractJsonLexerKt.END_LIST, AbstractJsonLexerKt.BEGIN_OBJ, '\t', '\n', '*', '/', '*', '/', '\r', ' ', '\"', AbstractJsonLexerKt.COMMA, '/', AbstractJsonLexerKt.COLON, AbstractJsonLexerKt.BEGIN_LIST, AbstractJsonLexerKt.END_LIST, AbstractJsonLexerKt.BEGIN_OBJ, '\t', '\n', '*', '/', '*', '/', '*', '/', '\r', ' ', '/', '\t', '\n', '\r', ' ', '/', '\t', '\n', 0};
    }

    public static byte[] m() {
        return new byte[]{FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_SEEKER, 1, 3, 0, 4, FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_PROVIDER, FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_PROVIDER, FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_PROVIDER, FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_PROVIDER, 1, 6, 5, 13, 17, 22, 37, 7, 8, 9, 7, 8, 9, 7, 10, 20, 21, 11, 11, 11, 12, 17, 19, 37, 11, 12, 19, 14, 16, 15, 14, 12, 18, 17, 11, 9, 5, 24, 23, 27, 31, 34, 25, 38, 25, 25, 26, 31, 33, 38, 25, 26, 33, 28, 30, 29, 28, 26, 32, 31, 25, 23, 2, FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_PROVIDER, 2};
    }

    @Override // com.oplus.aiunit.vision.fb1
    public JsonValue a(rm7 rm7Var) {
        try {
            try {
                return p(rm7Var.r("UTF-8"));
            } catch (Exception e2) {
                throw new SerializationException("Error parsing file: " + rm7Var, e2);
            }
        } catch (Exception e3) {
            throw new SerializationException("Error reading file: " + rm7Var, e3);
        }
    }

    public final void b(String str, JsonValue jsonValue) {
        jsonValue.R(str);
        JsonValue jsonValue2 = this.c;
        if (jsonValue2 == null) {
            this.c = jsonValue;
            this.b = jsonValue;
        } else if (jsonValue2.v() || this.c.D()) {
            this.c.a(jsonValue);
        } else {
            this.b = this.c;
        }
    }

    public void c(String str, boolean z) {
        b(str, new JsonValue(z));
    }

    public void n(String str, double d, String str2) {
        b(str, new JsonValue(d, str2));
    }

    public void o(String str, long j2, String str2) {
        b(str, new JsonValue(j2, str2));
    }

    public JsonValue p(Reader reader) {
        char[] cArr = new char[1024];
        int i2 = 0;
        while (true) {
            try {
                try {
                    int i3 = reader.read(cArr, i2, cArr.length - i2);
                    if (i3 == -1) {
                        ygl.a(reader);
                        return q(cArr, 0, i2);
                    }
                    if (i3 == 0) {
                        char[] cArr2 = new char[cArr.length * 2];
                        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                        cArr = cArr2;
                    } else {
                        i2 += i3;
                    }
                } catch (IOException e2) {
                    throw new SerializationException("Error reading input.", e2);
                }
            } catch (Throwable th) {
                ygl.a(reader);
                throw th;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:3|(1:(3:379|5|(2:374|(3:361|8|(1:11))(2:12|(5:372|235|162|383|380)(3:369|236|(3:238|384|380)(1:373))))(1:13))(5:14|(2:362|16)(1:(2:363|19))|17|385|380))|347|20|(4:22|(4:26|27|(2:29|388)(1:(2:32|389)(6:387|33|50|(3:52|53|(2:54|(6:349|56|57|313|(1:(5:316|(3:318|(2:320|399)(1:400)|321)|398|322|323)(2:324|(2:326|(2:332|333)(2:330|331))(1:(2:336|337))))|338)(2:376|231)))(2:375|233)|232|(0)(0)))|30)|386|24)(1:36)|25|353|37|(3:39|(1:(1:437)(3:42|(2:44|439)(2:46|(2:48|440)(2:438|49))|45))|41)|50|(0)(0)|232|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:246|(1:248)|249|(1:251)(3:(4:253|(2:255|256)(3:258|259|(2:261|262)(2:264|(2:266|267)(6:268|(1:(4:270|271|(2:283|436)(4:273|(1:284)(2:277|(2:279|(1:281))(0))|285|434)|286)(2:432|287))|(4:289|345|290|301)(3:293|(1:295)|301)|313|(0)|338)))|257|301)(1:299)|300|301)|355|302|(2:428|304)(2:305|430)) */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0214, code lost:
    
        r5 = r10;
        r12 = r13;
        r13 = r14;
        r14 = r15;
        r15 = r16;
        r9 = r24;
        r10 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0409, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x040a, code lost:
    
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x043e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:57:0x0109. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b4 A[LOOP:7: B:341:0x017c->B:130:0x01b4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c6 A[Catch: RuntimeException -> 0x013a, LOOP:6: B:134:0x01be->B:136:0x01c6, LOOP_END, TryCatch #5 {RuntimeException -> 0x013a, blocks: (B:248:0x0389, B:256:0x03a3, B:262:0x03b7, B:267:0x03c2, B:270:0x03cb, B:60:0x0118, B:134:0x01be, B:136:0x01c6, B:138:0x01d2, B:141:0x01de, B:143:0x01e4, B:144:0x01e7, B:145:0x01eb, B:147:0x01ef, B:149:0x01f5), top: B:351:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0352 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x034a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x033d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef A[Catch: RuntimeException -> 0x0099, TRY_LEAVE, TryCatch #6 {RuntimeException -> 0x0099, blocks: (B:37:0x00a3, B:39:0x00a9, B:41:0x00b1, B:42:0x00b4, B:44:0x00ca, B:46:0x00d1, B:48:0x00d7, B:49:0x00da, B:50:0x00e1, B:52:0x00ef, B:27:0x007e, B:29:0x0088, B:32:0x0091, B:33:0x0094), top: B:353:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0171 A[LOOP:5: B:343:0x0143->B:99:0x0171, LOOP_END] */
    /* JADX WARN: Type inference failed for: r0v53, types: [int[]] */
    /* JADX WARN: Type inference failed for: r0v60, types: [int[]] */
    /* JADX WARN: Type inference failed for: r16v17, types: [int] */
    /* JADX WARN: Type inference failed for: r16v18, types: [int] */
    /* JADX WARN: Type inference failed for: r16v9, types: [int] */
    /* JADX WARN: Type inference failed for: r19v6, types: [int] */
    /* JADX WARN: Type inference failed for: r22v22, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int[]] */
    /* JADX WARN: Type inference failed for: r8v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonValue q(char[] cArr, int i2, int i3) {
        String str;
        String str2;
        int i4;
        int i5;
        byte[] bArr;
        int i6;
        int i7;
        byte b;
        String str3;
        String str4;
        int i8;
        RuntimeException runtimeException;
        char c;
        short s;
        int i9;
        short s2;
        byte b2;
        byte b3;
        byte b4;
        int i10;
        byte[] bArr2;
        byte b5;
        int i11;
        int i12;
        int i13;
        this.d = false;
        int i14 = 0;
        char c2 = 0;
        int i15 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        byte[] bArrCopyOf = new int[4];
        byte b6 = 1;
        String str5 = null;
        int i16 = i2;
        while (true) {
            str = AbstractJsonLexerKt.NULL;
            str2 = "false";
            byte b7 = b6;
            try {
                if (c2 != 0) {
                    i4 = i15;
                    if (c2 != 1) {
                        if (c2 == 2) {
                            i5 = i14;
                            bArr = bArrCopyOf;
                            b6 = b7;
                            i15 = i4;
                            if (b6 == 0) {
                                c2 = 5;
                                i14 = i5;
                                bArrCopyOf = bArr;
                            } else {
                                i16++;
                                if (i16 != i3) {
                                    i14 = i5;
                                    bArrCopyOf = bArr;
                                    c2 = 1;
                                }
                            }
                        } else if (c2 == 4) {
                            b6 = b7;
                            i15 = i4;
                        }
                    }
                } else {
                    i4 = i15;
                    if (i16 == i3) {
                        c2 = 4;
                    } else if (b7 == 0) {
                        c2 = 5;
                    }
                    b6 = b7;
                    i15 = i4;
                }
            } catch (RuntimeException e2) {
                e = e2;
                i16 = i9;
                runtimeException = e;
                i6 = i16;
                JsonValue jsonValue = this.b;
                this.b = null;
                this.c = null;
                if (!this.d) {
                }
                return jsonValue;
            }
            short s3 = f[b7];
            short s4 = j[b7];
            byte b8 = h[b7];
            if (b8 > 0) {
                ?? r22 = s3 + b8;
                int i17 = s3;
                c = 2;
                int i18 = r22 - 1;
                while (i18 >= i17) {
                    int i19 = i17 + ((i18 - i17) >> 1);
                    i9 = i16;
                    char c3 = cArr[i9];
                    short s5 = s3;
                    char c4 = g[i19];
                    if (c3 < c4) {
                        i18 = i19 - 1;
                    } else if (c3 > c4) {
                        i17 = i19 + 1;
                    } else {
                        s2 = s4 + (i19 - s5);
                        byte b9 = k[s2];
                        byte b10 = l[b9];
                        b2 = m[b9];
                        if (b2 == 0) {
                            int i20 = b2 + 1;
                            byte b11 = e[b2];
                            boolean z4 = z3;
                            i6 = i9;
                            boolean z5 = z2;
                            String str6 = str5;
                            boolean z6 = z;
                            int i21 = i20;
                            i15 = i4;
                            while (true) {
                                ?? r19 = b11 - 1;
                                if (b11 > 0) {
                                    try {
                                        int i22 = i21 + 1;
                                        switch (e[i21]) {
                                            case 0:
                                                i10 = i14;
                                                bArr2 = bArrCopyOf;
                                                b5 = b10;
                                                z5 = true;
                                                b11 = r19;
                                                i21 = i22;
                                                i14 = i10;
                                                bArrCopyOf = bArr2;
                                                b10 = b5;
                                            case 1:
                                                b5 = b10;
                                                String str7 = new String(cArr, i15, i6 - i15);
                                                if (z6) {
                                                    str7 = v(str7);
                                                }
                                                if (z5) {
                                                    i10 = i14;
                                                    bArr2 = bArrCopyOf;
                                                    z5 = false;
                                                } else {
                                                    if (z4) {
                                                        if (str7.equals("true")) {
                                                            c(str6, true);
                                                        } else if (str7.equals("false")) {
                                                            c(str6, false);
                                                        } else if (str7.equals(AbstractJsonLexerKt.NULL)) {
                                                            u(str6, null);
                                                        } else {
                                                            boolean z7 = false;
                                                            boolean z8 = true;
                                                            while (true) {
                                                                if (i15 < i6) {
                                                                    i10 = i14;
                                                                    char c5 = cArr[i15];
                                                                    bArr2 = bArrCopyOf;
                                                                    if (c5 != '+') {
                                                                        if (c5 == 'E' || c5 == 'e') {
                                                                            z7 = true;
                                                                            z8 = false;
                                                                        } else if (c5 == '-') {
                                                                            continue;
                                                                        } else if (c5 != '.') {
                                                                            switch (c5) {
                                                                                case '0':
                                                                                case '1':
                                                                                case '2':
                                                                                case '3':
                                                                                case '4':
                                                                                case '5':
                                                                                case '6':
                                                                                case '7':
                                                                                case '8':
                                                                                case '9':
                                                                                    break;
                                                                                default:
                                                                                    z7 = false;
                                                                                    z8 = false;
                                                                                    break;
                                                                            }
                                                                        }
                                                                    }
                                                                    i15++;
                                                                    i14 = i10;
                                                                    bArrCopyOf = bArr2;
                                                                } else {
                                                                    i10 = i14;
                                                                    bArr2 = bArrCopyOf;
                                                                }
                                                            }
                                                            if (z7) {
                                                                try {
                                                                    n(str6, Double.parseDouble(str7), str7);
                                                                } catch (NumberFormatException unused) {
                                                                }
                                                                str7 = null;
                                                            } else {
                                                                if (z8) {
                                                                    o(str6, Long.parseLong(str7), str7);
                                                                }
                                                                str7 = null;
                                                            }
                                                        }
                                                        i10 = i14;
                                                        bArr2 = bArrCopyOf;
                                                        str7 = null;
                                                    } else {
                                                        i10 = i14;
                                                        bArr2 = bArrCopyOf;
                                                    }
                                                    u(str6, str7);
                                                    str7 = null;
                                                }
                                                if (this.d) {
                                                    break;
                                                } else {
                                                    str6 = str7;
                                                    i15 = i6;
                                                    z4 = false;
                                                    b11 = r19;
                                                    i21 = i22;
                                                    i14 = i10;
                                                    bArrCopyOf = bArr2;
                                                    b10 = b5;
                                                }
                                                break;
                                            case 2:
                                                byte b12 = b10;
                                                t(str6);
                                                if (this.d) {
                                                    break;
                                                } else {
                                                    if (i14 == bArrCopyOf.length) {
                                                        bArrCopyOf = Arrays.copyOf((int[]) bArrCopyOf, bArrCopyOf.length * 2);
                                                    }
                                                    bArrCopyOf[i14] = b12;
                                                    i14++;
                                                    i16 = i6;
                                                    z = z6;
                                                    z2 = z5;
                                                    z3 = z4;
                                                    b6 = 5;
                                                    c2 = c;
                                                    str5 = null;
                                                    break;
                                                }
                                            case 3:
                                                r();
                                                if (this.d) {
                                                    break;
                                                } else {
                                                    i14--;
                                                    b4 = bArrCopyOf[i14];
                                                    break;
                                                }
                                            case 4:
                                                byte b13 = b10;
                                                s(str6);
                                                if (this.d) {
                                                    break;
                                                } else {
                                                    if (i14 == bArrCopyOf.length) {
                                                        bArrCopyOf = Arrays.copyOf((int[]) bArrCopyOf, bArrCopyOf.length * 2);
                                                    }
                                                    bArrCopyOf[i14] = b13;
                                                    i14++;
                                                    i16 = i6;
                                                    z = z6;
                                                    z2 = z5;
                                                    z3 = z4;
                                                    c2 = c;
                                                    str5 = null;
                                                    b6 = 23;
                                                    break;
                                                }
                                            case 5:
                                                r();
                                                if (this.d) {
                                                    break;
                                                } else {
                                                    i14--;
                                                    b4 = bArrCopyOf[i14];
                                                    break;
                                                }
                                            case 6:
                                                b5 = b10;
                                                int i23 = i6 + 1;
                                                if (cArr[i6] == '/') {
                                                    while (i23 != i3 && cArr[i23] != '\n') {
                                                        i23++;
                                                    }
                                                    i6 = i23 - 1;
                                                } else {
                                                    while (true) {
                                                        i11 = i23 + 1;
                                                        if (i11 >= i3 || (cArr[i23] == '*' && cArr[i11] == '/')) {
                                                        }
                                                        i23 = i11;
                                                    }
                                                    i6 = i11;
                                                }
                                                i10 = i14;
                                                bArr2 = bArrCopyOf;
                                                b11 = r19;
                                                i21 = i22;
                                                i14 = i10;
                                                bArrCopyOf = bArr2;
                                                b10 = b5;
                                                break;
                                            case 7:
                                                char c6 = '\r';
                                                if (z5) {
                                                    i12 = i6;
                                                    z6 = false;
                                                    while (true) {
                                                        try {
                                                            char c7 = cArr[i12];
                                                            b5 = b10;
                                                            if (c7 != '\n' && c7 != '\r') {
                                                                if (c7 == '/') {
                                                                    int i24 = i12 + 1;
                                                                    if (i24 != i3) {
                                                                        char c8 = cArr[i24];
                                                                        if (c8 == '/' || c8 == '*') {
                                                                        }
                                                                    }
                                                                    i12++;
                                                                    if (i12 == i3) {
                                                                    }
                                                                } else if (c7 != ':') {
                                                                    if (c7 == '\\') {
                                                                        z6 = true;
                                                                    }
                                                                    i12++;
                                                                    if (i12 == i3) {
                                                                        b10 = b5;
                                                                    }
                                                                }
                                                            }
                                                        } catch (RuntimeException e3) {
                                                            e = e3;
                                                            i16 = i12;
                                                            runtimeException = e;
                                                            i6 = i16;
                                                            JsonValue jsonValue2 = this.b;
                                                            this.b = null;
                                                            this.c = null;
                                                            if (!this.d) {
                                                            }
                                                            return jsonValue2;
                                                        }
                                                    }
                                                    i13 = i12 - 1;
                                                    while (Character.isSpace(cArr[i13])) {
                                                        i13--;
                                                    }
                                                    i10 = i14;
                                                    bArr2 = bArrCopyOf;
                                                    i15 = i6;
                                                    z4 = true;
                                                    i6 = i13;
                                                } else {
                                                    b5 = b10;
                                                    int i25 = i6;
                                                    boolean z9 = false;
                                                    while (true) {
                                                        try {
                                                            char c9 = cArr[i25];
                                                            if (c9 != '\n' && c9 != c6 && c9 != ',') {
                                                                if (c9 == '/') {
                                                                    int i26 = i25 + 1;
                                                                    if (i26 != i3) {
                                                                        char c10 = cArr[i26];
                                                                        if (c10 == '/' || c10 == '*') {
                                                                        }
                                                                    }
                                                                    i25++;
                                                                    if (i25 == i3) {
                                                                    }
                                                                } else if (c9 != '}') {
                                                                    if (c9 == '\\') {
                                                                        z9 = true;
                                                                    } else if (c9 != ']') {
                                                                    }
                                                                    i25++;
                                                                    if (i25 == i3) {
                                                                        c6 = '\r';
                                                                    }
                                                                }
                                                            }
                                                        } catch (RuntimeException e4) {
                                                            e = e4;
                                                            i16 = i25;
                                                            runtimeException = e;
                                                            i6 = i16;
                                                            JsonValue jsonValue22 = this.b;
                                                            this.b = null;
                                                            this.c = null;
                                                            if (!this.d) {
                                                            }
                                                            return jsonValue22;
                                                        }
                                                    }
                                                    z6 = z9;
                                                    i12 = i25;
                                                    i13 = i12 - 1;
                                                    while (Character.isSpace(cArr[i13])) {
                                                    }
                                                    i10 = i14;
                                                    bArr2 = bArrCopyOf;
                                                    i15 = i6;
                                                    z4 = true;
                                                    i6 = i13;
                                                }
                                                b11 = r19;
                                                i21 = i22;
                                                i14 = i10;
                                                bArrCopyOf = bArr2;
                                                b10 = b5;
                                                break;
                                            case 8:
                                                int i27 = i6 + 1;
                                                i16 = i27;
                                                boolean z10 = false;
                                                do {
                                                    try {
                                                        char c11 = cArr[i16];
                                                        if (c11 != '\"') {
                                                            if (c11 == '\\') {
                                                                i16++;
                                                                z10 = true;
                                                            }
                                                            i16++;
                                                        }
                                                        z6 = z10;
                                                        i13 = i16 - 1;
                                                        i10 = i14;
                                                        bArr2 = bArrCopyOf;
                                                        b5 = b10;
                                                        i15 = i27;
                                                        i6 = i13;
                                                        b11 = r19;
                                                        i21 = i22;
                                                        i14 = i10;
                                                        bArrCopyOf = bArr2;
                                                        b10 = b5;
                                                    } catch (RuntimeException e5) {
                                                        e = e5;
                                                        runtimeException = e;
                                                        i6 = i16;
                                                        JsonValue jsonValue222 = this.b;
                                                        this.b = null;
                                                        this.c = null;
                                                        if (!this.d) {
                                                        }
                                                        return jsonValue222;
                                                    }
                                                } while (i16 != i3);
                                                z6 = z10;
                                                i13 = i16 - 1;
                                                i10 = i14;
                                                bArr2 = bArrCopyOf;
                                                b5 = b10;
                                                i15 = i27;
                                                i6 = i13;
                                                b11 = r19;
                                                i21 = i22;
                                                i14 = i10;
                                                bArrCopyOf = bArr2;
                                                b10 = b5;
                                                break;
                                            default:
                                                i10 = i14;
                                                bArr2 = bArrCopyOf;
                                                b5 = b10;
                                                b11 = r19;
                                                i21 = i22;
                                                i14 = i10;
                                                bArrCopyOf = bArr2;
                                                b10 = b5;
                                        }
                                    } catch (RuntimeException e6) {
                                        e = e6;
                                        i16 = i6;
                                    }
                                    JsonValue jsonValue2222 = this.b;
                                    this.b = null;
                                    this.c = null;
                                    if (!this.d) {
                                        if (i6 < i3) {
                                            int i28 = 1;
                                            for (int i29 = 0; i29 < i6; i29++) {
                                                if (cArr[i29] == '\n') {
                                                    i28++;
                                                }
                                            }
                                            int iMax = Math.max(0, i6 - 32);
                                            throw new SerializationException("Error parsing JSON on line " + i28 + " near: " + new String(cArr, iMax, i6 - iMax) + "*ERROR*" + new String(cArr, i6, Math.min(64, i3 - i6)), runtimeException);
                                        }
                                        bn0<JsonValue> bn0Var = this.a;
                                        if (bn0Var.j != 0) {
                                            JsonValue jsonValuePeek = bn0Var.peek();
                                            this.a.clear();
                                            if (jsonValuePeek == null || !jsonValuePeek.D()) {
                                                throw new SerializationException("Error parsing JSON, unmatched bracket.");
                                            }
                                            throw new SerializationException("Error parsing JSON, unmatched brace.");
                                        }
                                        if (runtimeException != null) {
                                            throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                        }
                                    }
                                    return jsonValue2222;
                                }
                                i5 = i14;
                                bArr = bArrCopyOf;
                                b3 = b10;
                                i16 = i6;
                                z = z6;
                                str5 = str6;
                                z2 = z5;
                                z3 = z4;
                            }
                        } else {
                            i5 = i14;
                            bArr = bArrCopyOf;
                            b3 = b10;
                            i15 = i4;
                            i16 = i9;
                        }
                        b6 = b3;
                        if (b6 == 0) {
                        }
                    }
                    i16 = i9;
                    s3 = s5;
                }
                s3 = r22;
                s = s4 + b8;
            } else {
                c = 2;
                s = s4;
            }
            i9 = i16;
            byte b14 = i[b7];
            s2 = s;
            if (b14 > 0) {
                int i30 = ((b14 << 1) + s3) - 2;
                int i31 = s3;
                int i32 = b14;
                while (true) {
                    if (i30 >= i31) {
                        int i33 = i31 + (((i30 - i31) >> 1) & (-2));
                        int i34 = i32;
                        char c12 = cArr[i9];
                        char[] cArr2 = g;
                        short s6 = s3;
                        if (c12 < cArr2[i33]) {
                            i30 = i33 - 2;
                        } else if (c12 > cArr2[i33 + 1]) {
                            i31 = i33 + 2;
                        } else {
                            i32 = (i33 - s6) >> 1;
                        }
                        i32 = i34;
                        s3 = s6;
                    }
                }
                s2 = s + i32;
            }
            byte b92 = k[s2];
            byte b102 = l[b92];
            b2 = m[b92];
            if (b2 == 0) {
            }
            b6 = b3;
            if (b6 == 0) {
            }
        }
        if (i16 == i3) {
            try {
                byte b15 = n[b6];
                i7 = b15 + 1;
                b = e[b15];
            } catch (RuntimeException e7) {
                e = e7;
            }
            while (true) {
                ?? r8 = b - 1;
                if (b > 0) {
                    int i35 = i7 + 1;
                    if (e[i7] != 1) {
                        str3 = str2;
                        str4 = str;
                        i8 = i16;
                    } else {
                        String str8 = new String(cArr, i15, i16 - i15);
                        if (z) {
                            str8 = v(str8);
                        }
                        String str9 = str8;
                        if (z2) {
                            str3 = str2;
                            str4 = str;
                            i8 = i16;
                            z2 = false;
                        } else {
                            if (z3) {
                                if (str9.equals("true")) {
                                    c(str5, true);
                                } else if (str9.equals(str2)) {
                                    c(str5, false);
                                } else {
                                    if (!str9.equals(str)) {
                                        boolean z11 = true;
                                        boolean z12 = false;
                                        while (true) {
                                            if (i15 < i16) {
                                                char c13 = cArr[i15];
                                                str3 = str2;
                                                if (c13 != '+') {
                                                    if (c13 != 'E' && c13 != 'e') {
                                                        if (c13 != '-') {
                                                            if (c13 != '.') {
                                                                switch (c13) {
                                                                    case '0':
                                                                    case '1':
                                                                    case '2':
                                                                    case '3':
                                                                    case '4':
                                                                    case '5':
                                                                    case '6':
                                                                    case '7':
                                                                    case '8':
                                                                    case '9':
                                                                        break;
                                                                    default:
                                                                        z12 = false;
                                                                        z11 = false;
                                                                        break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    z12 = true;
                                                    z11 = false;
                                                }
                                                i15++;
                                                str2 = str3;
                                            } else {
                                                str3 = str2;
                                            }
                                        }
                                        if (z12) {
                                            str4 = str;
                                            i8 = i16;
                                            try {
                                                n(str5, Double.parseDouble(str9), str9);
                                            } catch (NumberFormatException unused2) {
                                            }
                                            str9 = null;
                                        } else {
                                            str4 = str;
                                            i8 = i16;
                                            if (z11) {
                                                o(str5, Long.parseLong(str9), str9);
                                            }
                                            str9 = null;
                                        }
                                        JsonValue jsonValue22222 = this.b;
                                        this.b = null;
                                        this.c = null;
                                        if (!this.d) {
                                        }
                                        return jsonValue22222;
                                    }
                                    u(str5, null);
                                }
                                str3 = str2;
                                str4 = str;
                                i8 = i16;
                                str9 = null;
                            } else {
                                str3 = str2;
                                str4 = str;
                                i8 = i16;
                            }
                            u(str5, str9);
                            str9 = null;
                        }
                        if (this.d) {
                            i6 = i8;
                        } else {
                            i15 = i8;
                            str5 = str9;
                            z3 = false;
                        }
                    }
                    str = str4;
                    i16 = i8;
                    b = r8;
                    i7 = i35;
                    str2 = str3;
                }
            }
        }
        i16 = i16;
        i6 = i16;
        runtimeException = null;
        JsonValue jsonValue222222 = this.b;
        this.b = null;
        this.c = null;
        if (!this.d) {
        }
        return jsonValue222222;
    }

    public void r() {
        this.b = this.a.pop();
        bn0<JsonValue> bn0Var = this.a;
        this.c = bn0Var.j > 0 ? bn0Var.peek() : null;
    }

    public void s(String str) {
        JsonValue jsonValue = new JsonValue(JsonValue.ValueType.array);
        if (this.c != null) {
            b(str, jsonValue);
        }
        this.a.a(jsonValue);
        this.c = jsonValue;
    }

    public void t(String str) {
        JsonValue jsonValue = new JsonValue(JsonValue.ValueType.object);
        if (this.c != null) {
            b(str, jsonValue);
        }
        this.a.a(jsonValue);
        this.c = jsonValue;
    }

    public void u(String str, String str2) {
        b(str, new JsonValue(str2));
    }

    public String v(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 16);
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\\') {
                sb.append(cCharAt);
                i2 = i3;
            } else {
                if (i3 == length) {
                    break;
                }
                int i4 = i2 + 2;
                char cCharAt2 = str.charAt(i3);
                if (cCharAt2 == 'u') {
                    i2 += 6;
                    sb.append(Character.toChars(Integer.parseInt(str.substring(i4, i2), 16)));
                } else {
                    if (cCharAt2 != '\"' && cCharAt2 != '/' && cCharAt2 != '\\') {
                        if (cCharAt2 == 'b') {
                            cCharAt2 = '\b';
                        } else if (cCharAt2 == 'f') {
                            cCharAt2 = '\f';
                        } else if (cCharAt2 == 'n') {
                            cCharAt2 = '\n';
                        } else if (cCharAt2 == 'r') {
                            cCharAt2 = '\r';
                        } else {
                            if (cCharAt2 != 't') {
                                throw new SerializationException("Illegal escaped character: \\" + cCharAt2);
                            }
                            cCharAt2 = '\t';
                        }
                    }
                    sb.append(cCharAt2);
                    i2 = i4;
                }
            }
        }
        return sb.toString();
    }
}
