package com.google.android.gms.internal.wear_companion;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzjgw implements Closeable, AutoCloseable {
    private final Reader zzb;
    private long zzi;
    private int zzj;
    private String zzk;
    private int[] zzl;
    private String[] zzn;
    private int[] zzo;
    private zzjbi zzc = zzjbi.LEGACY_STRICT;
    private final char[] zzd = new char[1024];
    private int zze = 0;
    private int zzf = 0;
    private int zzg = 0;
    private int zzh = 0;
    int zza = 0;
    private int zzm = 1;

    static {
        zzjcs.zza = new zzjgv();
    }

    public zzjgw(Reader reader) {
        int[] iArr = new int[32];
        this.zzl = iArr;
        iArr[0] = 6;
        this.zzn = new String[32];
        this.zzo = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.zzb = reader;
    }

    private final void zzA(int i) throws zzjgz {
        int i2 = this.zzm;
        if (i2 - 1 >= 1280) {
            String strZzq = zzq();
            StringBuilder sb = new StringBuilder(strZzq.length() + 26);
            sb.append("Nesting limit 1280 reached");
            sb.append(strZzq);
            throw new zzjgz(sb.toString());
        }
        int[] iArr = this.zzl;
        if (i2 == iArr.length) {
            int i3 = i2 + i2;
            this.zzl = Arrays.copyOf(iArr, i3);
            this.zzo = Arrays.copyOf(this.zzo, i3);
            this.zzn = (String[]) Arrays.copyOf(this.zzn, i3);
        }
        int[] iArr2 = this.zzl;
        int i4 = this.zzm;
        this.zzm = i4 + 1;
        iArr2[i4] = i;
    }

    private final boolean zzB(int i) throws IOException {
        int i2;
        int i3 = this.zzh;
        int i4 = this.zze;
        this.zzh = i3 - i4;
        char[] cArr = this.zzd;
        int i5 = this.zzf;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.zzf = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.zzf = 0;
        }
        this.zze = 0;
        do {
            Reader reader = this.zzb;
            int i7 = this.zzf;
            int i8 = reader.read(cArr, i7, 1024 - i7);
            if (i8 == -1) {
                return false;
            }
            i2 = this.zzf + i8;
            this.zzf = i2;
            if (this.zzg == 0 && this.zzh == 0 && i2 > 0 && cArr[0] == 65279) {
                this.zze++;
                this.zzh = 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    private final int zzC(boolean z) throws IOException {
        int i;
        int i2 = this.zze;
        int i3 = this.zzf;
        while (true) {
            if (i2 == i3) {
                this.zze = i2;
                if (!zzB(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(zzq()));
                    }
                    return -1;
                }
                i2 = this.zze;
                i3 = this.zzf;
            }
            char[] cArr = this.zzd;
            int i4 = i2 + 1;
            char c = cArr[i2];
            if (c == '\n') {
                this.zzg++;
                this.zzh = i4;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.zze = i4;
                    if (i4 == i3) {
                        this.zze = i2;
                        boolean zZzB = zzB(2);
                        this.zze++;
                        if (!zZzB) {
                            return 47;
                        }
                    }
                    zzD();
                    int i5 = this.zze;
                    char c2 = cArr[i5];
                    if (c2 == '*') {
                        this.zze = i5 + 1;
                        while (true) {
                            if (this.zze + 2 > this.zzf && !zzB(2)) {
                                throw zzH("Unterminated comment");
                            }
                            int i6 = this.zze;
                            if (cArr[i6] != '\n') {
                                while (i < 2) {
                                    i = cArr[this.zze + i] == "*/".charAt(i) ? i + 1 : 0;
                                }
                                i2 = this.zze + 2;
                                i3 = this.zzf;
                                break;
                            }
                            this.zzg++;
                            this.zzh = i6 + 1;
                            this.zze++;
                        }
                    } else {
                        if (c2 != '/') {
                            return 47;
                        }
                        this.zze = i5 + 1;
                        zzE();
                        i2 = this.zze;
                        i3 = this.zzf;
                    }
                } else {
                    if (c != '#') {
                        this.zze = i4;
                        return c;
                    }
                    this.zze = i4;
                    zzD();
                    zzE();
                    i2 = this.zze;
                    i3 = this.zzf;
                }
            }
            i2 = i4;
        }
    }

    private final void zzD() throws zzjgz {
        if (this.zzc != zzjbi.LENIENT) {
            throw zzH("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    private final void zzE() throws IOException {
        char c;
        do {
            if (this.zze >= this.zzf && !zzB(1)) {
                return;
            }
            char[] cArr = this.zzd;
            int i = this.zze;
            int i2 = i + 1;
            this.zze = i2;
            c = cArr[i];
            if (c == '\n') {
                this.zzg++;
                this.zzh = i2;
                return;
            }
        } while (c != '\r');
    }

    private final String zzF(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.dollar);
        int i = 0;
        while (true) {
            int i2 = this.zzm;
            if (i >= i2) {
                return sb.toString();
            }
            int i3 = this.zzl[i];
            switch (i3) {
                case 1:
                case 2:
                    int i4 = this.zzo[i];
                    if (z && i4 > 0 && i == i2 - 1) {
                        i4--;
                    }
                    sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                    sb.append(i4);
                    sb.append(AbstractJsonLexerKt.END_LIST);
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.zzn[i];
                    if (str == null) {
                        break;
                    } else {
                        sb.append(str);
                        break;
                    }
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + 21);
                    sb2.append("Unknown scope value: ");
                    sb2.append(i3);
                    throw new AssertionError(sb2.toString());
            }
            i++;
        }
    }

    private final char zzG() throws IOException {
        int i;
        if (this.zze == this.zzf && !zzB(1)) {
            throw zzH("Unterminated escape sequence");
        }
        char[] cArr = this.zzd;
        int i2 = this.zze;
        int i3 = i2 + 1;
        this.zze = i3;
        char c = cArr[i2];
        if (c != '\n') {
            if (c != '\"') {
                if (c != '\'') {
                    if (c != '/' && c != '\\') {
                        if (c == 'b') {
                            return '\b';
                        }
                        if (c == 'f') {
                            return '\f';
                        }
                        if (c == 'n') {
                            return '\n';
                        }
                        if (c == 'r') {
                            return '\r';
                        }
                        if (c == 't') {
                            return '\t';
                        }
                        if (c != 'u') {
                            throw zzH("Invalid escape sequence");
                        }
                        if (i2 + 5 > this.zzf && !zzB(4)) {
                            throw zzH("Unterminated escape sequence");
                        }
                        int i4 = this.zze;
                        int i5 = i4 + 4;
                        int i6 = 0;
                        while (i4 < i5) {
                            int i7 = i6 << 4;
                            char c2 = cArr[i4];
                            if (c2 >= '0' && c2 <= '9') {
                                i = c2 - '0';
                            } else if (c2 >= 'a' && c2 <= 'f') {
                                i = c2 - 'W';
                            } else {
                                if (c2 < 'A' || c2 > 'F') {
                                    throw zzH("Malformed Unicode escape \\u".concat(new String(cArr, this.zze, 4)));
                                }
                                i = c2 - '7';
                            }
                            i6 = i7 + i;
                            i4++;
                        }
                        this.zze += 4;
                        return (char) i6;
                    }
                }
            }
            return c;
        }
        if (this.zzc == zzjbi.STRICT) {
            throw zzH("Cannot escape a newline character in strict mode");
        }
        this.zzg++;
        this.zzh = i3;
        if (this.zzc == zzjbi.STRICT) {
            throw zzH("Invalid escaped character \"'\" in strict mode");
        }
        return c;
    }

    private final zzjgz zzH(String str) throws zzjgz {
        String strZzq = zzq();
        StringBuilder sb = new StringBuilder(str.length() + strZzq.length() + 79);
        sb.append(str);
        sb.append(strZzq);
        sb.append("\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json");
        throw new zzjgz(sb.toString());
    }

    private final IllegalStateException zzI(String str) throws IOException {
        int iZzu = zzu();
        int i = zzjgx.zzi;
        String strZza = zzjgx.zza(zzu());
        String strZzq = zzq();
        int length = str.length() + 18 + String.valueOf(strZza).length() + strZzq.length();
        String strConcat = "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(iZzu == i ? "adapter-not-null-safe" : "unexpected-json-structure");
        StringBuilder sb = new StringBuilder(length + 5 + strConcat.length());
        sb.append("Expected ");
        sb.append(str);
        sb.append(" but was ");
        sb.append(strZza);
        sb.append(strZzq);
        sb.append("\nSee ");
        sb.append(strConcat);
        return new IllegalStateException(sb.toString());
    }

    private final boolean zzv(char c) throws IOException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        zzD();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        r3 = r1 - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        if (r0 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0073, code lost:
    
        r0 = new java.lang.StringBuilder(java.lang.Math.max(r3 + r3, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
    
        r0.append(r4, r2, r3);
        r10.zze = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String zzw(char c) throws IOException {
        StringBuilder sb = null;
        do {
            int i = this.zze;
            int i2 = this.zzf;
            int i3 = i;
            while (true) {
                char[] cArr = this.zzd;
                if (i >= i2) {
                    break;
                }
                int i4 = i + 1;
                char c2 = cArr[i];
                if (this.zzc == zzjbi.STRICT && c2 < ' ') {
                    throw zzH("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                }
                if (c2 == c) {
                    int i5 = (i4 - i3) - 1;
                    this.zze = i4;
                    if (sb == null) {
                        return new String(cArr, i3, i5);
                    }
                    sb.append(cArr, i3, i5);
                    return sb.toString();
                }
                if (c2 == '\\') {
                    int i6 = i4 - i3;
                    int i7 = i6 - 1;
                    this.zze = i4;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i6 + i6, 16));
                    }
                    sb.append(cArr, i3, i7);
                    sb.append(zzG());
                    i3 = this.zze;
                    i2 = this.zzf;
                    i = i3;
                } else {
                    if (c2 == '\n') {
                        this.zzg++;
                        this.zzh = i4;
                    }
                    i = i4;
                }
            }
        } while (zzB(1));
        throw zzH("Unterminated string");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0048, code lost:
    
        zzD();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String zzx() throws IOException {
        String string;
        int i = 0;
        StringBuilder sb = null;
        do {
            int i2 = 0;
            while (true) {
                int i3 = this.zze + i2;
                if (i3 < this.zzf) {
                    char c = this.zzd[i3];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i2 >= 1024) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(this.zzd, this.zze, i2);
                    this.zze += i2;
                } else if (zzB(i2 + 1)) {
                }
            }
            i = i2;
            if (sb != null) {
                string = new String(this.zzd, this.zze, i);
            } else {
                sb.append(this.zzd, this.zze, i);
                string = sb.toString();
            }
            this.zze += i;
            return string;
        } while (zzB(1));
        if (sb != null) {
        }
        this.zze += i;
        return string;
    }

    private final void zzy(char c) throws IOException {
        do {
            int i = this.zze;
            int i2 = this.zzf;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = this.zzd[i];
                if (c2 == c) {
                    this.zze = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.zze = i3;
                    zzG();
                    i = this.zze;
                    i2 = this.zzf;
                } else {
                    if (c2 == '\n') {
                        this.zzg++;
                        this.zzh = i3;
                    }
                    i = i3;
                }
            }
            this.zze = i;
        } while (zzB(1));
        throw zzH("Unterminated string");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0047, code lost:
    
        zzD();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzz() throws IOException {
        do {
            int i = 0;
            while (true) {
                int i2 = this.zze + i;
                if (i2 < this.zzf) {
                    char c = this.zzd[i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i++;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    this.zze = i2;
                }
            }
            this.zze += i;
            return;
        } while (zzB(1));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza = 0;
        this.zzl[0] = 8;
        this.zzm = 1;
        this.zzb.close();
    }

    public final String toString() {
        return zzjgw.class.getSimpleName().concat(zzq());
    }

    public final void zza(zzjbi zzjbiVar) {
        Objects.requireNonNull(zzjbiVar);
        this.zzc = zzjbiVar;
    }

    public final zzjbi zzb() {
        return this.zzc;
    }

    public final void zzc() throws IOException {
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        if (iZzh != 3) {
            throw zzI("BEGIN_ARRAY");
        }
        zzA(1);
        this.zzo[this.zzm - 1] = 0;
        this.zza = 0;
    }

    public final void zzd() throws IOException {
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        if (iZzh != 4) {
            throw zzI("END_ARRAY");
        }
        int i = this.zzm;
        this.zzm = i - 1;
        int[] iArr = this.zzo;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.zza = 0;
    }

    public final void zze() throws IOException {
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        if (iZzh != 1) {
            throw zzI("BEGIN_OBJECT");
        }
        zzA(3);
        this.zza = 0;
    }

    public final void zzf() throws IOException {
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        if (iZzh != 2) {
            throw zzI("END_OBJECT");
        }
        int i = this.zzm;
        int i2 = i - 1;
        this.zzm = i2;
        this.zzn[i2] = null;
        int[] iArr = this.zzo;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.zza = 0;
    }

    public final boolean zzg() throws IOException {
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        return (iZzh == 2 || iZzh == 4 || iZzh == 17) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01a2, code lost:
    
        r23 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01de, code lost:
    
        r23 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x022c, code lost:
    
        if (zzv(r1) == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0247, code lost:
    
        if (r3 == 0) goto L179;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0296 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzh() throws IOException {
        int i;
        int i2;
        int iZzC;
        int iZzC2;
        int i3;
        int iZzC3;
        int i4;
        String str;
        String str2;
        int i5;
        char c;
        char c2;
        long j;
        char[] cArr;
        int i6;
        int i7;
        int i8;
        int[] iArr = this.zzl;
        int i9 = this.zzm - 1;
        int i10 = iArr[i9];
        int i11 = 3;
        int i12 = 1;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    i = 2;
                    i2 = 4;
                } else if (i10 == 5) {
                    i2 = 4;
                    i = 2;
                } else if (i10 == 4) {
                    iArr[i9] = 5;
                    int iZzC4 = zzC(true);
                    if (iZzC4 != 58) {
                        if (iZzC4 != 61) {
                            throw zzH("Expected ':'");
                        }
                        zzD();
                        if (this.zze < this.zzf || zzB(1)) {
                            char[] cArr2 = this.zzd;
                            int i13 = this.zze;
                            if (cArr2[i13] == '>') {
                                this.zze = i13 + 1;
                            }
                        }
                    }
                } else if (i10 == 6) {
                    if (this.zzc == zzjbi.LENIENT) {
                        zzC(true);
                        int i14 = this.zze;
                        this.zze = i14 - 1;
                        if (i14 + 4 <= this.zzf || zzB(5)) {
                            int i15 = this.zze;
                            char[] cArr3 = this.zzd;
                            if (cArr3[i15] == ')' && cArr3[i15 + 1] == ']' && cArr3[i15 + 2] == '}' && cArr3[i15 + 3] == '\'' && cArr3[i15 + 4] == '\n') {
                                this.zze = i15 + 5;
                            }
                        }
                    }
                    this.zzl[this.zzm - 1] = 7;
                } else if (i10 == 7) {
                    i3 = 0;
                    if (zzC(false) == -1) {
                        i11 = 17;
                        this.zza = i11;
                        return i11;
                    }
                    zzD();
                    this.zze--;
                } else {
                    i3 = 0;
                    if (i10 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                iArr[i9] = i2;
                if (i10 != 5 || (iZzC2 = zzC(true)) == 44) {
                    iZzC = zzC(true);
                    if (iZzC != 34) {
                        i11 = 13;
                    } else {
                        if (iZzC == 39) {
                            zzD();
                            this.zza = 12;
                            return 12;
                        }
                        if (iZzC != 125) {
                            zzD();
                            this.zze--;
                            if (!zzv((char) iZzC)) {
                                throw zzH("Expected name");
                            }
                            i11 = 14;
                        } else {
                            if (i10 == 5) {
                                throw zzH("Expected name");
                            }
                            i11 = i;
                        }
                    }
                } else if (iZzC2 != 59) {
                    if (iZzC2 != 125) {
                        throw zzH("Unterminated object");
                    }
                    i11 = i;
                } else {
                    zzD();
                    iZzC = zzC(true);
                    if (iZzC != 34) {
                    }
                }
                this.zza = i11;
                return i11;
            }
            int iZzC5 = zzC(true);
            if (iZzC5 != 44) {
                if (iZzC5 != 59) {
                    if (iZzC5 != 93) {
                        throw zzH("Unterminated array");
                    }
                    i11 = 4;
                    this.zza = i11;
                    return i11;
                }
                zzD();
            }
            iZzC3 = zzC(true);
            if (iZzC3 == 34) {
                if (iZzC3 == 39) {
                    zzD();
                    this.zza = 8;
                    return 8;
                }
                if (iZzC3 == 44 || iZzC3 == 59) {
                    i4 = 1;
                } else if (iZzC3 != 91) {
                    if (iZzC3 == 93) {
                        i4 = 1;
                        if (i10 == 1) {
                            i11 = 4;
                        }
                    } else if (iZzC3 != 123) {
                        int i16 = this.zze - 1;
                        this.zze = i16;
                        char[] cArr4 = this.zzd;
                        char c3 = cArr4[i16];
                        if (c3 == 't' || c3 == 'T') {
                            str = "TRUE";
                            str2 = "true";
                            i5 = 5;
                        } else if (c3 == 'f' || c3 == 'F') {
                            str = "FALSE";
                            str2 = "false";
                            i5 = 6;
                        } else {
                            if (c3 == 'n' || c3 == 'N') {
                                str = "NULL";
                                str2 = AbstractJsonLexerKt.NULL;
                                i5 = 7;
                            }
                            i5 = i3;
                            if (i5 == 0) {
                                return i5;
                            }
                            int i17 = this.zze;
                            int i18 = this.zzf;
                            int i19 = i3;
                            int i20 = i19;
                            int i21 = i20;
                            boolean z = true;
                            long j2 = 0;
                            while (true) {
                                if (i17 + i19 == i18) {
                                    if (i19 == 1024) {
                                        break;
                                    }
                                    if (!zzB(i19 + 1)) {
                                        cArr = cArr4;
                                        j = 0;
                                        break;
                                    }
                                    int i22 = this.zze;
                                    i18 = this.zzf;
                                    i17 = i22;
                                    c2 = cArr4[i17 + i19];
                                    j = 0;
                                    if (c2 != '+') {
                                    }
                                } else {
                                    c2 = cArr4[i17 + i19];
                                    j = 0;
                                    if (c2 != '+') {
                                        cArr = cArr4;
                                        i6 = 6;
                                        if (i20 != 5) {
                                            break;
                                        }
                                        i20 = i6;
                                        i19++;
                                        cArr4 = cArr;
                                        i12 = 1;
                                    } else if (c2 == 'E' || c2 == 'e') {
                                        cArr = cArr4;
                                        if (i20 != 2 && i20 != 4) {
                                            break;
                                        }
                                        i20 = 5;
                                        i19++;
                                        cArr4 = cArr;
                                        i12 = 1;
                                    } else if (c2 == '-') {
                                        cArr = cArr4;
                                        i6 = 6;
                                        if (i20 == 0) {
                                            i20 = 1;
                                            i21 = 1;
                                            i19++;
                                            cArr4 = cArr;
                                            i12 = 1;
                                        } else {
                                            if (i20 != 5) {
                                                break;
                                            }
                                            i20 = i6;
                                            i19++;
                                            cArr4 = cArr;
                                            i12 = 1;
                                        }
                                    } else if (c2 == '.') {
                                        cArr = cArr4;
                                        if (i20 != 2) {
                                            break;
                                        }
                                        i20 = 3;
                                        i19++;
                                        cArr4 = cArr;
                                        i12 = 1;
                                    } else {
                                        if (c2 < '0' || c2 > '9') {
                                            break;
                                        }
                                        if (i20 == i12 || i20 == 0) {
                                            cArr = cArr4;
                                            j2 = -(c2 - '0');
                                            i20 = 2;
                                        } else if (i20 != 2) {
                                            cArr = cArr4;
                                            if (i20 == 3) {
                                                i20 = 4;
                                            } else if (i20 == 5 || i20 == 6) {
                                                i20 = 7;
                                            }
                                        } else {
                                            if (j2 == 0) {
                                                break;
                                            }
                                            cArr = cArr4;
                                            long j3 = (10 * j2) - (c2 - '0');
                                            z &= j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2);
                                            j2 = j3;
                                        }
                                        i19++;
                                        cArr4 = cArr;
                                        i12 = 1;
                                    }
                                }
                                if (i7 == 0) {
                                    return i7;
                                }
                                if (!zzv(cArr[this.zze])) {
                                    throw zzH("Expected value");
                                }
                                zzD();
                                this.zza = 10;
                                return 10;
                            }
                            int i23 = 2;
                            if (i20 != 2) {
                                if (i20 != i23 || i20 == 4 || i20 == 7) {
                                    this.zzj = i19;
                                    i7 = 16;
                                    this.zza = i7;
                                }
                                i7 = 0;
                            } else {
                                if (z) {
                                    if (j2 != Long.MIN_VALUE) {
                                        i8 = i21;
                                    } else if (i21 != 0) {
                                        i8 = 1;
                                    }
                                    if (j2 != j) {
                                        if (i8 == 0) {
                                        }
                                        this.zzi = j2;
                                        this.zze += i19;
                                        i7 = 15;
                                        this.zza = i7;
                                    }
                                    j2 = -j2;
                                    this.zzi = j2;
                                    this.zze += i19;
                                    i7 = 15;
                                    this.zza = i7;
                                }
                                i23 = 2;
                                i20 = 2;
                                if (i20 != i23) {
                                }
                                this.zzj = i19;
                                i7 = 16;
                                this.zza = i7;
                            }
                            if (i7 == 0) {
                            }
                        }
                        zzjbi zzjbiVar = this.zzc;
                        zzjbi zzjbiVar2 = zzjbi.STRICT;
                        int i24 = i3;
                        while (true) {
                            int length = str2.length();
                            if (i24 < length) {
                                if ((this.zze + i24 >= this.zzf && !zzB(i24 + 1)) || ((c = cArr4[this.zze + i24]) != str2.charAt(i24) && (zzjbiVar == zzjbiVar2 || c != str.charAt(i24)))) {
                                    break;
                                }
                                i24++;
                            } else {
                                if ((this.zze + length < this.zzf || zzB(length + 1)) && zzv(cArr4[this.zze + length])) {
                                    break;
                                }
                                this.zze += length;
                                this.zza = i5;
                            }
                        }
                        i5 = i3;
                        if (i5 == 0) {
                        }
                    } else {
                        i11 = 1;
                    }
                }
                if (i10 != i4 && i10 != 2) {
                    throw zzH("Unexpected value");
                }
                zzD();
                this.zze--;
                this.zza = 7;
                return 7;
            }
            i11 = 9;
            this.zza = i11;
            return i11;
        }
        iArr[i9] = 2;
        i3 = 0;
        iZzC3 = zzC(true);
        if (iZzC3 == 34) {
        }
        this.zza = i11;
        return i11;
    }

    public final String zzi() throws IOException {
        String strZzw;
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        if (iZzh == 14) {
            strZzw = zzx();
        } else if (iZzh == 12) {
            strZzw = zzw('\'');
        } else {
            if (iZzh != 13) {
                throw zzI("a name");
            }
            strZzw = zzw('\"');
        }
        this.zza = 0;
        this.zzn[this.zzm - 1] = strZzw;
        return strZzw;
    }

    public final String zzj() throws IOException {
        String string;
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        if (iZzh == 10) {
            string = zzx();
        } else if (iZzh == 8) {
            string = zzw('\'');
        } else if (iZzh == 9) {
            string = zzw('\"');
        } else if (iZzh == 11) {
            string = this.zzk;
            this.zzk = null;
        } else if (iZzh == 15) {
            string = Long.toString(this.zzi);
        } else {
            if (iZzh != 16) {
                throw zzI("a string");
            }
            String str = new String(this.zzd, this.zze, this.zzj);
            this.zze += this.zzj;
            string = str;
        }
        this.zza = 0;
        int[] iArr = this.zzo;
        int i = this.zzm - 1;
        iArr[i] = iArr[i] + 1;
        return string;
    }

    public final boolean zzk() throws IOException {
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        if (iZzh == 5) {
            this.zza = 0;
            int[] iArr = this.zzo;
            int i = this.zzm - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iZzh != 6) {
            throw zzI("a boolean");
        }
        this.zza = 0;
        int[] iArr2 = this.zzo;
        int i2 = this.zzm - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    public final void zzl() throws IOException {
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        if (iZzh != 7) {
            throw zzI(AbstractJsonLexerKt.NULL);
        }
        this.zza = 0;
        int[] iArr = this.zzo;
        int i = this.zzm - 1;
        iArr[i] = iArr[i] + 1;
    }

    public final double zzm() throws IOException, NumberFormatException {
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        if (iZzh == 15) {
            this.zza = 0;
            int[] iArr = this.zzo;
            int i = this.zzm - 1;
            iArr[i] = iArr[i] + 1;
            return this.zzi;
        }
        if (iZzh == 16) {
            char[] cArr = this.zzd;
            int i2 = this.zze;
            int i3 = this.zzj;
            this.zzk = new String(cArr, i2, i3);
            this.zze = i2 + i3;
        } else if (iZzh == 8 || iZzh == 9) {
            this.zzk = zzw(iZzh == 8 ? '\'' : '\"');
        } else if (iZzh == 10) {
            this.zzk = zzx();
        } else if (iZzh != 11) {
            throw zzI("a double");
        }
        this.zza = 11;
        double d = Double.parseDouble(this.zzk);
        if (this.zzc != zzjbi.LENIENT && (Double.isNaN(d) || Double.isInfinite(d))) {
            StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 33);
            sb.append("JSON forbids NaN and infinities: ");
            sb.append(d);
            throw zzH(sb.toString());
        }
        this.zzk = null;
        this.zza = 0;
        int[] iArr2 = this.zzo;
        int i4 = this.zzm - 1;
        iArr2[i4] = iArr2[i4] + 1;
        return d;
    }

    public final long zzn() throws IOException, NumberFormatException {
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        if (iZzh == 15) {
            this.zza = 0;
            int[] iArr = this.zzo;
            int i = this.zzm - 1;
            iArr[i] = iArr[i] + 1;
            return this.zzi;
        }
        if (iZzh == 16) {
            char[] cArr = this.zzd;
            int i2 = this.zze;
            int i3 = this.zzj;
            this.zzk = new String(cArr, i2, i3);
            this.zze = i2 + i3;
        } else {
            if (iZzh != 8 && iZzh != 9 && iZzh != 10) {
                throw zzI("a long");
            }
            if (iZzh == 10) {
                this.zzk = zzx();
            } else {
                this.zzk = zzw(iZzh == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.zzk);
                this.zza = 0;
                int[] iArr2 = this.zzo;
                int i4 = this.zzm - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.zza = 11;
        double d = Double.parseDouble(this.zzk);
        long j2 = (long) d;
        if (j2 == d) {
            this.zzk = null;
            this.zza = 0;
            int[] iArr3 = this.zzo;
            int i5 = this.zzm - 1;
            iArr3[i5] = iArr3[i5] + 1;
            return j2;
        }
        String str = this.zzk;
        String strZzq = zzq();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 24 + strZzq.length());
        sb.append("Expected a long but was ");
        sb.append(str);
        sb.append(strZzq);
        throw new NumberFormatException(sb.toString());
    }

    public final int zzo() throws IOException, NumberFormatException {
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        if (iZzh == 15) {
            long j = this.zzi;
            int i = (int) j;
            if (j == i) {
                this.zza = 0;
                int[] iArr = this.zzo;
                int i2 = this.zzm - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            String strZzq = zzq();
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 24 + strZzq.length());
            sb.append("Expected an int but was ");
            sb.append(j);
            sb.append(strZzq);
            throw new NumberFormatException(sb.toString());
        }
        if (iZzh == 16) {
            char[] cArr = this.zzd;
            int i3 = this.zze;
            int i4 = this.zzj;
            this.zzk = new String(cArr, i3, i4);
            this.zze = i3 + i4;
        } else {
            if (iZzh != 8 && iZzh != 9 && iZzh != 10) {
                throw zzI("an int");
            }
            if (iZzh == 10) {
                this.zzk = zzx();
            } else {
                this.zzk = zzw(iZzh == 8 ? '\'' : '\"');
            }
            try {
                int i5 = Integer.parseInt(this.zzk);
                this.zza = 0;
                int[] iArr2 = this.zzo;
                int i6 = this.zzm - 1;
                iArr2[i6] = iArr2[i6] + 1;
                return i5;
            } catch (NumberFormatException unused) {
            }
        }
        this.zza = 11;
        double d = Double.parseDouble(this.zzk);
        int i7 = (int) d;
        if (i7 == d) {
            this.zzk = null;
            this.zza = 0;
            int[] iArr3 = this.zzo;
            int i8 = this.zzm - 1;
            iArr3[i8] = iArr3[i8] + 1;
            return i7;
        }
        String str = this.zzk;
        String strZzq2 = zzq();
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 24 + strZzq2.length());
        sb2.append("Expected an int but was ");
        sb2.append(str);
        sb2.append(strZzq2);
        throw new NumberFormatException(sb2.toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void zzp() throws IOException {
        int i = 0;
        do {
            int iZzh = this.zza;
            if (iZzh == 0) {
                iZzh = zzh();
            }
            switch (iZzh) {
                case 1:
                    zzA(3);
                    i++;
                    this.zza = 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.zzn[this.zzm - 1] = null;
                        i = 0;
                    }
                    this.zzm--;
                    i--;
                    this.zza = 0;
                    break;
                case 3:
                    zzA(1);
                    i++;
                    this.zza = 0;
                    break;
                case 4:
                    this.zzm--;
                    i--;
                    this.zza = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.zza = 0;
                    break;
                case 8:
                    zzy('\'');
                    this.zza = 0;
                    break;
                case 9:
                    zzy('\"');
                    this.zza = 0;
                    break;
                case 10:
                    zzz();
                    this.zza = 0;
                    break;
                case 12:
                    zzy('\'');
                    if (i == 0) {
                        this.zzn[this.zzm - 1] = "<skipped>";
                        i = 0;
                    }
                    this.zza = 0;
                    break;
                case 13:
                    zzy('\"');
                    if (i == 0) {
                        this.zzn[this.zzm - 1] = "<skipped>";
                        i = 0;
                    }
                    this.zza = 0;
                    break;
                case 14:
                    zzz();
                    if (i == 0) {
                        this.zzn[this.zzm - 1] = "<skipped>";
                        i = 0;
                    }
                    this.zza = 0;
                    break;
                case 16:
                    this.zze += this.zzj;
                    this.zza = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.zzo;
        int i2 = this.zzm - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    public final String zzq() {
        int i = this.zzg + 1;
        int i2 = this.zze - this.zzh;
        String strZzF = zzF(false);
        int length = String.valueOf(i).length();
        int i3 = i2 + 1;
        StringBuilder sb = new StringBuilder(length + 17 + String.valueOf(i3).length() + 6 + strZzF.length());
        sb.append(" at line ");
        sb.append(i);
        sb.append(" column ");
        sb.append(i3);
        sb.append(" path ");
        sb.append(strZzF);
        return sb.toString();
    }

    public final String zzr() {
        return zzF(false);
    }

    public final String zzs() {
        return zzF(true);
    }

    public final /* synthetic */ IllegalStateException zzt(String str) {
        return zzI("a name");
    }

    public final int zzu() throws IOException {
        int iZzh = this.zza;
        if (iZzh == 0) {
            iZzh = zzh();
        }
        switch (iZzh) {
            case 1:
                return zzjgx.zzc;
            case 2:
                return zzjgx.zzd;
            case 3:
                return zzjgx.zza;
            case 4:
                return zzjgx.zzb;
            case 5:
            case 6:
                return zzjgx.zzh;
            case 7:
                return zzjgx.zzi;
            case 8:
            case 9:
            case 10:
            case 11:
                return zzjgx.zzf;
            case 12:
            case 13:
            case 14:
                return zzjgx.zze;
            case 15:
            case 16:
                return zzjgx.zzg;
            default:
                return zzjgx.zzj;
        }
    }
}
