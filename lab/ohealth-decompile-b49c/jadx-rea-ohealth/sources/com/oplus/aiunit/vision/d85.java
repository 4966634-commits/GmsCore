package com.oplus.aiunit.vision;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes9.dex */
public final class d85 {
    public static final char[] a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    public static /* synthetic */ class a {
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
            try {
                a[Mode.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Mode.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[Mode.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[Mode.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[Mode.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[Mode.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ff A[LOOP:0: B:64:0x001e->B:61:0x00ff, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o85 a(byte[] bArr, tbo tboVar, ErrorCorrectionLevel errorCorrectionLevel, Map<DecodeHintType, ?> map) throws FormatException {
        Mode mode;
        int i;
        StringBuilder sb;
        int i2;
        byte[] bArr2 = bArr;
        am1 am1Var = new am1(bArr2);
        StringBuilder sb2 = new StringBuilder(50);
        int i3 = 1;
        ArrayList arrayList = new ArrayList(1);
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        int iD = -1;
        int iD2 = -1;
        CharacterSetECI characterSetECIByValue = null;
        while (true) {
            try {
                Mode modeForBits = am1Var.a() < 4 ? Mode.TERMINATOR : Mode.forBits(am1Var.d(4));
                int[] iArr = a.a;
                switch (iArr[modeForBits.ordinal()]) {
                    case 5:
                        mode = modeForBits;
                        i = 4;
                        if (mode == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z2) {
                                    sb = sb2;
                                    i2 = i;
                                } else if (z3) {
                                    i3 = 6;
                                    sb = sb2;
                                    i2 = i3;
                                } else {
                                    sb = sb2;
                                    i2 = 2;
                                }
                            } else if (z2) {
                                sb = sb2;
                                i2 = 3;
                            } else {
                                if (z3) {
                                    i3 = 5;
                                }
                                sb = sb2;
                                i2 = i3;
                            }
                            String string = sb.toString();
                            if (arrayList.isEmpty()) {
                                arrayList = null;
                            }
                            return new o85(bArr2, string, arrayList, errorCorrectionLevel == null ? null : errorCorrectionLevel.toString(), iD, iD2, i2);
                        }
                        bArr2 = bArr;
                    case 6:
                        mode = modeForBits;
                        i = 4;
                        z = true;
                        z2 = true;
                        if (mode == Mode.TERMINATOR) {
                        }
                        break;
                    case 7:
                        mode = modeForBits;
                        i = 4;
                        z = true;
                        z3 = true;
                        if (mode == Mode.TERMINATOR) {
                        }
                        break;
                    case 8:
                        mode = modeForBits;
                        i = 4;
                        if (am1Var.a() < 16) {
                            throw FormatException.getFormatInstance();
                        }
                        iD = am1Var.d(8);
                        iD2 = am1Var.d(8);
                        if (mode == Mode.TERMINATOR) {
                        }
                        break;
                    case 9:
                        mode = modeForBits;
                        i = 4;
                        characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(g(am1Var));
                        if (characterSetECIByValue == null) {
                            throw FormatException.getFormatInstance();
                        }
                        if (mode == Mode.TERMINATOR) {
                        }
                        break;
                    case 10:
                        mode = modeForBits;
                        i = 4;
                        int iD3 = am1Var.d(4);
                        int iD4 = am1Var.d(mode.getCharacterCountBits(tboVar));
                        if (iD3 == 1) {
                            d(am1Var, sb2, iD4);
                        }
                        if (mode == Mode.TERMINATOR) {
                        }
                        break;
                    default:
                        int iD5 = am1Var.d(modeForBits.getCharacterCountBits(tboVar));
                        int i4 = iArr[modeForBits.ordinal()];
                        if (i4 == 1) {
                            mode = modeForBits;
                            f(am1Var, sb2, iD5);
                        } else if (i4 == 2) {
                            mode = modeForBits;
                            b(am1Var, sb2, iD5, z);
                        } else if (i4 == 3) {
                            mode = modeForBits;
                            c(am1Var, sb2, iD5, characterSetECIByValue, arrayList, map);
                        } else {
                            if (i4 != 4) {
                                throw FormatException.getFormatInstance();
                            }
                            e(am1Var, sb2, iD5);
                            mode = modeForBits;
                        }
                        i = 4;
                        if (mode == Mode.TERMINATOR) {
                        }
                        break;
                }
            } catch (IllegalArgumentException unused) {
                throw FormatException.getFormatInstance();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(am1 am1Var, StringBuilder sb, int i, boolean z) throws FormatException {
        while (i > 1) {
            if (am1Var.a() < 11) {
                throw FormatException.getFormatInstance();
            }
            int iD = am1Var.d(11);
            sb.append(h(iD / 45));
            sb.append(h(iD % 45));
            i -= 2;
        }
        if (i == 1) {
            if (am1Var.a() < 6) {
                throw FormatException.getFormatInstance();
            }
            sb.append(h(am1Var.d(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    }
                }
            }
        }
    }

    public static void c(am1 am1Var, StringBuilder sb, int i, CharacterSetECI characterSetECI, Collection<byte[]> collection, Map<DecodeHintType, ?> map) throws FormatException {
        if (i * 8 > am1Var.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) am1Var.d(8);
        }
        sb.append(new String(bArr, characterSetECI == null ? bql.a(bArr, map) : characterSetECI.getCharset()));
        collection.add(bArr);
    }

    public static void d(am1 am1Var, StringBuilder sb, int i) throws FormatException {
        if (bql.c == null) {
            throw FormatException.getFormatInstance();
        }
        if (i * 13 > am1Var.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iD = am1Var.d(13);
            int i3 = (iD % 96) | ((iD / 96) << 8);
            int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
            bArr[i2] = (byte) ((i4 >> 8) & 255);
            bArr[i2 + 1] = (byte) (i4 & 255);
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, bql.c));
    }

    public static void e(am1 am1Var, StringBuilder sb, int i) throws FormatException {
        if (bql.b == null) {
            throw FormatException.getFormatInstance();
        }
        if (i * 13 > am1Var.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iD = am1Var.d(13);
            int i3 = (iD % 192) | ((iD / 192) << 8);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, bql.b));
    }

    public static void f(am1 am1Var, StringBuilder sb, int i) throws FormatException {
        while (i >= 3) {
            if (am1Var.a() < 10) {
                throw FormatException.getFormatInstance();
            }
            int iD = am1Var.d(10);
            if (iD >= 1000) {
                throw FormatException.getFormatInstance();
            }
            sb.append(h(iD / 100));
            sb.append(h((iD / 10) % 10));
            sb.append(h(iD % 10));
            i -= 3;
        }
        if (i == 2) {
            if (am1Var.a() < 7) {
                throw FormatException.getFormatInstance();
            }
            int iD2 = am1Var.d(7);
            if (iD2 >= 100) {
                throw FormatException.getFormatInstance();
            }
            sb.append(h(iD2 / 10));
            sb.append(h(iD2 % 10));
            return;
        }
        if (i == 1) {
            if (am1Var.a() < 4) {
                throw FormatException.getFormatInstance();
            }
            int iD3 = am1Var.d(4);
            if (iD3 >= 10) {
                throw FormatException.getFormatInstance();
            }
            sb.append(h(iD3));
        }
    }

    public static int g(am1 am1Var) throws FormatException {
        int iD = am1Var.d(8);
        if ((iD & 128) == 0) {
            return iD & 127;
        }
        if ((iD & 192) == 128) {
            return am1Var.d(8) | ((iD & 63) << 8);
        }
        if ((iD & 224) == 192) {
            return am1Var.d(16) | ((iD & 31) << 16);
        }
        throw FormatException.getFormatInstance();
    }

    public static char h(int i) throws FormatException {
        char[] cArr = a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw FormatException.getFormatInstance();
    }
}
