package com.google.zxing.datamatrix.decoder;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.FormatException;
import com.oplus.aiunit.vision.am1;
import com.oplus.aiunit.vision.hp6;
import com.oplus.aiunit.vision.o85;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.language.Soundex;

/* loaded from: classes9.dex */
public final class DecodedBitStreamParser {
    public static final char[] a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
    public static final char[] b;
    public static final char[] c;
    public static final char[] d;
    public static final char[] e;

    public enum Mode {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE,
        ECI_ENCODE
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Mode.values().length];
            a = iArr;
            try {
                iArr[Mode.C40_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Mode.TEXT_ENCODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Mode.ANSIX12_ENCODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Mode.EDIFACT_ENCODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Mode.BASE256_ENCODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Mode.ECI_ENCODE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        char[] cArr = {'!', '\"', '#', Typography.dollar, '%', Typography.amp, '\'', '(', ')', '*', '+', AbstractJsonLexerKt.COMMA, Soundex.SILENT_MARKER, '.', '/', AbstractJsonLexerKt.COLON, ';', Typography.less, '=', Typography.greater, '?', '@', AbstractJsonLexerKt.BEGIN_LIST, AbstractJsonLexerKt.STRING_ESC, AbstractJsonLexerKt.END_LIST, '^', '_'};
        b = cArr;
        c = new char[]{'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', 'z'};
        d = cArr;
        e = new char[]{'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', AbstractJsonLexerKt.BEGIN_OBJ, '|', AbstractJsonLexerKt.END_OBJ, '~', 127};
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o85 a(byte[] bArr) throws FormatException {
        int i;
        am1 am1Var = new am1(bArr);
        hp6 hp6Var = new hp6(100);
        boolean z = false;
        StringBuilder sb = new StringBuilder(0);
        int i2 = 1;
        ArrayList arrayList = new ArrayList(1);
        Mode modeC = Mode.ASCII_ENCODE;
        HashSet hashSet = new HashSet();
        do {
            Mode mode = Mode.ASCII_ENCODE;
            if (modeC == mode) {
                modeC = c(am1Var, hp6Var, sb, hashSet);
            } else {
                switch (a.a[modeC.ordinal()]) {
                    case 1:
                        e(am1Var, hp6Var, hashSet);
                        break;
                    case 2:
                        h(am1Var, hp6Var, hashSet);
                        break;
                    case 3:
                        b(am1Var, hp6Var);
                        break;
                    case 4:
                        g(am1Var, hp6Var);
                        break;
                    case 5:
                        d(am1Var, hp6Var, arrayList);
                        break;
                    case 6:
                        f(am1Var, hp6Var);
                        z = true;
                        break;
                    default:
                        throw FormatException.getFormatInstance();
                }
                modeC = mode;
            }
            if (modeC != Mode.PAD_ENCODE) {
            }
            if (sb.length() > 0) {
                hp6Var.e(sb);
            }
            if (!z) {
                if (hashSet.contains(0) || hashSet.contains(4)) {
                    i = 5;
                } else if (hashSet.contains(1) || hashSet.contains(5)) {
                    i2 = 6;
                } else {
                    i = 4;
                }
                String string = hp6Var.toString();
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return new o85(bArr, string, arrayList, null, i);
            }
            if (hashSet.contains(0) || hashSet.contains(4)) {
                i2 = 2;
            } else if (hashSet.contains(1) || hashSet.contains(5)) {
                i2 = 3;
            }
            i = i2;
            String string2 = hp6Var.toString();
            if (arrayList.isEmpty()) {
            }
            return new o85(bArr, string2, arrayList, null, i);
        } while (am1Var.a() > 0);
        if (sb.length() > 0) {
        }
        if (!z) {
        }
        i = i2;
        String string22 = hp6Var.toString();
        if (arrayList.isEmpty()) {
        }
        return new o85(bArr, string22, arrayList, null, i);
    }

    public static void b(am1 am1Var, hp6 hp6Var) throws FormatException {
        int iD;
        int[] iArr = new int[3];
        while (am1Var.a() != 8 && (iD = am1Var.d(8)) != 254) {
            i(iD, am1Var.d(8), iArr);
            for (int i = 0; i < 3; i++) {
                int i2 = iArr[i];
                if (i2 == 0) {
                    hp6Var.b('\r');
                } else if (i2 == 1) {
                    hp6Var.b('*');
                } else if (i2 == 2) {
                    hp6Var.b(Typography.greater);
                } else if (i2 == 3) {
                    hp6Var.b(' ');
                } else if (i2 < 14) {
                    hp6Var.b((char) (i2 + 44));
                } else {
                    if (i2 >= 40) {
                        throw FormatException.getFormatInstance();
                    }
                    hp6Var.b((char) (i2 + 51));
                }
            }
            if (am1Var.a() <= 0) {
                return;
            }
        }
    }

    public static Mode c(am1 am1Var, hp6 hp6Var, StringBuilder sb, Set<Integer> set) throws FormatException {
        boolean z = false;
        do {
            int iD = am1Var.d(8);
            if (iD == 0) {
                throw FormatException.getFormatInstance();
            }
            if (iD > 128) {
                if (iD != 129) {
                    if (iD > 229) {
                        switch (iD) {
                            case 230:
                                return Mode.C40_ENCODE;
                            case STRENGTH_TRAINING_PRO_VALUE:
                                return Mode.BASE256_ENCODE;
                            case STAIR_CLIMBER_VALUE:
                                set.add(Integer.valueOf(hp6Var.i()));
                                hp6Var.b((char) 29);
                                break;
                            case CMD_MENSTRUAL_PERIOD_DATA_VALUE:
                            case TREADMILL_CLIMB_VALUE:
                                break;
                            case HRV_SKIP_TODAY_VALUE:
                                z = true;
                                break;
                            case CMD_SUNLIGHT_DETAIL_VALUE:
                                hp6Var.d("[)>\u001e05\u001d");
                                sb.insert(0, "\u001e\u0004");
                                break;
                            case CMD_SUNLIGHT_STAT_VALUE:
                                hp6Var.d("[)>\u001e06\u001d");
                                sb.insert(0, "\u001e\u0004");
                                break;
                            case CMD_MCU_SETTINGS_COMMON_DATA_VALUE:
                                return Mode.ANSIX12_ENCODE;
                            case CMD_MCU_SETTINGS_COMMON_DATA2_VALUE:
                                return Mode.TEXT_ENCODE;
                            case 240:
                                return Mode.EDIFACT_ENCODE;
                            case 241:
                                return Mode.ECI_ENCODE;
                            default:
                                if (iD != 254 || am1Var.a() != 0) {
                                    throw FormatException.getFormatInstance();
                                }
                                break;
                        }
                    } else {
                        int i = iD - 130;
                        if (i < 10) {
                            hp6Var.b('0');
                        }
                        hp6Var.c(i);
                    }
                } else {
                    return Mode.PAD_ENCODE;
                }
            } else {
                if (z) {
                    iD += 128;
                }
                hp6Var.b((char) (iD - 1));
                return Mode.ASCII_ENCODE;
            }
        } while (am1Var.a() > 0);
        return Mode.ASCII_ENCODE;
    }

    public static void d(am1 am1Var, hp6 hp6Var, Collection<byte[]> collection) throws FormatException {
        int iC = am1Var.c();
        int i = iC + 2;
        int iJ = j(am1Var.d(8), iC + 1);
        if (iJ == 0) {
            iJ = am1Var.a() / 8;
        } else if (iJ >= 250) {
            iJ = ((iJ - 249) * 250) + j(am1Var.d(8), i);
            i = iC + 3;
        }
        if (iJ < 0) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[iJ];
        int i2 = 0;
        while (i2 < iJ) {
            if (am1Var.a() < 8) {
                throw FormatException.getFormatInstance();
            }
            bArr[i2] = (byte) j(am1Var.d(8), i);
            i2++;
            i++;
        }
        collection.add(bArr);
        hp6Var.d(new String(bArr, StandardCharsets.ISO_8859_1));
    }

    public static void e(am1 am1Var, hp6 hp6Var, Set<Integer> set) throws FormatException {
        int iD;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (am1Var.a() != 8 && (iD = am1Var.d(8)) != 254) {
            i(iD, am1Var.d(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = b;
                            if (i3 < cArr.length) {
                                char c2 = cArr[i3];
                                if (z) {
                                    hp6Var.b((char) (c2 + 128));
                                    z = false;
                                } else {
                                    hp6Var.b(c2);
                                }
                            } else if (i3 == 27) {
                                set.add(Integer.valueOf(hp6Var.i()));
                                hp6Var.b((char) 29);
                            } else {
                                if (i3 != 30) {
                                    throw FormatException.getFormatInstance();
                                }
                                z = true;
                            }
                            i = 0;
                        } else {
                            if (i != 3) {
                                throw FormatException.getFormatInstance();
                            }
                            if (z) {
                                hp6Var.b((char) (i3 + 224));
                                z = false;
                                i = 0;
                            } else {
                                hp6Var.b((char) (i3 + 96));
                                i = 0;
                            }
                        }
                    } else if (z) {
                        hp6Var.b((char) (i3 + 128));
                        z = false;
                        i = 0;
                    } else {
                        hp6Var.b((char) i3);
                        i = 0;
                    }
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr2 = a;
                    if (i3 >= cArr2.length) {
                        throw FormatException.getFormatInstance();
                    }
                    char c3 = cArr2[i3];
                    if (z) {
                        hp6Var.b((char) (c3 + 128));
                        z = false;
                    } else {
                        hp6Var.b(c3);
                    }
                }
            }
            if (am1Var.a() <= 0) {
                return;
            }
        }
    }

