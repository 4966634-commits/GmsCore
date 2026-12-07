package com.google.zxing.aztec.decoder;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.hy0;
import com.oplus.aiunit.vision.o85;
import com.oplus.aiunit.vision.vqg;
import com.oplus.aiunit.vision.xc8;
import com.oplus.aiunit.vision.xl1;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class Decoder {
    public static final String[] b = {"CTRL_PS", " ", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, UserInfo.SEX_FEMALE, "G", "H", "I", "J", "K", "L", "M", "N", UserInfo.SEX_OTHER, "P", "Q", "R", "S", ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] c = {"CTRL_PS", " ", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "k", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", TtmlNode.TAG_P, "q", "r", CmcdData.STREAMING_FORMAT_SS, "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] d = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};
    public static final String[] e = {"FLG(n)", "\r", "\r\n", ". ", Consistents.SPLIT_DOS, ": ", "!", "\"", "#", "$", "%", SmartXAxisRenderer.STR, "'", "(", ")", "*", "+", Consistents.CONTACT_DOS, "-", ".", "/", ":", ";", "<", zzfjs.zzaO, ">", "?", "[", "]", "{", "}", "CTRL_UL"};
    public static final String[] f = {"CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", Consistents.CONTACT_DOS, ".", "CTRL_UL", "CTRL_US"};
    public static final Charset g = StandardCharsets.ISO_8859_1;
    public hy0 a;

    public enum Table {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Table.values().length];
            a = iArr;
            try {
                iArr[Table.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Table.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Table.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Table.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Table.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static final class b {
        public final boolean[] a;
        public final int b;
        public final int c;

        public b(boolean[] zArr, int i, int i2) {
            this.a = zArr;
            this.b = i;
            this.c = i2;
        }
    }

    public static byte[] a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = h(zArr, i * 8);
        }
        return bArr;
    }

    public static String e(Table table, int i) {
        int i2 = a.a[table.ordinal()];
        if (i2 == 1) {
            return b[i];
        }
        if (i2 == 2) {
            return c[i];
        }
        if (i2 == 3) {
            return d[i];
        }
        if (i2 == 4) {
            return e[i];
        }
        if (i2 == 5) {
            return f[i];
        }
        throw new IllegalStateException("Bad table");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b7, code lost:
    
        throw com.google.zxing.FormatException.getFormatInstance();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String f(boolean[] zArr) throws FormatException {
        int length = zArr.length;
        Table table = Table.UPPER;
        StringBuilder sb = new StringBuilder((zArr.length - 5) / 4);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Charset charset = g;
        int i = 0;
        Table tableG = table;
        loop0: while (i < length) {
            if (table != Table.BINARY) {
                int i2 = table == Table.DIGIT ? 4 : 5;
                if (length - i >= i2) {
                    int i3 = i(zArr, i, i2);
                    i += i2;
                    String strE = e(table, i3);
                    if ("FLG(n)".equals(strE)) {
                        if (length - i >= 3) {
                            int i4 = i(zArr, i, 3);
                            i += 3;
                            try {
                                sb.append(byteArrayOutputStream.toString(charset.name()));
                                byteArrayOutputStream.reset();
                                if (i4 == 0) {
                                    sb.append((char) 29);
                                } else {
                                    if (i4 == 7) {
                                        throw FormatException.getFormatInstance();
                                    }
                                    if (length - i >= i4 * 4) {
                                        int i5 = 0;
                                        while (true) {
                                            int i6 = i4 - 1;
                                            if (i4 > 0) {
                                                int i7 = i(zArr, i, 4);
                                                i += 4;
                                                if (i7 < 2 || i7 > 11) {
                                                    break loop0;
                                                }
                                                i5 = (i5 * 10) + (i7 - 2);
                                                i4 = i6;
                                            } else {
                                                CharacterSetECI characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(i5);
                                                if (characterSetECIByValue == null) {
                                                    throw FormatException.getFormatInstance();
                                                }
                                                charset = characterSetECIByValue.getCharset();
                                            }
                                        }
                                    }
                                }
                            } catch (UnsupportedEncodingException e2) {
                                throw new IllegalStateException(e2);
                            }
                        }
                    } else if (strE.startsWith("CTRL_")) {
                        tableG = g(strE.charAt(5));
                        if (strE.charAt(6) != 'L') {
                            tableG = table;
                            table = tableG;
                        }
                    } else {
                        byte[] bytes = strE.getBytes(StandardCharsets.US_ASCII);
                        byteArrayOutputStream.write(bytes, 0, bytes.length);
                    }
                    table = tableG;
                }
            } else if (length - i >= 5) {
                int i8 = i(zArr, i, 5);
                int i9 = i + 5;
                if (i8 == 0) {
                    if (length - i9 >= 11) {
                        i8 = i(zArr, i9, 11) + 31;
                        i9 = i + 16;
                    }
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= i8) {
                        i = i9;
                        break;
                    }
                    if (length - i9 < 8) {
                        i = length;
                        break;
                    }
                    byteArrayOutputStream.write((byte) i(zArr, i9, 8));
                    i9 += 8;
                    i10++;
                }
                table = tableG;
            }
        }
        try {
            sb.append(byteArrayOutputStream.toString(charset.name()));
            return sb.toString();
        } catch (UnsupportedEncodingException e3) {
            throw new IllegalStateException(e3);
        }
    }

    public static Table g(char c2) {
        return c2 != 'B' ? c2 != 'D' ? c2 != 'P' ? c2 != 'L' ? c2 != 'M' ? Table.UPPER : Table.MIXED : Table.LOWER : Table.PUNCT : Table.DIGIT : Table.BINARY;
    }

    public static byte h(boolean[] zArr, int i) {
        int length = zArr.length - i;
        return (byte) (length >= 8 ? i(zArr, i, 8) : i(zArr, i, length) << (8 - length));
    }

    public static int i(boolean[] zArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = i; i4 < i + i2; i4++) {
            i3 <<= 1;
            if (zArr[i4]) {
                i3 |= 1;
            }
        }
        return i3;
    }

    public static int j(int i, boolean z) {
        return ((z ? 88 : 112) + (i * 16)) * i;
    }

    public final b b(boolean[] zArr) throws FormatException {
        int i;
        xc8 xc8Var;
        if (this.a.e() <= 2) {
            xc8Var = xc8.j;
            i = 6;
        } else {
            i = 8;
            if (this.a.e() <= 8) {
                xc8Var = xc8.n;
            } else if (this.a.e() <= 22) {
                xc8Var = xc8.i;
                i = 10;
            } else {
                xc8Var = xc8.h;
                i = 12;
            }
        }
        int iD = this.a.d();
        int length = zArr.length / i;
        if (length < iD) {
            throw FormatException.getFormatInstance();
        }
        int length2 = zArr.length % i;
        int[] iArr = new int[length];
        int i2 = 0;
        while (i2 < length) {
            iArr[i2] = i(zArr, length2, i);
            i2++;
            length2 += i;
        }
        try {
            vqg vqgVar = new vqg(xc8Var);
            int i3 = length - iD;
            int iA = vqgVar.a(iArr, i3);
            int i4 = 1 << i;
            int i5 = i4 - 1;
            int i6 = 0;
            for (int i7 = 0; i7 < iD; i7++) {
                int i8 = iArr[i7];
                if (i8 == 0 || i8 == i5) {
                    throw FormatException.getFormatInstance();
                }
                if (i8 == 1 || i8 == i4 - 2) {
                    i6++;
                }
            }
            boolean[] zArr2 = new boolean[(iD * i) - i6];
            int i9 = 0;
            for (int i10 = 0; i10 < iD; i10++) {
                int i11 = iArr[i10];
                if (i11 == 1 || i11 == i4 - 2) {
                    Arrays.fill(zArr2, i9, (i9 + i) - 1, i11 > 1);
                    i9 += i - 1;
                } else {
                    int i12 = i - 1;
                    while (i12 >= 0) {
                        int i13 = i9 + 1;
                        zArr2[i9] = (i11 & (1 << i12)) != 0;
                        i12--;
                        i9 = i13;
                    }
                }
            }
            return new b(zArr2, iA, (i3 * 100) / length);
        } catch (ReedSolomonException e2) {
            throw FormatException.getFormatInstance(e2);
        }
    }

    public o85 c(hy0 hy0Var) throws FormatException {
        this.a = hy0Var;
        b bVarB = b(d(hy0Var.a()));
        o85 o85Var = new o85(a(bVarB.a), f(bVarB.a), null, String.format("%d%%", Integer.valueOf(bVarB.c)));
        o85Var.o(bVarB.a.length);
        o85Var.n(Integer.valueOf(bVarB.b));
        return o85Var;
    }

    public final boolean[] d(xl1 xl1Var) {
        boolean zF = this.a.f();
        int iE = this.a.e();
        int i = (zF ? 11 : 14) + (iE * 4);
        int[] iArr = new int[i];
        boolean[] zArr = new boolean[j(iE, zF)];
        int i2 = 2;
        if (zF) {
            for (int i3 = 0; i3 < i; i3++) {
                iArr[i3] = i3;
            }
        } else {
            int i4 = i / 2;
            int i5 = ((i + 1) + (((i4 - 1) / 15) * 2)) / 2;
            for (int i6 = 0; i6 < i4; i6++) {
                iArr[(i4 - i6) - 1] = (i5 - r11) - 1;
                iArr[i4 + i6] = (i6 / 15) + i6 + i5 + 1;
            }
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < iE) {
            int i9 = ((iE - i7) * 4) + (zF ? 9 : 12);
            int i10 = i7 * 2;
            int i11 = (i - 1) - i10;
            int i12 = 0;
            while (i12 < i9) {
                int i13 = i12 * 2;
                int i14 = 0;
                while (i14 < i2) {
                    int i15 = i10 + i14;
                    int i16 = i10 + i12;
                    zArr[i8 + i13 + i14] = xl1Var.e(iArr[i15], iArr[i16]);
                    int i17 = i11 - i14;
                    zArr[(i9 * 2) + i8 + i13 + i14] = xl1Var.e(iArr[i16], iArr[i17]);
                    int i18 = i11 - i12;
                    zArr[(i9 * 4) + i8 + i13 + i14] = xl1Var.e(iArr[i17], iArr[i18]);
                    zArr[(i9 * 6) + i8 + i13 + i14] = xl1Var.e(iArr[i18], iArr[i15]);
                    i14++;
                    iE = iE;
                    i2 = 2;
                }
                i12++;
                i2 = 2;
            }
            i8 += i9 * 8;
            i7++;
            i2 = 2;
        }
        return zArr;
    }
}
