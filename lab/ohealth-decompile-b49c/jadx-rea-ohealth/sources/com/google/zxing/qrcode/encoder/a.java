package com.google.zxing.qrcode.encoder;

import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.encoder.MinimalEncoder;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.bql;
import com.oplus.aiunit.vision.fo1;
import com.oplus.aiunit.vision.n52;
import com.oplus.aiunit.vision.rib;
import com.oplus.aiunit.vision.t4f;
import com.oplus.aiunit.vision.tbo;
import com.oplus.aiunit.vision.ul1;
import com.oplus.aiunit.vision.wqg;
import com.oplus.aiunit.vision.xc8;
import com.oplus.aiunit.vision.z9b;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class a {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    /* renamed from: com.google.zxing.qrcode.encoder.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0259a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Mode.values().length];
            a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void a(String str, ul1 ul1Var, Charset charset) {
        for (byte b2 : str.getBytes(charset)) {
            ul1Var.c(b2, 8);
        }
    }

    public static void b(CharSequence charSequence, ul1 ul1Var) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iP = p(charSequence.charAt(i));
            if (iP == -1) {
                throw new WriterException();
            }
            int i2 = i + 1;
            if (i2 < length) {
                int iP2 = p(charSequence.charAt(i2));
                if (iP2 == -1) {
                    throw new WriterException();
                }
                ul1Var.c((iP * 45) + iP2, 11);
                i += 2;
            } else {
                ul1Var.c(iP, 6);
                i = i2;
            }
        }
    }

    public static void c(String str, Mode mode, ul1 ul1Var, Charset charset) throws WriterException {
        int i = C0259a.a[mode.ordinal()];
        if (i == 1) {
            h(str, ul1Var);
            return;
        }
        if (i == 2) {
            b(str, ul1Var);
            return;
        }
        if (i == 3) {
            a(str, ul1Var, charset);
        } else {
            if (i == 4) {
                e(str, ul1Var);
                return;
            }
            throw new WriterException("Invalid mode: " + mode);
        }
    }

    public static void d(CharacterSetECI characterSetECI, ul1 ul1Var) {
        ul1Var.c(Mode.ECI.getBits(), 4);
        ul1Var.c(characterSetECI.getValue(), 8);
    }

    public static void e(String str, ul1 ul1Var) throws WriterException {
        int i;
        Charset charset = bql.b;
        if (charset == null) {
            throw new WriterException("SJIS Charset not supported on this platform");
        }
        byte[] bytes = str.getBytes(charset);
        if (bytes.length % 2 != 0) {
            throw new WriterException("Kanji byte size not even");
        }
        int length = bytes.length - 1;
        for (int i2 = 0; i2 < length; i2 += 2) {
            int i3 = ((bytes[i2] & 255) << 8) | (bytes[i2 + 1] & 255);
            int i4 = 33088;
            if (i3 >= 33088 && i3 <= 40956) {
                i = i3 - i4;
            } else if (i3 < 57408 || i3 > 60351) {
                i = -1;
            } else {
                i4 = 49472;
                i = i3 - i4;
            }
            if (i == -1) {
                throw new WriterException("Invalid byte sequence");
            }
            ul1Var.c(((i >> 8) * 192) + (i & 255), 13);
        }
    }

    public static void f(int i, tbo tboVar, Mode mode, ul1 ul1Var) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(tboVar);
        int i2 = 1 << characterCountBits;
        if (i < i2) {
            ul1Var.c(i, characterCountBits);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    public static void g(Mode mode, ul1 ul1Var) {
        ul1Var.c(mode.getBits(), 4);
    }

    public static void h(CharSequence charSequence, ul1 ul1Var) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iCharAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                ul1Var.c((iCharAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    ul1Var.c((iCharAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    ul1Var.c(iCharAt, 4);
                }
            }
        }
    }

    public static int i(Mode mode, ul1 ul1Var, ul1 ul1Var2, tbo tboVar) {
        return ul1Var.l() + mode.getCharacterCountBits(tboVar) + ul1Var2.l();
    }

    public static int j(n52 n52Var) {
        return z9b.a(n52Var) + z9b.c(n52Var) + z9b.d(n52Var) + z9b.e(n52Var);
    }

    public static int k(ul1 ul1Var, ErrorCorrectionLevel errorCorrectionLevel, tbo tboVar, n52 n52Var) throws WriterException {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            rib.a(ul1Var, errorCorrectionLevel, tboVar, i3, n52Var);
            int iJ = j(n52Var);
            if (iJ < i) {
                i2 = i3;
                i = iJ;
            }
        }
        return i2;
    }

    public static Mode l(String str, Charset charset) {
        Charset charset2 = bql.b;
        if (charset2 != null && charset2.equals(charset) && s(str)) {
            return Mode.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z2 = true;
            } else {
                if (p(cCharAt) == -1) {
                    return Mode.BYTE;
                }
                z = true;
            }
        }
        return z ? Mode.ALPHANUMERIC : z2 ? Mode.NUMERIC : Mode.BYTE;
    }

    public static tbo m(int i, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            tbo tboVarI = tbo.i(i2);
            if (v(i, tboVarI, errorCorrectionLevel)) {
                return tboVarI;
            }
        }
        throw new WriterException("Data too big");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static t4f n(String str, ErrorCorrectionLevel errorCorrectionLevel, Map<EncodeHintType, ?> map) throws NumberFormatException, WriterException {
        boolean z;
        boolean z2;
        tbo tboVarT;
        Mode mode;
        tbo tboVarE;
        ul1 ul1Var;
        CharacterSetECI characterSetECI;
        int iK;
        boolean z3 = false;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.GS1_FORMAT;
            z = map.containsKey(encodeHintType) && Boolean.parseBoolean(map.get(encodeHintType).toString());
        }
        if (map != null) {
            EncodeHintType encodeHintType2 = EncodeHintType.QR_COMPACT;
            z2 = map.containsKey(encodeHintType2) && Boolean.parseBoolean(map.get(encodeHintType2).toString());
        }
        Charset charsetForName = b;
        if (map != null && map.containsKey(EncodeHintType.CHARACTER_SET)) {
            z3 = true;
        }
        if (z3) {
            try {
                charsetForName = Charset.forName(map.get(EncodeHintType.CHARACTER_SET).toString());
            } catch (UnsupportedCharsetException unused) {
            }
        }
        if (z2) {
            mode = Mode.BYTE;
            if (charsetForName.equals(b)) {
                charsetForName = null;
            }
            MinimalEncoder.c cVarI = MinimalEncoder.i(str, null, charsetForName, z, errorCorrectionLevel);
            ul1Var = new ul1();
            cVarI.b(ul1Var);
            tboVarE = cVarI.e();
        } else {
            Mode modeL = l(str, charsetForName);
            ul1 ul1Var2 = new ul1();
            Mode mode2 = Mode.BYTE;
            if (modeL == mode2 && z3 && (characterSetECI = CharacterSetECI.getCharacterSetECI(charsetForName)) != null) {
                d(characterSetECI, ul1Var2);
            }
            if (z) {
                g(Mode.FNC1_FIRST_POSITION, ul1Var2);
            }
            g(modeL, ul1Var2);
            ul1 ul1Var3 = new ul1();
            c(str, modeL, ul1Var3, charsetForName);
            if (map != null) {
                EncodeHintType encodeHintType3 = EncodeHintType.QR_VERSION;
                if (map.containsKey(encodeHintType3)) {
                    tboVarT = tbo.i(Integer.parseInt(map.get(encodeHintType3).toString()));
                    if (!v(i(modeL, ul1Var2, ul1Var3, tboVarT), tboVarT, errorCorrectionLevel)) {
                        throw new WriterException("Data too big for requested version");
                    }
                } else {
                    tboVarT = t(errorCorrectionLevel, modeL, ul1Var2, ul1Var3);
                }
                ul1 ul1Var4 = new ul1();
                ul1Var4.b(ul1Var2);
                f(modeL == mode2 ? ul1Var3.m() : str.length(), tboVarT, modeL, ul1Var4);
                ul1Var4.b(ul1Var3);
                mode = modeL;
                tboVarE = tboVarT;
                ul1Var = ul1Var4;
            }
        }
        tbo.b bVarF = tboVarE.f(errorCorrectionLevel);
        int iH = tboVarE.h() - bVarF.d();
        u(iH, ul1Var);
        ul1 ul1VarR = r(ul1Var, tboVarE.h(), iH, bVarF.c());
        t4f t4fVar = new t4f();
        t4fVar.c(errorCorrectionLevel);
        t4fVar.f(mode);
        t4fVar.g(tboVarE);
        int iE = tboVarE.e();
        n52 n52Var = new n52(iE, iE);
        if (map != null) {
            EncodeHintType encodeHintType4 = EncodeHintType.QR_MASK_PATTERN;
            if (map.containsKey(encodeHintType4)) {
                iK = Integer.parseInt(map.get(encodeHintType4).toString());
                if (!t4f.b(iK)) {
                    iK = -1;
                }
            }
        }
        if (iK == -1) {
            iK = k(ul1VarR, errorCorrectionLevel, tboVarE, n52Var);
        }
        t4fVar.d(iK);
        rib.a(ul1VarR, errorCorrectionLevel, tboVarE, iK, n52Var);
        t4fVar.e(n52Var);
        return t4fVar;
    }

    public static byte[] o(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new wqg(xc8.l).b(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    public static int p(int i) {
        int[] iArr = a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    public static void q(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
        if (i4 >= i3) {
            throw new WriterException("Block ID too large");
        }
        int i5 = i % i3;
        int i6 = i3 - i5;
        int i7 = i / i3;
        int i8 = i7 + 1;
        int i9 = i2 / i3;
        int i10 = i9 + 1;
        int i11 = i7 - i9;
        int i12 = i8 - i10;
        if (i11 != i12) {
            throw new WriterException("EC bytes mismatch");
        }
        if (i3 != i6 + i5) {
            throw new WriterException("RS blocks mismatch");
        }
        if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
            throw new WriterException("Total bytes mismatch");
        }
        if (i4 < i6) {
            iArr[0] = i9;
            iArr2[0] = i11;
        } else {
            iArr[0] = i10;
            iArr2[0] = i12;
        }
    }

    public static ul1 r(ul1 ul1Var, int i, int i2, int i3) throws WriterException {
        if (ul1Var.m() != i2) {
            throw new WriterException("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i3);
        int i4 = 0;
        int i5 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i4 < i3) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int i6 = i;
            int i7 = i2;
            int i8 = i3;
            q(i6, i7, i8, i4, iArr, iArr2);
            int i9 = iArr[0];
            byte[] bArr = new byte[i9];
            ul1Var.s(i5 * 8, bArr, 0, i9);
            byte[] bArrO = o(bArr, iArr2[0]);
            arrayList.add(new fo1(bArr, bArrO));
            iMax = Math.max(iMax, i9);
            iMax2 = Math.max(iMax2, bArrO.length);
            i5 += iArr[0];
            i4++;
            i = i6;
            i2 = i7;
            i3 = i8;
        }
        int i10 = i;
        if (i2 != i5) {
            throw new WriterException("Data bytes does not match offset");
        }
        ul1 ul1Var2 = new ul1();
        for (int i11 = 0; i11 < iMax; i11++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrA = ((fo1) it.next()).a();
                if (i11 < bArrA.length) {
                    ul1Var2.c(bArrA[i11], 8);
                }
            }
        }
        for (int i12 = 0; i12 < iMax2; i12++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrB = ((fo1) it2.next()).b();
                if (i12 < bArrB.length) {
                    ul1Var2.c(bArrB[i12], 8);
                }
            }
        }
        if (i10 == ul1Var2.m()) {
            return ul1Var2;
        }
        throw new WriterException("Interleaving error: " + i10 + " and " + ul1Var2.m() + " differ.");
    }

    public static boolean s(String str) {
        byte[] bytes = str.getBytes(bql.b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i = 0; i < length; i += 2) {
            int i2 = bytes[i] & 255;
            if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                return false;
            }
        }
        return true;
    }

    public static tbo t(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, ul1 ul1Var, ul1 ul1Var2) throws WriterException {
        return m(i(mode, ul1Var, ul1Var2, m(i(mode, ul1Var, ul1Var2, tbo.i(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    public static void u(int i, ul1 ul1Var) throws WriterException {
        int i2 = i * 8;
        if (ul1Var.l() > i2) {
            throw new WriterException("data bits cannot fit in the QR Code" + ul1Var.l() + " > " + i2);
        }
        for (int i3 = 0; i3 < 4 && ul1Var.l() < i2; i3++) {
            ul1Var.a(false);
        }
        int iL = ul1Var.l() & 7;
        if (iL > 0) {
            while (iL < 8) {
                ul1Var.a(false);
                iL++;
            }
        }
        int iM = i - ul1Var.m();
        for (int i4 = 0; i4 < iM; i4++) {
            ul1Var.c((i4 & 1) == 0 ? FitnessProto$FitnessCmdId.CMD_SUNLIGHT_DETAIL_VALUE : 17, 8);
        }
        if (ul1Var.l() != i2) {
            throw new WriterException("Bits size does not equal capacity");
        }
    }

    public static boolean v(int i, tbo tboVar, ErrorCorrectionLevel errorCorrectionLevel) {
        return tboVar.h() - tboVar.f(errorCorrectionLevel).d() >= (i + 7) / 8;
    }
}