    public static void f(am1 am1Var, hp6 hp6Var) throws FormatException {
        if (am1Var.a() < 8) {
            throw FormatException.getFormatInstance();
        }
        int iD = am1Var.d(8);
        if (iD <= 127) {
            hp6Var.f(iD - 1);
        }
    }

    public static void g(am1 am1Var, hp6 hp6Var) {
        while (am1Var.a() > 16) {
            for (int i = 0; i < 4; i++) {
                int iD = am1Var.d(6);
                if (iD == 31) {
                    int iB = 8 - am1Var.b();
                    if (iB != 8) {
                        am1Var.d(iB);
                        return;
                    }
                    return;
                }
                if ((iD & 32) == 0) {
                    iD |= 64;
                }
                hp6Var.b((char) iD);
            }
            if (am1Var.a() <= 0) {
                return;
            }
        }
    }

    public static void h(am1 am1Var, hp6 hp6Var, Set<Integer> set) throws FormatException {
        int iD;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (am1Var.a() != 8 && (iD = am1Var.d(8)) != 254) {
            i(iD, am1Var.d(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = d;
                            if (i3 < cArr.length) {
                                char c2 = cArr[i3];
                                if (z) {
                                    hp6Var.b((char) (c2 + 128));
                                    z = false;
                                } else {
                                    hp6Var.b(c2);
                                }
                            } else if (i3 == 27) {
                                set.add(Integer.valueOf(hp6Var.i()));
                                hp6Var.b((char) 29);
                            } else {
                                if (i3 != 30) {
                                    throw FormatException.getFormatInstance();
                                }
                                z = true;
                            }
                            i = 0;
                        } else {
                            if (i != 3) {
                                throw FormatException.getFormatInstance();
                            }
                            char[] cArr2 = e;
                            if (i3 >= cArr2.length) {
                                throw FormatException.getFormatInstance();
                            }
                            char c3 = cArr2[i3];
                            if (z) {
                                hp6Var.b((char) (c3 + 128));
                                z = false;
                                i = 0;
                            } else {
                                hp6Var.b(c3);
                                i = 0;
                            }
                        }
                    } else if (z) {
                        hp6Var.b((char) (i3 + 128));
                        z = false;
                        i = 0;
                    } else {
                        hp6Var.b((char) i3);
                        i = 0;
                    }
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr3 = c;
                    if (i3 >= cArr3.length) {
                        throw FormatException.getFormatInstance();
                    }
                    char c4 = cArr3[i3];
                    if (z) {
                        hp6Var.b((char) (c4 + 128));
                        z = false;
                    } else {
                        hp6Var.b(c4);
                    }
                }
            }
            if (am1Var.a() <= 0) {
                return;
            }
        }
    }

    public static void i(int i, int i2, int[] iArr) {
        int i3 = ((i << 8) + i2) - 1;
        int i4 = i3 / 1600;
        iArr[0] = i4;
        int i5 = i3 - (i4 * 1600);
        int i6 = i5 / 40;
        iArr[1] = i6;
        iArr[2] = i5 - (i6 * 40);
    }

    public static int j(int i, int i2) {
        int i3 = i - (((i2 * Opcodes.FCMPL) % 255) + 1);
        return i3 >= 0 ? i3 : i3 + 256;
    }
}
