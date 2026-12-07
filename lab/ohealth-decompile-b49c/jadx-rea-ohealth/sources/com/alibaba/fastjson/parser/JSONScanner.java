package com.alibaba.fastjson.parser;

import androidx.camera.video.AudioStats;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.TypeUtils;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* loaded from: classes9.dex */
public final class JSONScanner extends JSONLexerBase {
    private final int len;
    private final String text;

    public JSONScanner(String str) {
        this(str, JSON.DEFAULT_PARSER_FEATURE);
    }

    public static boolean charArrayCompare(String str, int i, char[] cArr) {
        int length = cArr.length;
        if (length + i > str.length()) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (cArr[i2] != str.charAt(i + i2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkDate(char c, char c2, char c3, char c4, char c5, char c6, int i, int i2) {
        if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
            if (c5 == '0') {
                if (c6 < '1' || c6 > '9') {
                    return false;
                }
            } else if (c5 != '1' || (c6 != '0' && c6 != '1' && c6 != '2')) {
                return false;
            }
            if (i == 48) {
                return i2 >= 49 && i2 <= 57;
            }
            if (i != 49 && i != 50) {
                return i == 51 && (i2 == 48 || i2 == 49);
            }
            if (i2 >= 48 && i2 <= 57) {
                return true;
            }
        }
        return false;
    }

    private boolean checkTime(char c, char c2, char c3, char c4, char c5, char c6) {
        if (c == '0') {
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        } else {
            if (c != '1') {
                if (c == '2' && c2 >= '0' && c2 <= '4') {
                }
                return false;
            }
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        }
        if (c3 < '0' || c3 > '5') {
            if (c3 != '6' || c4 != '0') {
                return false;
            }
        } else if (c4 < '0' || c4 > '9') {
            return false;
        }
        return (c5 < '0' || c5 > '5') ? c5 == '6' && c6 == '0' : c6 >= '0' && c6 <= '9';
    }

    private void setCalendar(char c, char c2, char c3, char c4, char c5, char c6, char c7, char c8) {
        Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar = calendar;
        calendar.set(1, ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0'));
        this.calendar.set(2, (((c5 - '0') * 10) + (c6 - '0')) - 1);
        this.calendar.set(5, ((c7 - '0') * 10) + (c8 - '0'));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String addSymbol(int i, int i2, int i3, SymbolTable symbolTable) {
        return symbolTable.addSymbol(this.text, i, i2, i3);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void arrayCopy(int i, char[] cArr, int i2, int i3) {
        this.text.getChars(i, i3 + i, cArr, i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public byte[] bytesValue() {
        if (this.token != 26) {
            return !this.hasSpecial ? IOUtils.decodeBase64(this.text, this.np + 1, this.sp) : IOUtils.decodeBase64(new String(this.sbuf, 0, this.sp));
        }
        int i = this.np + 1;
        int i2 = this.sp;
        if (i2 % 2 != 0) {
            throw new JSONException("illegal state. " + i2);
        }
        int i3 = i2 / 2;
        byte[] bArr = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i4 * 2) + i;
            char cCharAt = this.text.charAt(i5);
            char cCharAt2 = this.text.charAt(i5 + 1);
            char c = '7';
            int i6 = cCharAt - (cCharAt <= '9' ? '0' : '7');
            if (cCharAt2 <= '9') {
                c = '0';
            }
            bArr[i4] = (byte) ((i6 << 4) | (cCharAt2 - c));
        }
        return bArr;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char charAt(int i) {
        return i >= this.len ? JSONLexer.EOI : this.text.charAt(i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void copyTo(int i, int i2, char[] cArr) {
        this.text.getChars(i, i2 + i, cArr, 0);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final BigDecimal decimalValue() {
        char cCharAt = charAt((this.np + this.sp) - 1);
        int i = this.sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i--;
        }
        if (i > 65535) {
            throw new JSONException("decimal overflow");
        }
        int i2 = this.np;
        char[] cArr = this.sbuf;
        if (i < cArr.length) {
            this.text.getChars(i2, i2 + i, cArr, 0);
            return new BigDecimal(this.sbuf, 0, i, MathContext.UNLIMITED);
        }
        char[] cArr2 = new char[i];
        this.text.getChars(i2, i2 + i, cArr2, 0);
        return new BigDecimal(cArr2, 0, i, MathContext.UNLIMITED);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final int indexOf(char c, int i) {
        return this.text.indexOf(c, i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String info() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        int i2 = 1;
        int i3 = 0;
        while (i3 < this.bp) {
            if (this.text.charAt(i3) == '\n') {
                i++;
                i2 = 1;
            }
            i3++;
            i2++;
        }
        sb.append("pos ");
        sb.append(this.bp);
        sb.append(", line ");
        sb.append(i);
        sb.append(", column ");
        sb.append(i2);
        if (this.text.length() < 65535) {
            sb.append(this.text);
        } else {
            sb.append(this.text.substring(0, 65535));
        }
        return sb.toString();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean isEOF() {
        int i = this.bp;
        int i2 = this.len;
        return i == i2 || (this.ch == 26 && i + 1 >= i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean matchField2(char[] cArr) {
        while (JSONLexerBase.isWhitespace(this.ch)) {
            next();
        }
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = this.bp + cArr.length;
        int i = length + 1;
        char cCharAt = this.text.charAt(length);
        while (JSONLexerBase.isWhitespace(cCharAt)) {
            cCharAt = this.text.charAt(i);
            i++;
        }
        if (cCharAt != ':') {
            this.matchStat = -2;
            return false;
        }
        this.bp = i;
        this.ch = charAt(i);
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final char next() {
        int i = this.bp + 1;
        this.bp = i;
        char cCharAt = i >= this.len ? JSONLexer.EOI : this.text.charAt(i);
        this.ch = cCharAt;
        return cCharAt;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String numberString() {
        char cCharAt = charAt((this.np + this.sp) - 1);
        int i = this.sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i--;
        }
        return subString(this.np, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0114  */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Date scanDate(char c) {
        Date date;
        char cCharAt;
        long j;
        Date date2;
        char cCharAt2;
        boolean z = false;
        this.matchStat = 0;
        int i = this.bp;
        char c2 = this.ch;
        int i2 = i + 1;
        char cCharAt3 = charAt(i);
        Date date3 = null;
        if (cCharAt3 != '\"') {
            char c3 = '9';
            char c4 = '0';
            if (cCharAt3 != '-' && (cCharAt3 < '0' || cCharAt3 > '9')) {
                if (cCharAt3 == 'n') {
                    int i3 = i + 2;
                    if (charAt(i2) == 'u') {
                        int i4 = i + 3;
                        if (charAt(i3) == 'l') {
                            int i5 = i + 4;
                            if (charAt(i4) == 'l') {
                                cCharAt = charAt(i5);
                                this.bp = i5;
                                date2 = null;
                                date = null;
                            }
                        }
                    }
                }
                this.bp = i;
                this.ch = c2;
                this.matchStat = -1;
                return null;
            }
            if (cCharAt3 == '-') {
                cCharAt3 = charAt(i2);
                i2 = i + 2;
                z = true;
            }
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                date = null;
                cCharAt = cCharAt3;
                j = 0;
            } else {
                j = cCharAt3 - '0';
                while (true) {
                    int i6 = i2 + 1;
                    date = date3;
                    cCharAt2 = charAt(i2);
                    if (cCharAt2 < c4 || cCharAt2 > c3) {
                        break;
                    }
                    j = (j * 10) + (cCharAt2 - '0');
                    i2 = i6;
                    date3 = date;
                    c3 = '9';
                    c4 = '0';
                }
                if (cCharAt2 == ',' || cCharAt2 == ']') {
                    this.bp = i2;
                }
                cCharAt = cCharAt2;
            }
            if (j < 0) {
                this.bp = i;
                this.ch = c2;
                this.matchStat = -1;
                return date;
            }
            if (z) {
                j = -j;
            }
            date2 = new Date(j);
            if (cCharAt != ',') {
                int i7 = this.bp + 1;
                this.bp = i7;
                this.ch = charAt(i7);
                this.matchStat = 3;
                return date2;
            }
            int i8 = this.bp + 1;
            this.bp = i8;
            char cCharAt4 = charAt(i8);
            if (cCharAt4 == ',') {
                this.token = 16;
                int i9 = this.bp + 1;
                this.bp = i9;
                this.ch = charAt(i9);
            } else if (cCharAt4 == ']') {
                this.token = 15;
                int i10 = this.bp + 1;
                this.bp = i10;
                this.ch = charAt(i10);
            } else if (cCharAt4 == '}') {
                this.token = 13;
                int i11 = this.bp + 1;
                this.bp = i11;
                this.ch = charAt(i11);
            } else {
                if (cCharAt4 != 26) {
                    this.bp = i;
                    this.ch = c2;
                    this.matchStat = -1;
                    return date;
                }
                this.ch = JSONLexer.EOI;
                this.token = 20;
            }
            this.matchStat = 4;
            return date2;
        }
        int iIndexOf = indexOf('\"', i2);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str");
        }
        this.bp = i2;
        if (!scanISO8601DateIfMatch(false, iIndexOf - i2)) {
            this.bp = i;
            this.ch = c2;
            this.matchStat = -1;
            return null;
        }
        date2 = this.calendar.getTime();
        cCharAt = charAt(iIndexOf + 1);
        this.bp = i;
        while (cCharAt != ',' && cCharAt != ']') {
            if (!JSONLexerBase.isWhitespace(cCharAt)) {
                this.bp = i;
                this.ch = c2;
                this.matchStat = -1;
                return null;
            }
            int i12 = iIndexOf + 1;
            char cCharAt5 = charAt(iIndexOf + 2);
            iIndexOf = i12;
            cCharAt = cCharAt5;
        }
        this.bp = iIndexOf + 1;
        this.ch = cCharAt;
        date = null;
        if (cCharAt != ',') {
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public double scanDouble(char c) throws NumberFormatException {
        int i;
        char cCharAt;
        boolean z;
        boolean z2;
        long j;
        long j2;
        int i2;
        int i3;
        int i4;
        double d;
        int i5;
        char cCharAt2;
        this.matchStat = 0;
        int i6 = this.bp;
        int i7 = i6 + 1;
        char cCharAt3 = charAt(i6);
        boolean z3 = cCharAt3 == '\"';
        if (z3) {
            cCharAt3 = charAt(i7);
            i7 = i6 + 2;
        }
        boolean z4 = cCharAt3 == '-';
        if (z4) {
            cCharAt3 = charAt(i7);
            i7++;
        }
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            boolean z5 = z3;
            if (cCharAt3 == 'n') {
                int i8 = i7 + 1;
                if (charAt(i7) == 'u') {
                    int i9 = i7 + 2;
                    if (charAt(i8) == 'l') {
                        int i10 = i7 + 3;
                        if (charAt(i9) == 'l') {
                            this.matchStat = 5;
                            int i11 = i7 + 4;
                            char cCharAt4 = charAt(i10);
                            if (z5 && cCharAt4 == '\"') {
                                cCharAt4 = charAt(i11);
                                i11 = i7 + 5;
                            }
                            while (cCharAt4 != ',') {
                                if (cCharAt4 == ']') {
                                    this.bp = i11;
                                    this.ch = charAt(i11);
                                    this.matchStat = 5;
                                    this.token = 15;
                                    return AudioStats.AUDIO_AMPLITUDE_NONE;
                                }
                                if (!JSONLexerBase.isWhitespace(cCharAt4)) {
                                    this.matchStat = -1;
                                    return AudioStats.AUDIO_AMPLITUDE_NONE;
                                }
                                int i12 = i11 + 1;
                                char cCharAt5 = charAt(i11);
                                i11 = i12;
                                cCharAt4 = cCharAt5;
                            }
                            this.bp = i11;
                            this.ch = charAt(i11);
                            this.matchStat = 5;
                            this.token = 16;
                            return AudioStats.AUDIO_AMPLITUDE_NONE;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        long j3 = cCharAt3 - '0';
        while (true) {
            i = i7 + 1;
            cCharAt = charAt(i7);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j3 = (j3 * 10) + (cCharAt - '0');
            i7 = i;
        }
        if (cCharAt == '.') {
            int i13 = i7 + 2;
            char cCharAt6 = charAt(i);
            if (cCharAt6 < '0' || cCharAt6 > '9') {
                this.matchStat = -1;
                return AudioStats.AUDIO_AMPLITUDE_NONE;
            }
            boolean z6 = true;
            long j4 = (j3 * 10) + (cCharAt6 - '0');
            long j5 = 10;
            while (true) {
                i5 = i13 + 1;
                cCharAt2 = charAt(i13);
                if (cCharAt2 < '0' || cCharAt2 > '9') {
                    break;
                }
                j4 = (j4 * 10) + (cCharAt2 - '0');
                j5 *= 10;
                i13 = i5;
                z6 = z6;
            }
            long j6 = j5;
            i = i5;
            cCharAt = cCharAt2;
            z = z6;
            z2 = z3;
            j = j4;
            j2 = j6;
        } else {
            z = true;
            z2 = z3;
            j = j3;
            j2 = 1;
        }
        boolean z7 = (cCharAt == 'e' || cCharAt == 'E') ? z : false;
        if (z7) {
            int i14 = i + 1;
            char cCharAt7 = charAt(i);
            if (cCharAt7 == '+' || cCharAt7 == '-') {
                i += 2;
                cCharAt = charAt(i14);
            } else {
                i = i14;
                cCharAt = cCharAt7;
            }
            while (cCharAt >= '0' && cCharAt <= '9') {
                char cCharAt8 = charAt(i);
                i++;
                cCharAt = cCharAt8;
            }
        }
        if (!z2) {
            i2 = this.bp;
            int i15 = i;
            i3 = (i - i2) - 1;
            i4 = i15;
        } else {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return AudioStats.AUDIO_AMPLITUDE_NONE;
            }
            int i16 = i + 1;
            char cCharAt9 = charAt(i);
            i2 = this.bp + 1;
            i3 = (i16 - i2) - 2;
            i4 = i16;
            cCharAt = cCharAt9;
        }
        if (z7 || i3 >= 18) {
            d = Double.parseDouble(subString(i2, i3));
        } else {
            d = j / j2;
            if (z4) {
                d = -d;
            }
        }
        if (cCharAt != c) {
            this.matchStat = -1;
            return d;
        }
        this.bp = i4;
        this.ch = charAt(i4);
        this.matchStat = 3;
        this.token = 16;
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0104  */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean scanFieldBoolean(char[] cArr) {
        char cCharAt;
        boolean z;
        this.matchStat = 0;
        if (!charArrayCompare(this.text, this.bp, cArr)) {
            this.matchStat = -2;
            return false;
        }
        int i = this.bp;
        int length = cArr.length + i;
        int i2 = length + 1;
        char cCharAt2 = charAt(length);
        boolean z2 = cCharAt2 == '\"';
        if (z2) {
            cCharAt2 = charAt(i2);
            i2 = length + 2;
        }
        if (cCharAt2 != 't') {
            if (cCharAt2 == 'f') {
                int i3 = i2 + 1;
                if (charAt(i2) != 'a') {
                    this.matchStat = -1;
                    return false;
                }
                int i4 = i2 + 2;
                if (charAt(i3) != 'l') {
                    this.matchStat = -1;
                    return false;
                }
                int i5 = i2 + 3;
                if (charAt(i4) != 's') {
                    this.matchStat = -1;
                    return false;
                }
                int i6 = i2 + 4;
                if (charAt(i5) != 'e') {
                    this.matchStat = -1;
                    return false;
                }
                if (z2) {
                    int i7 = i2 + 5;
                    if (charAt(i6) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i6 = i7;
                }
                this.bp = i6;
                cCharAt = charAt(i6);
            } else if (cCharAt2 == '1') {
                if (z2) {
                    int i8 = i2 + 1;
                    if (charAt(i2) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i2 = i8;
                }
                this.bp = i2;
                cCharAt = charAt(i2);
            } else {
                if (cCharAt2 != '0') {
                    this.matchStat = -1;
                    return false;
                }
                if (z2) {
                    int i9 = i2 + 1;
                    if (charAt(i2) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i2 = i9;
                }
                this.bp = i2;
                cCharAt = charAt(i2);
            }
            z = false;
            while (cCharAt != ',') {
                if (cCharAt == '}') {
                    int i10 = this.bp + 1;
                    this.bp = i10;
                    char cCharAt3 = charAt(i10);
                    while (true) {
                        if (cCharAt3 == ',') {
                            this.token = 16;
                            int i11 = this.bp + 1;
                            this.bp = i11;
                            this.ch = charAt(i11);
                            break;
                        }
                        if (cCharAt3 == ']') {
                            this.token = 15;
                            int i12 = this.bp + 1;
                            this.bp = i12;
                            this.ch = charAt(i12);
                            break;
                        }
                        if (cCharAt3 == '}') {
                            this.token = 13;
                            int i13 = this.bp + 1;
                            this.bp = i13;
                            this.ch = charAt(i13);
                            break;
                        }
                        if (cCharAt3 == 26) {
                            this.token = 20;
                            break;
                        }
                        if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                            this.matchStat = -1;
                            return false;
                        }
                        int i14 = this.bp + 1;
                        this.bp = i14;
                        cCharAt3 = charAt(i14);
                    }
                    this.matchStat = 4;
                    return z;
                }
                if (!JSONLexerBase.isWhitespace(cCharAt)) {
                    this.bp = i;
                    charAt(i);
                    this.matchStat = -1;
                    return false;
                }
                int i15 = this.bp + 1;
                this.bp = i15;
                cCharAt = charAt(i15);
            }
            int i16 = this.bp + 1;
            this.bp = i16;
            this.ch = charAt(i16);
            this.matchStat = 3;
            this.token = 16;
            return z;
        }
        int i17 = i2 + 1;
        if (charAt(i2) != 'r') {
            this.matchStat = -1;
            return false;
        }
        int i18 = i2 + 2;
        if (charAt(i17) != 'u') {
            this.matchStat = -1;
            return false;
        }
        int i19 = i2 + 3;
        if (charAt(i18) != 'e') {
            this.matchStat = -1;
            return false;
        }
        if (z2) {
            int i20 = i2 + 4;
            if (charAt(i19) != '\"') {
                this.matchStat = -1;
                return false;
            }
            i19 = i20;
        }
        this.bp = i19;
        cCharAt = charAt(i19);
        z = true;
        while (cCharAt != ',') {
        }
        int i162 = this.bp + 1;
        this.bp = i162;
        this.ch = charAt(i162);
        this.matchStat = 3;
        this.token = 16;
        return z;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanFieldDate(char[] cArr) {
        Date date;
        char cCharAt;
        long j;
        Date date2;
        char cCharAt2;
        boolean z = false;
        this.matchStat = 0;
        int i = this.bp;
        char c = this.ch;
        Date date3 = null;
        if (!charArrayCompare(this.text, i, cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = this.bp + cArr.length;
        int i2 = length + 1;
        char cCharAt3 = charAt(length);
        boolean z2 = true;
        if (cCharAt3 == '\"') {
            int iIndexOf = indexOf('\"', i2);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            this.bp = i2;
            if (!scanISO8601DateIfMatch(false, iIndexOf - i2)) {
                this.bp = i;
                this.matchStat = -1;
                return null;
            }
            date2 = this.calendar.getTime();
            cCharAt2 = charAt(iIndexOf + 1);
            this.bp = i;
            while (cCharAt2 != ',' && cCharAt2 != '}') {
                if (!JSONLexerBase.isWhitespace(cCharAt2)) {
                    this.matchStat = -1;
                    return null;
                }
                int i3 = iIndexOf + 1;
                char cCharAt4 = charAt(iIndexOf + 2);
                iIndexOf = i3;
                cCharAt2 = cCharAt4;
            }
            this.bp = iIndexOf + 1;
            this.ch = cCharAt2;
            date = null;
        } else {
            char c2 = '9';
            if (cCharAt3 != '-' && (cCharAt3 < '0' || cCharAt3 > '9')) {
                this.matchStat = -1;
                return null;
            }
            if (cCharAt3 == '-') {
                cCharAt3 = charAt(i2);
                i2 = length + 2;
                z = true;
            }
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                date = null;
                cCharAt = cCharAt3;
                j = 0;
            } else {
                j = cCharAt3 - '0';
                while (true) {
                    int i4 = i2 + 1;
                    date = date3;
                    cCharAt = charAt(i2);
                    if (cCharAt < '0' || cCharAt > c2) {
                        break;
                    }
                    j = (j * 10) + (cCharAt - '0');
                    z2 = z2;
                    i2 = i4;
                    date3 = date;
                    c2 = '9';
                }
                if (cCharAt == ',' || cCharAt == '}') {
                    this.bp = i2;
                }
            }
            if (j < 0) {
                this.matchStat = -1;
                return date;
            }
            if (z) {
                j = -j;
            }
            date2 = new Date(j);
            cCharAt2 = cCharAt;
        }
        if (cCharAt2 == ',') {
            int i5 = this.bp + 1;
            this.bp = i5;
            this.ch = charAt(i5);
            this.matchStat = 3;
            this.token = 16;
            return date2;
        }
        int i6 = this.bp + 1;
        this.bp = i6;
        char cCharAt5 = charAt(i6);
        if (cCharAt5 == ',') {
            this.token = 16;
            int i7 = this.bp + 1;
            this.bp = i7;
            this.ch = charAt(i7);
        } else if (cCharAt5 == ']') {
            this.token = 15;
            int i8 = this.bp + 1;
            this.bp = i8;
            this.ch = charAt(i8);
        } else if (cCharAt5 == '}') {
            this.token = 13;
            int i9 = this.bp + 1;
            this.bp = i9;
            this.ch = charAt(i9);
        } else {
            if (cCharAt5 != 26) {
                this.bp = i;
                this.ch = c;
                this.matchStat = -1;
                return date;
            }
            this.token = 20;
        }
        this.matchStat = 4;
        return date2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0063, code lost:
    
        if (r12 != '.') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
    
        if (r4 >= 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006a, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006c, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
    
        if (r7 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006f, code lost:
    
        if (r12 == '\"') goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0071, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0073, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0074, code lost:
    
        r15 = r15 + 2;
        r12 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007a, code lost:
    
        r11 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x007f, code lost:
    
        if (r12 == ',') goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0081, code lost:
    
        if (r12 != '}') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0088, code lost:
    
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r12) == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008a, code lost:
    
        r15 = r11 + 1;
        r12 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0091, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0093, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0094, code lost:
    
        r14.bp = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009a, code lost:
    
        if (r12 != ',') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009c, code lost:
    
        r14.bp = r11;
        r14.ch = charAt(r11);
        r14.matchStat = 3;
        r14.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a9, code lost:
    
        if (r3 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ac, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ad, code lost:
    
        if (r12 != '}') goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00af, code lost:
    
        r14.bp = r11;
        r8 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b5, code lost:
    
        if (r8 != ',') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b7, code lost:
    
        r14.token = 16;
        r15 = r14.bp + 1;
        r14.bp = r15;
        r14.ch = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c7, code lost:
    
        if (r8 != ']') goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c9, code lost:
    
        r14.token = 15;
        r15 = r14.bp + 1;
        r14.bp = r15;
        r14.ch = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d9, code lost:
    
        if (r8 != '}') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00db, code lost:
    
        r14.token = 13;
        r15 = r14.bp + 1;
        r14.bp = r15;
        r14.ch = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ed, code lost:
    
        if (r8 != 26) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00ef, code lost:
    
        r14.token = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f3, code lost:
    
        r14.matchStat = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00fb, code lost:
    
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r8) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00fd, code lost:
    
        r8 = r14.bp + 1;
        r14.bp = r8;
        r8 = charAt(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0107, code lost:
    
        r14.bp = r1;
        r14.ch = r2;
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x010d, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x010e, code lost:
    
        if (r3 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0111, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0112, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x007a, code lost:
    
        r11 = r15;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int scanFieldInt(char[] cArr) {
        this.matchStat = 0;
        int i = this.bp;
        char c = this.ch;
        if (!charArrayCompare(this.text, i, cArr)) {
            this.matchStat = -2;
            return 0;
        }
        int length = this.bp + cArr.length;
        int i2 = length + 1;
        char cCharAt = charAt(length);
        boolean z = cCharAt == '\"';
        if (z) {
            cCharAt = charAt(i2);
            i2 = length + 2;
        }
        boolean z2 = cCharAt == '-';
        if (z2) {
            cCharAt = charAt(i2);
            i2++;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i3 = cCharAt - '0';
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = charAt(i2);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                break;
            }
            int i5 = i3 * 10;
            if (i5 < i3) {
                this.matchStat = -1;
                return 0;
            }
            i3 = i5 + (cCharAt2 - '0');
            i2 = i4;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldLong(char[] cArr) {
        int i;
        long j;
        char cCharAt;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.bp;
        char c = this.ch;
        long j2 = 0;
        if (!charArrayCompare(this.text, i2, cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = this.bp + cArr.length;
        int i3 = length + 1;
        char cCharAt2 = charAt(length);
        boolean z2 = cCharAt2 == '\"';
        if (z2) {
            cCharAt2 = charAt(i3);
            i3 = length + 2;
        }
        if (cCharAt2 == '-') {
            cCharAt2 = charAt(i3);
            i3++;
            z = true;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            this.bp = i2;
            this.ch = c;
            this.matchStat = -1;
            return 0L;
        }
        long j3 = cCharAt2 - '0';
        while (true) {
            i = i3 + 1;
            j = j2;
            cCharAt = charAt(i3);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j3 = (j3 * 10) + (cCharAt - '0');
            i3 = i;
            j2 = j;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return j;
        }
        if (z2) {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return j;
            }
            cCharAt = charAt(i);
            i = i3 + 2;
        }
        if (cCharAt == ',' || cCharAt == '}') {
            this.bp = i - 1;
        }
        if (j3 < j && (j3 != Long.MIN_VALUE || !z)) {
            this.bp = i2;
            this.ch = c;
            this.matchStat = -1;
            return j;
        }
        while (true) {
            if (cCharAt == ',') {
                int i4 = this.bp + 1;
                this.bp = i4;
                this.ch = charAt(i4);
                this.matchStat = 3;
                this.token = 16;
                if (z) {
                    return -j3;
                }
            } else if (cCharAt == '}') {
                int i5 = this.bp + 1;
                this.bp = i5;
                char cCharAt3 = charAt(i5);
                while (true) {
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i6 = this.bp + 1;
                        this.bp = i6;
                        this.ch = charAt(i6);
                        break;
                    }
                    if (cCharAt3 == ']') {
                        this.token = 15;
                        int i7 = this.bp + 1;
                        this.bp = i7;
                        this.ch = charAt(i7);
                        break;
                    }
                    if (cCharAt3 == '}') {
                        this.token = 13;
                        int i8 = this.bp + 1;
                        this.bp = i8;
                        this.ch = charAt(i8);
                        break;
                    }
                    if (cCharAt3 == 26) {
                        this.token = 20;
                        break;
                    }
                    if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                        this.bp = i2;
                        this.ch = c;
                        this.matchStat = -1;
                        return j;
                    }
                    int i9 = this.bp + 1;
                    this.bp = i9;
                    cCharAt3 = charAt(i9);
                }
                this.matchStat = 4;
                if (z) {
                    return -j3;
                }
            } else {
                if (!JSONLexerBase.isWhitespace(cCharAt)) {
                    this.matchStat = -1;
                    return j;
                }
                this.bp = i;
                char cCharAt4 = charAt(i);
                i++;
                cCharAt = cCharAt4;
            }
        }
        return j3;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String scanFieldString(char[] cArr) {
        this.matchStat = 0;
        int i = this.bp;
        char c = this.ch;
        while (!charArrayCompare(this.text, this.bp, cArr)) {
            if (!JSONLexerBase.isWhitespace(this.ch)) {
                this.matchStat = -2;
                return stringDefaultValue();
            }
            next();
            while (JSONLexerBase.isWhitespace(this.ch)) {
                next();
            }
        }
        int length = this.bp + cArr.length;
        int i2 = length + 1;
        char cCharAt = charAt(length);
        int i3 = 0;
        if (cCharAt != '\"') {
            while (JSONLexerBase.isWhitespace(cCharAt)) {
                i3++;
                int i4 = i2 + 1;
                char cCharAt2 = charAt(i2);
                i2 = i4;
                cCharAt = cCharAt2;
            }
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return stringDefaultValue();
            }
        }
        int iIndexOf = indexOf('\"', i2);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str");
        }
        String strSubString = subString(i2, iIndexOf - i2);
        if (strSubString.indexOf(92) != -1) {
            while (true) {
                int i5 = 0;
                for (int i6 = iIndexOf - 1; i6 >= 0 && charAt(i6) == '\\'; i6--) {
                    i5++;
                }
                if (i5 % 2 == 0) {
                    break;
                }
                iIndexOf = indexOf('\"', iIndexOf + 1);
            }
            int i7 = this.bp;
            int length2 = iIndexOf - (((cArr.length + i7) + 1) + i3);
            strSubString = JSONLexerBase.readString(sub_chars(i7 + cArr.length + 1 + i3, length2), length2);
        }
        if ((this.features & Feature.TrimStringFieldValue.mask) != 0) {
            strSubString = strSubString.trim();
        }
        char cCharAt3 = charAt(iIndexOf + 1);
        while (cCharAt3 != ',' && cCharAt3 != '}') {
            if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                this.matchStat = -1;
                return stringDefaultValue();
            }
            char cCharAt4 = charAt(iIndexOf + 2);
            iIndexOf++;
            cCharAt3 = cCharAt4;
        }
        this.bp = iIndexOf + 1;
        this.ch = cCharAt3;
        if (cCharAt3 == ',') {
            int i8 = iIndexOf + 2;
            this.bp = i8;
            this.ch = charAt(i8);
            this.matchStat = 3;
            return strSubString;
        }
        int i9 = iIndexOf + 2;
        this.bp = i9;
        char cCharAt5 = charAt(i9);
        if (cCharAt5 == ',') {
            this.token = 16;
            int i10 = this.bp + 1;
            this.bp = i10;
            this.ch = charAt(i10);
        } else if (cCharAt5 == ']') {
            this.token = 15;
            int i11 = this.bp + 1;
            this.bp = i11;
            this.ch = charAt(i11);
        } else if (cCharAt5 == '}') {
            this.token = 13;
            int i12 = this.bp + 1;
            this.bp = i12;
            this.ch = charAt(i12);
        } else {
            if (cCharAt5 != 26) {
                this.bp = i;
                this.ch = c;
                this.matchStat = -1;
                return stringDefaultValue();
            }
            this.token = 20;
        }
        this.matchStat = 4;
        return strSubString;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00df, code lost:
    
        if (r9 != ']') goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e5, code lost:
    
        if (r3.size() != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e7, code lost:
    
        r2 = charAt(r1);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f3, code lost:
    
        r18.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f5, code lost:
    
        return null;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Collection<String> scanFieldStringArray(char[] cArr, Class<?> cls) {
        boolean z;
        int i;
        char cCharAt;
        boolean z2;
        int i2;
        char cCharAt2;
        this.matchStat = 0;
        while (true) {
            char c = this.ch;
            if (c != '\n' && c != ' ') {
                break;
            }
            int i3 = this.bp + 1;
            this.bp = i3;
            this.ch = i3 >= this.len ? (char) 26 : this.text.charAt(i3);
        }
        if (!charArrayCompare(this.text, this.bp, cArr)) {
            this.matchStat = -2;
            return null;
        }
        Collection<String> collectionNewCollectionByType = newCollectionByType(cls);
        int i4 = this.bp;
        char c2 = this.ch;
        int length = cArr.length + i4;
        int i5 = length + 1;
        if (charAt(length) == '[') {
            int i6 = length + 2;
            char cCharAt3 = charAt(i5);
            while (true) {
                if (cCharAt3 == '\"') {
                    int iIndexOf = indexOf('\"', i6);
                    if (iIndexOf == -1) {
                        throw new JSONException("unclosed str");
                    }
                    String strSubString = subString(i6, iIndexOf - i6);
                    z = true;
                    if (strSubString.indexOf(92) != -1) {
                        while (true) {
                            int i7 = 0;
                            for (int i8 = iIndexOf - 1; i8 >= 0 && charAt(i8) == '\\'; i8--) {
                                i7++;
                            }
                            if (i7 % 2 == 0) {
                                break;
                            }
                            iIndexOf = indexOf('\"', iIndexOf + 1);
                        }
                        int i9 = iIndexOf - i6;
                        strSubString = JSONLexerBase.readString(sub_chars(i6, i9), i9);
                    }
                    int i10 = iIndexOf + 1;
                    i2 = iIndexOf + 2;
                    cCharAt2 = charAt(i10);
                    collectionNewCollectionByType.add(strSubString);
                } else {
                    z = true;
                    if (cCharAt3 != 'n' || !this.text.startsWith("ull", i6)) {
                        break;
                    }
                    i2 = i6 + 4;
                    cCharAt2 = charAt(i6 + 3);
                    collectionNewCollectionByType.add(null);
                }
                if (cCharAt2 == ',') {
                    i6 = i2 + 1;
                    cCharAt3 = charAt(i2);
                } else {
                    if (cCharAt2 != ']') {
                        this.matchStat = -1;
                        return null;
                    }
                    i = i2 + 1;
                    cCharAt = charAt(i2);
                    while (JSONLexerBase.isWhitespace(cCharAt)) {
                        cCharAt = charAt(i);
                        i++;
                    }
                }
            }
        } else {
            z = true;
            if (!this.text.startsWith("ull", i5)) {
                this.matchStat = -1;
                return null;
            }
            int i11 = length + 4;
            i = length + 5;
            cCharAt = charAt(i11);
            collectionNewCollectionByType = null;
        }
        this.bp = i;
        if (cCharAt == ',') {
            this.ch = charAt(i);
            this.matchStat = 3;
            return collectionNewCollectionByType;
        }
        if (cCharAt != '}') {
            this.ch = c2;
            this.bp = i4;
            this.matchStat = -1;
            return null;
        }
        char cCharAt4 = charAt(i);
        do {
            if (cCharAt4 == ',') {
                this.token = 16;
                int i12 = this.bp + 1;
                this.bp = i12;
                this.ch = charAt(i12);
            } else if (cCharAt4 == ']') {
                this.token = 15;
                int i13 = this.bp + 1;
                this.bp = i13;
                this.ch = charAt(i13);
            } else if (cCharAt4 == '}') {
                this.token = 13;
                int i14 = this.bp + 1;
                this.bp = i14;
                this.ch = charAt(i14);
            } else if (cCharAt4 == 26) {
                this.token = 20;
                this.ch = cCharAt4;
            } else {
                z2 = false;
                while (JSONLexerBase.isWhitespace(cCharAt4)) {
                    int i15 = i + 1;
                    char cCharAt5 = charAt(i);
                    this.bp = i15;
                    cCharAt4 = cCharAt5;
                    i = i15;
                    z2 = z;
                }
            }
            this.matchStat = 4;
            return collectionNewCollectionByType;
        } while (z2);
        this.matchStat = -1;
        return null;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldSymbol(char[] cArr) {
        this.matchStat = 0;
        while (!charArrayCompare(this.text, this.bp, cArr)) {
            if (!JSONLexerBase.isWhitespace(this.ch)) {
                this.matchStat = -2;
                return 0L;
            }
            next();
            while (JSONLexerBase.isWhitespace(this.ch)) {
                next();
            }
        }
        int length = this.bp + cArr.length;
        int i = length + 1;
        char cCharAt = charAt(length);
        if (cCharAt != '\"') {
            while (JSONLexerBase.isWhitespace(cCharAt)) {
                cCharAt = charAt(i);
                i++;
            }
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0L;
            }
        }
        long j = TypeUtils.fnv1a_64_magic_hashcode;
        while (true) {
            int i2 = i + 1;
            char cCharAt2 = charAt(i);
            if (cCharAt2 == '\"') {
                this.bp = i2;
                char cCharAt3 = charAt(i2);
                this.ch = cCharAt3;
                while (cCharAt3 != ',') {
                    if (cCharAt3 == '}') {
                        next();
                        skipWhitespace();
                        char current = getCurrent();
                        if (current == ',') {
                            this.token = 16;
                            int i3 = this.bp + 1;
                            this.bp = i3;
                            this.ch = charAt(i3);
                        } else if (current == ']') {
                            this.token = 15;
                            int i4 = this.bp + 1;
                            this.bp = i4;
                            this.ch = charAt(i4);
                        } else if (current == '}') {
                            this.token = 13;
                            int i5 = this.bp + 1;
                            this.bp = i5;
                            this.ch = charAt(i5);
                        } else {
                            if (current != 26) {
                                this.matchStat = -1;
                                return 0L;
                            }
                            this.token = 20;
                        }
                        this.matchStat = 4;
                        return j;
                    }
                    if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                        this.matchStat = -1;
                        return 0L;
                    }
                    int i6 = this.bp + 1;
                    this.bp = i6;
                    cCharAt3 = charAt(i6);
                }
                int i7 = this.bp + 1;
                this.bp = i7;
                this.ch = charAt(i7);
                this.matchStat = 3;
                return j;
            }
            if (i2 > this.len) {
                this.matchStat = -1;
                return 0L;
            }
            j = (j ^ cCharAt2) * TypeUtils.fnv1a_64_magic_prime;
            i = i2;
        }
    }

    public boolean scanISO8601DateIfMatch() {
        return scanISO8601DateIfMatch(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007e, code lost:
    
        if (r13 != '.') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0080, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0082, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0083, code lost:
    
        if (r7 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
    
        if (r13 == '\"') goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0089, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        r13 = charAt(r12);
        r12 = r3 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
    
        if (r4 >= 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0093, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0095, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0098, code lost:
    
        if (r13 != r17) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009a, code lost:
    
        r16.bp = r12;
        r16.ch = charAt(r12);
        r16.matchStat = 3;
        r16.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a7, code lost:
    
        if (r6 == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00aa, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00af, code lost:
    
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r13) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b1, code lost:
    
        r13 = charAt(r12);
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b9, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bb, code lost:
    
        if (r6 == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00be, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bf, code lost:
    
        return r4;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int scanInt(char c) {
        this.matchStat = 0;
        int i = this.bp;
        int i2 = i + 1;
        char cCharAt = charAt(i);
        while (JSONLexerBase.isWhitespace(cCharAt)) {
            cCharAt = charAt(i2);
            i2++;
        }
        boolean z = cCharAt == '\"';
        if (z) {
            cCharAt = charAt(i2);
            i2++;
        }
        boolean z2 = cCharAt == '-';
        if (z2) {
            cCharAt = charAt(i2);
            i2++;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            if (cCharAt == 'n') {
                int i3 = i2 + 1;
                if (charAt(i2) == 'u') {
                    int i4 = i2 + 2;
                    if (charAt(i3) == 'l') {
                        int i5 = i2 + 3;
                        if (charAt(i4) == 'l') {
                            this.matchStat = 5;
                            int i6 = i2 + 4;
                            char cCharAt2 = charAt(i5);
                            if (z && cCharAt2 == '\"') {
                                cCharAt2 = charAt(i6);
                                i6 = i2 + 5;
                            }
                            while (cCharAt2 != ',') {
                                if (cCharAt2 == ']') {
                                    this.bp = i6;
                                    this.ch = charAt(i6);
                                    this.matchStat = 5;
                                    this.token = 15;
                                    return 0;
                                }
                                if (!JSONLexerBase.isWhitespace(cCharAt2)) {
                                    this.matchStat = -1;
                                    return 0;
                                }
                                char cCharAt3 = charAt(i6);
                                i6++;
                                cCharAt2 = cCharAt3;
                            }
                            this.bp = i6;
                            this.ch = charAt(i6);
                            this.matchStat = 5;
                            this.token = 16;
                            return 0;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return 0;
        }
        int i7 = cCharAt - '0';
        while (true) {
            int i8 = i2 + 1;
            char cCharAt4 = charAt(i2);
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                break;
            }
            int i9 = i7 * 10;
            if (i9 < i7) {
                throw new JSONException("parseInt error : " + subString(i, i2));
            }
            i7 = i9 + (cCharAt4 - '0');
            i2 = i8;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public long scanLong(char c) {
        int i;
        char cCharAt;
        this.matchStat = 0;
        int i2 = this.bp;
        int i3 = i2 + 1;
        char cCharAt2 = charAt(i2);
        boolean z = cCharAt2 == '\"';
        if (z) {
            cCharAt2 = charAt(i3);
            i3 = i2 + 2;
        }
        boolean z2 = cCharAt2 == '-';
        if (z2) {
            cCharAt2 = charAt(i3);
            i3++;
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            long j = cCharAt2 - '0';
            while (true) {
                i = i3 + 1;
                cCharAt = charAt(i3);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                j = (j * 10) + (cCharAt - '0');
                i3 = i;
            }
            if (cCharAt == '.') {
                this.matchStat = -1;
                return 0L;
            }
            if (z) {
                if (cCharAt != '\"') {
                    this.matchStat = -1;
                    return 0L;
                }
                cCharAt = charAt(i);
                i = i3 + 2;
            }
            if (j < 0 && (j != Long.MIN_VALUE || !z2)) {
                this.matchStat = -1;
                return 0L;
            }
            while (cCharAt != c) {
                if (!JSONLexerBase.isWhitespace(cCharAt)) {
                    this.matchStat = -1;
                    return j;
                }
                cCharAt = charAt(i);
                i++;
            }
            this.bp = i;
            this.ch = charAt(i);
            this.matchStat = 3;
            this.token = 16;
            return z2 ? -j : j;
        }
        if (cCharAt2 == 'n') {
            int i4 = i3 + 1;
            if (charAt(i3) == 'u') {
                int i5 = i3 + 2;
                if (charAt(i4) == 'l') {
                    int i6 = i3 + 3;
                    if (charAt(i5) == 'l') {
                        this.matchStat = 5;
                        int i7 = i3 + 4;
                        char cCharAt3 = charAt(i6);
                        if (z && cCharAt3 == '\"') {
                            cCharAt3 = charAt(i7);
                            i7 = i3 + 5;
                        }
                        while (cCharAt3 != ',') {
                            if (cCharAt3 == ']') {
                                this.bp = i7;
                                this.ch = charAt(i7);
                                this.matchStat = 5;
                                this.token = 15;
                                return 0L;
                            }
                            if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                                this.matchStat = -1;
                                return 0L;
                            }
                            char cCharAt4 = charAt(i7);
                            i7++;
                            cCharAt3 = cCharAt4;
                        }
                        this.bp = i7;
                        this.ch = charAt(i7);
                        this.matchStat = 5;
                        this.token = 16;
                        return 0L;
                    }
                }
            }
        }
        this.matchStat = -1;
        return 0L;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String scanTypeName(SymbolTable symbolTable) {
        int iIndexOf;
        if (!this.text.startsWith("\"@type\":\"", this.bp) || (iIndexOf = this.text.indexOf(34, this.bp + 9)) == -1) {
            return null;
        }
        int i = this.bp + 9;
        this.bp = i;
        int iCharAt = 0;
        while (i < iIndexOf) {
            iCharAt = (iCharAt * 31) + this.text.charAt(i);
            i++;
        }
        int i2 = this.bp;
        String strAddSymbol = addSymbol(i2, iIndexOf - i2, iCharAt, symbolTable);
        char cCharAt = this.text.charAt(iIndexOf + 1);
        if (cCharAt != ',' && cCharAt != ']') {
            return null;
        }
        int i3 = iIndexOf + 2;
        this.bp = i3;
        this.ch = this.text.charAt(i3);
        return strAddSymbol;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean seekArrayToItem(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("index must > 0, but " + i);
        }
        int i2 = this.token;
        if (i2 == 20) {
            return false;
        }
        if (i2 != 14) {
            throw new UnsupportedOperationException();
        }
        for (int i3 = 0; i3 < i; i3++) {
            skipWhitespace();
            char c = this.ch;
            if (c == '\"' || c == '\'') {
                skipString();
                char c2 = this.ch;
                if (c2 != ',') {
                    if (c2 != ']') {
                        throw new JSONException("illegal json.");
                    }
                    next();
                    nextToken(16);
                    return false;
                }
                next();
            } else {
                if (c == '{') {
                    next();
                    this.token = 12;
                    skipObject(false);
                } else {
                    if (c != '[') {
                        for (int i4 = this.bp + 1; i4 < this.text.length(); i4++) {
                            char cCharAt = this.text.charAt(i4);
                            if (cCharAt == ',') {
                                int i5 = i4 + 1;
                                this.bp = i5;
                                this.ch = charAt(i5);
                            } else {
                                if (cCharAt == ']') {
                                    int i6 = i4 + 1;
                                    this.bp = i6;
                                    this.ch = charAt(i6);
                                    nextToken();
                                    return false;
                                }
                            }
                        }
                        throw new JSONException("illegal json.");
                    }
                    next();
                    this.token = 14;
                    skipArray(false);
                }
                int i7 = this.token;
                if (i7 != 16) {
                    if (i7 == 15) {
                        return false;
                    }
                    throw new UnsupportedOperationException();
                }
            }
        }
        nextToken();
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long j, boolean z) {
        char c;
        int i = this.token;
        int i2 = -1;
        if (i == 20) {
            return -1;
        }
        if (i != 13) {
            int i3 = 15;
            if (i != 15) {
                int i4 = 16;
                if (i != 12 && i != 16) {
                    throw new UnsupportedOperationException(JSONToken.name(this.token));
                }
                while (true) {
                    char c2 = this.ch;
                    if (c2 == '}') {
                        next();
                        nextToken();
                        return i2;
                    }
                    char cCharAt = JSONLexer.EOI;
                    if (c2 == 26) {
                        return i2;
                    }
                    if (c2 != '\"') {
                        skipWhitespace();
                    }
                    if (this.ch != '\"') {
                        throw new UnsupportedOperationException();
                    }
                    int i5 = this.bp + 1;
                    long j2 = TypeUtils.fnv1a_64_magic_hashcode;
                    while (true) {
                        if (i5 >= this.text.length()) {
                            break;
                        }
                        char cCharAt2 = this.text.charAt(i5);
                        if (cCharAt2 == '\\') {
                            i5++;
                            if (i5 == this.text.length()) {
                                throw new JSONException("unclosed str, " + info());
                            }
                            cCharAt2 = this.text.charAt(i5);
                        }
                        if (cCharAt2 == '\"') {
                            int i6 = i5 + 1;
                            this.bp = i6;
                            this.ch = i6 >= this.text.length() ? (char) 26 : this.text.charAt(this.bp);
                        } else {
                            j2 = (j2 ^ cCharAt2) * TypeUtils.fnv1a_64_magic_prime;
                            i5++;
                        }
                    }
                    int i7 = i2;
                    if (j2 == j) {
                        if (this.ch != ':') {
                            skipWhitespace();
                        }
                        if (this.ch != ':') {
                            return 3;
                        }
                        int i8 = this.bp + 1;
                        this.bp = i8;
                        char cCharAt3 = i8 >= this.text.length() ? (char) 26 : this.text.charAt(i8);
                        this.ch = cCharAt3;
                        if (cCharAt3 == ',') {
                            int i9 = this.bp + 1;
                            this.bp = i9;
                            if (i9 < this.text.length()) {
                                cCharAt = this.text.charAt(i9);
                            }
                            this.ch = cCharAt;
                            this.token = i4;
                            return 3;
                        }
                        if (cCharAt3 == ']') {
                            int i10 = this.bp + 1;
                            this.bp = i10;
                            if (i10 < this.text.length()) {
                                cCharAt = this.text.charAt(i10);
                            }
                            this.ch = cCharAt;
                            this.token = i3;
                            return 3;
                        }
                        if (cCharAt3 == '}') {
                            int i11 = this.bp + 1;
                            this.bp = i11;
                            if (i11 < this.text.length()) {
                                cCharAt = this.text.charAt(i11);
                            }
                            this.ch = cCharAt;
                            this.token = 13;
                            return 3;
                        }
                        if (cCharAt3 < '0' || cCharAt3 > '9') {
                            nextToken(2);
                            return 3;
                        }
                        this.sp = 0;
                        this.pos = this.bp;
                        scanNumber();
                        return 3;
                    }
                    if (this.ch != ':') {
                        skipWhitespace();
                    }
                    if (this.ch != ':') {
                        throw new JSONException("illegal json, " + info());
                    }
                    int i12 = this.bp + 1;
                    this.bp = i12;
                    char cCharAt4 = i12 >= this.text.length() ? (char) 26 : this.text.charAt(i12);
                    this.ch = cCharAt4;
                    if (cCharAt4 != '\"' && cCharAt4 != '\'' && cCharAt4 != '{' && cCharAt4 != '[' && cCharAt4 != '0' && cCharAt4 != '1' && cCharAt4 != '2' && cCharAt4 != '3' && cCharAt4 != '4' && cCharAt4 != '5' && cCharAt4 != '6' && cCharAt4 != '7' && cCharAt4 != '8' && cCharAt4 != '9' && cCharAt4 != '+' && cCharAt4 != '-') {
                        skipWhitespace();
                    }
                    char c3 = this.ch;
                    if (c3 == '-' || c3 == '+' || (c3 >= '0' && c3 <= '9')) {
                        next();
                        while (true) {
                            c = this.ch;
                            if (c < '0' || c > '9') {
                                break;
                            }
                            next();
                        }
                        if (c == '.') {
                            next();
                            while (true) {
                                char c4 = this.ch;
                                if (c4 < '0' || c4 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        char c5 = this.ch;
                        if (c5 == 'E' || c5 == 'e') {
                            next();
                            char c6 = this.ch;
                            if (c6 == '-' || c6 == '+') {
                                next();
                            }
                            while (true) {
                                char c7 = this.ch;
                                if (c7 < '0' || c7 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        if (this.ch != ',') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c3 == '\"') {
                        skipString();
                        char c8 = this.ch;
                        if (c8 != ',' && c8 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c3 == 't') {
                        next();
                        if (this.ch == 'r') {
                            next();
                            if (this.ch == 'u') {
                                next();
                                if (this.ch == 'e') {
                                    next();
                                }
                            }
                        }
                        char c9 = this.ch;
                        if (c9 != ',' && c9 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c3 == 'n') {
                        next();
                        if (this.ch == 'u') {
                            next();
                            if (this.ch == 'l') {
                                next();
                                if (this.ch == 'l') {
                                    next();
                                }
                            }
                        }
                        char c10 = this.ch;
                        if (c10 != ',' && c10 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c3 == 'f') {
                        next();
                        if (this.ch == 'a') {
                            next();
                            if (this.ch == 'l') {
                                next();
                                if (this.ch == 's') {
                                    next();
                                    if (this.ch == 'e') {
                                        next();
                                    }
                                }
                            }
                        }
                        char c11 = this.ch;
                        if (c11 != ',' && c11 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c3 == '{') {
                        int i13 = this.bp + 1;
                        this.bp = i13;
                        this.ch = i13 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i13);
                        if (z) {
                            this.token = 12;
                            return 1;
                        }
                        skipObject(false);
                        if (this.token == 13) {
                            return i7;
                        }
                    } else {
                        if (c3 != '[') {
                            throw new UnsupportedOperationException();
                        }
                        next();
                        if (z) {
                            this.token = 14;
                            return 2;
                        }
                        skipArray(false);
                        if (this.token == 13) {
                            return i7;
                        }
                    }
                    i2 = i7;
                    i3 = 15;
                    i4 = 16;
                }
            }
        }
        nextToken();
        return -1;
    }

    public void setTime(char c, char c2, char c3, char c4, char c5, char c6) {
        this.calendar.set(11, ((c - '0') * 10) + (c2 - '0'));
        this.calendar.set(12, ((c3 - '0') * 10) + (c4 - '0'));
        this.calendar.set(13, ((c5 - '0') * 10) + (c6 - '0'));
    }

    public void setTimeZone(char c, char c2, char c3) {
        setTimeZone(c, c2, c3, '0', '0');
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipArray() {
        skipArray(false);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject() {
        skipObject(false);
    }

    public final void skipString() {
        if (this.ch != '\"') {
            throw new UnsupportedOperationException();
        }
        int i = this.bp;
        while (true) {
            i++;
            if (i >= this.text.length()) {
                throw new JSONException("unclosed str");
            }
            char cCharAt = this.text.charAt(i);
            if (cCharAt == '\\') {
                if (i < this.len - 1) {
                    i++;
                }
            } else if (cCharAt == '\"') {
                String str = this.text;
                int i2 = i + 1;
                this.bp = i2;
                this.ch = str.charAt(i2);
                return;
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String stringVal() {
        return !this.hasSpecial ? subString(this.np + 1, this.sp) : new String(this.sbuf, 0, this.sp);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String subString(int i, int i2) {
        if (!ASMUtils.IS_ANDROID) {
            return this.text.substring(i, i2 + i);
        }
        char[] cArr = this.sbuf;
        if (i2 < cArr.length) {
            this.text.getChars(i, i + i2, cArr, 0);
            return new String(this.sbuf, 0, i2);
        }
        char[] cArr2 = new char[i2];
        this.text.getChars(i, i2 + i, cArr2, 0);
        return new String(cArr2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char[] sub_chars(int i, int i2) {
        if (ASMUtils.IS_ANDROID) {
            char[] cArr = this.sbuf;
            if (i2 < cArr.length) {
                this.text.getChars(i, i2 + i, cArr, 0);
                return this.sbuf;
            }
        }
        char[] cArr2 = new char[i2];
        this.text.getChars(i, i2 + i, cArr2, 0);
        return cArr2;
    }

    public JSONScanner(String str, int i) {
        super(i);
        this.text = str;
        this.len = str.length();
        this.bp = -1;
        next();
        if (this.ch == 65279) {
            next();
        }
    }

    public boolean scanISO8601DateIfMatch(boolean z) {
        return scanISO8601DateIfMatch(z, this.len - this.bp);
    }

    public void setTimeZone(char c, char c2, char c3, char c4, char c5) {
        int i = ((((c2 - '0') * 10) + (c3 - '0')) * 3600000) + ((((c4 - '0') * 10) + (c5 - '0')) * 60000);
        if (c == '-') {
            i = -i;
        }
        if (this.calendar.getTimeZone().getRawOffset() != i) {
            this.calendar.setTimeZone(new SimpleTimeZone(i, Integer.toString(i)));
        }
    }

    public final void skipArray(boolean z) {
        int i = this.bp;
        boolean z2 = false;
        int i2 = 0;
        while (i < this.text.length()) {
            char cCharAt = this.text.charAt(i);
            if (cCharAt == '\\') {
                if (i >= this.len - 1) {
                    this.ch = cCharAt;
                    this.bp = i;
                    throw new JSONException("illegal str, " + info());
                }
                i++;
            } else if (cCharAt == '\"') {
                z2 = !z2;
            } else if (cCharAt != '[') {
                char cCharAt2 = JSONLexer.EOI;
                if (cCharAt == '{' && z) {
                    int i3 = this.bp + 1;
                    this.bp = i3;
                    if (i3 < this.text.length()) {
                        cCharAt2 = this.text.charAt(i3);
                    }
                    this.ch = cCharAt2;
                    skipObject(z);
                } else if (cCharAt == ']' && !z2 && i2 - 1 == -1) {
                    int i4 = i + 1;
                    this.bp = i4;
                    if (i4 == this.text.length()) {
                        this.ch = JSONLexer.EOI;
                        this.token = 20;
                        return;
                    } else {
                        this.ch = this.text.charAt(this.bp);
                        nextToken(16);
                        return;
                    }
                }
            } else if (!z2) {
                i2++;
            }
            i++;
        }
        if (i != this.text.length()) {
            return;
        }
        throw new JSONException("illegal str, " + info());
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject(boolean z) {
        int i = this.bp;
        boolean z2 = false;
        int i2 = 0;
        while (i < this.text.length()) {
            char cCharAt = this.text.charAt(i);
            if (cCharAt == '\\') {
                if (i >= this.len - 1) {
                    this.ch = cCharAt;
                    this.bp = i;
                    throw new JSONException("illegal str, " + info());
                }
                i++;
            } else if (cCharAt == '\"') {
                z2 = !z2;
            } else if (cCharAt != '{') {
                if (cCharAt == '}' && !z2 && i2 - 1 == -1) {
                    int i3 = i + 1;
                    this.bp = i3;
                    int length = this.text.length();
                    char cCharAt2 = JSONLexer.EOI;
                    if (i3 == length) {
                        this.ch = JSONLexer.EOI;
                        this.token = 20;
                        return;
                    }
                    char cCharAt3 = this.text.charAt(this.bp);
                    this.ch = cCharAt3;
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i4 = this.bp + 1;
                        this.bp = i4;
                        if (i4 < this.text.length()) {
                            cCharAt2 = this.text.charAt(i4);
                        }
                        this.ch = cCharAt2;
                        return;
                    }
                    if (cCharAt3 == '}') {
                        this.token = 13;
                        next();
                        return;
                    } else if (cCharAt3 != ']') {
                        nextToken(16);
                        return;
                    } else {
                        this.token = 15;
                        next();
                        return;
                    }
                }
            } else if (!z2) {
                i2++;
            }
            i++;
        }
        for (int i5 = 0; i5 < this.bp; i5++) {
            if (i5 < this.text.length() && this.text.charAt(i5) == ' ') {
                i++;
            }
        }
        if (i != this.text.length()) {
            return;
        }
        throw new JSONException("illegal str, " + info());
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean scanISO8601DateIfMatch(boolean z, int i) throws NumberFormatException {
        boolean z2;
        int i2;
        char c;
        char c2;
        int i3;
        int i4;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        int i5;
        char c8;
        int i6;
        int i7;
        int i8;
        int i9;
        char c9;
        char c10;
        char cCharAt;
        char c11;
        char c12;
        char c13;
        int i10;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        char c19;
        char c20;
        int i11;
        char c21;
        int i12;
        int i13;
        char cCharAt2;
        char c22;
        char c23;
        char c24;
        char c25;
        int i14;
        char cCharAt3;
        int i15;
        char cCharAt4;
        char cCharAt5;
        if (i < 8) {
            return false;
        }
        char cCharAt6 = charAt(this.bp);
        char cCharAt7 = charAt(this.bp + 1);
        char cCharAt8 = charAt(this.bp + 2);
        char cCharAt9 = charAt(this.bp + 3);
        char cCharAt10 = charAt(this.bp + 4);
        char cCharAt11 = charAt(this.bp + 5);
        char cCharAt12 = charAt(this.bp + 6);
        char cCharAt13 = charAt(this.bp + 7);
        if (z) {
            z2 = false;
            i2 = 3;
        } else {
            i2 = 3;
            if (i > 13) {
                char cCharAt14 = charAt((this.bp + i) - 1);
                z2 = false;
                char cCharAt15 = charAt((this.bp + i) - 2);
                if (cCharAt6 == '/' && cCharAt7 == 'D' && cCharAt8 == 'a' && cCharAt9 == 't' && cCharAt10 == 'e' && cCharAt11 == '(' && cCharAt14 == '/' && cCharAt15 == ')') {
                    int i16 = -1;
                    for (int i17 = 6; i17 < i; i17++) {
                        char cCharAt16 = charAt(this.bp + i17);
                        if (cCharAt16 != '+') {
                            if (cCharAt16 < '0' || cCharAt16 > '9') {
                                break;
                            }
                        } else {
                            i16 = i17;
                        }
                    }
                    if (i16 == -1) {
                        return false;
                    }
                    int i18 = this.bp;
                    int i19 = i18 + 6;
                    long j = Long.parseLong(subString(i19, (i18 + i16) - i19));
                    Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
                    this.calendar = calendar;
                    calendar.setTimeInMillis(j);
                    this.token = 5;
                    return true;
                }
            } else {
                z2 = false;
            }
        }
        if (i == 8 || i == 14) {
            c = '9';
            c2 = '0';
            i3 = 5;
            i4 = 11;
        } else if (i == 16) {
            char cCharAt17 = charAt(this.bp + 10);
            if (cCharAt17 != 'T') {
                if (cCharAt17 != ' ') {
                }
                c2 = '0';
                i3 = 5;
                i4 = 11;
                c = '9';
            }
            c = '9';
            c2 = '0';
            i3 = 5;
            i4 = 11;
        } else {
            if (i != 17 || charAt(this.bp + 6) == '-') {
                if (i < 9) {
                    return z2;
                }
                char cCharAt18 = charAt(this.bp + 8);
                char cCharAt19 = charAt(this.bp + 9);
                if ((cCharAt10 == '-' && cCharAt13 == '-') || (cCharAt10 == '/' && cCharAt13 == '/')) {
                    if (cCharAt19 == ' ') {
                        c14 = cCharAt6;
                        c15 = cCharAt11;
                        c16 = cCharAt9;
                        c17 = cCharAt12;
                        c18 = cCharAt18;
                        c19 = cCharAt7;
                        c20 = cCharAt8;
                        i11 = 9;
                        c21 = '0';
                    } else {
                        c14 = cCharAt6;
                        c15 = cCharAt11;
                        c16 = cCharAt9;
                        c18 = cCharAt19;
                        c17 = cCharAt12;
                        c21 = cCharAt18;
                        c19 = cCharAt7;
                        c20 = cCharAt8;
                        i11 = 10;
                    }
                } else if (cCharAt10 == '-' && cCharAt12 == '-') {
                    if (cCharAt18 == ' ') {
                        c14 = cCharAt6;
                        c17 = cCharAt11;
                        c16 = cCharAt9;
                        c18 = cCharAt13;
                        c19 = cCharAt7;
                        c20 = cCharAt8;
                        i11 = 8;
                        c15 = '0';
                        c21 = '0';
                    } else {
                        c14 = cCharAt6;
                        c17 = cCharAt11;
                        c16 = cCharAt9;
                        c21 = cCharAt13;
                        c18 = cCharAt18;
                        c19 = cCharAt7;
                        c20 = cCharAt8;
                        i11 = 9;
                        c15 = '0';
                    }
                } else if ((cCharAt8 == '.' && cCharAt11 == '.') || (cCharAt8 == '-' && cCharAt11 == '-')) {
                    c21 = cCharAt6;
                    c17 = cCharAt10;
                    c15 = cCharAt9;
                    c16 = cCharAt19;
                    c14 = cCharAt12;
                    c19 = cCharAt13;
                    c20 = cCharAt18;
                    c18 = cCharAt7;
                    i11 = 10;
                } else if (cCharAt18 == 'T') {
                    c14 = cCharAt6;
                    c15 = cCharAt10;
                    c17 = cCharAt11;
                    c16 = cCharAt9;
                    c21 = cCharAt12;
                    c18 = cCharAt13;
                    c19 = cCharAt7;
                    c20 = cCharAt8;
                    i11 = 8;
                } else {
                    if (cCharAt10 != 24180 && cCharAt10 != 45380) {
                        return z2;
                    }
                    if (cCharAt13 != 26376 && cCharAt13 != 50900) {
                        if (cCharAt12 != 26376 && cCharAt12 != 50900) {
                            return z2;
                        }
                        if (cCharAt18 == 26085 || cCharAt18 == 51068) {
                            c14 = cCharAt6;
                            c17 = cCharAt11;
                            c16 = cCharAt9;
                            c18 = cCharAt13;
                            c19 = cCharAt7;
                            c20 = cCharAt8;
                            i11 = 10;
                            c15 = '0';
                            c21 = '0';
                        } else {
                            if (cCharAt19 != 26085 && cCharAt19 != 51068) {
                                return z2;
                            }
                            c14 = cCharAt6;
                            c17 = cCharAt11;
                            c16 = cCharAt9;
                            c21 = cCharAt13;
                            c18 = cCharAt18;
                            c19 = cCharAt7;
                            c20 = cCharAt8;
                            i11 = 10;
                            c15 = '0';
                        }
                    } else if (cCharAt19 == 26085 || cCharAt19 == 51068) {
                        c14 = cCharAt6;
                        c15 = cCharAt11;
                        c16 = cCharAt9;
                        c17 = cCharAt12;
                        c18 = cCharAt18;
                        c19 = cCharAt7;
                        c20 = cCharAt8;
                        i11 = 10;
                        c21 = '0';
                    } else {
                        if (charAt(this.bp + 10) != 26085 && charAt(this.bp + 10) != 51068) {
                            return z2;
                        }
                        c14 = cCharAt6;
                        c15 = cCharAt11;
                        c16 = cCharAt9;
                        c18 = cCharAt19;
                        c17 = cCharAt12;
                        c21 = cCharAt18;
                        c19 = cCharAt7;
                        c20 = cCharAt8;
                        i11 = 11;
                    }
                }
                char c26 = c14;
                char c27 = c19;
                char c28 = c20;
                char c29 = c16;
                char c30 = c15;
                char c31 = c17;
                char c32 = c21;
                char c33 = c18;
                if (!checkDate(c14, c19, c20, c16, c15, c17, c21, c18)) {
                    return z2;
                }
                setCalendar(c26, c27, c28, c29, c30, c31, c32, c33);
                char cCharAt20 = charAt(this.bp + i11);
                if (cCharAt20 == 'T' && i == 16 && i11 == 8 && charAt(this.bp + 15) == 'Z') {
                    char cCharAt21 = charAt(this.bp + i11 + 1);
                    char cCharAt22 = charAt(this.bp + i11 + 2);
                    char cCharAt23 = charAt(this.bp + i11 + 3);
                    char cCharAt24 = charAt(this.bp + i11 + 4);
                    char cCharAt25 = charAt(this.bp + i11 + 5);
                    char cCharAt26 = charAt(this.bp + i11 + 6);
                    if (!checkTime(cCharAt21, cCharAt22, cCharAt23, cCharAt24, cCharAt25, cCharAt26)) {
                        return z2;
                    }
                    setTime(cCharAt21, cCharAt22, cCharAt23, cCharAt24, cCharAt25, cCharAt26);
                    boolean z3 = z2;
                    this.calendar.set(14, z3 ? 1 : 0);
                    if (this.calendar.getTimeZone().getRawOffset() != 0) {
                        String[] availableIDs = TimeZone.getAvailableIDs(z3 ? 1 : 0);
                        if (availableIDs.length > 0) {
                            this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs[z3 ? 1 : 0]));
                        }
                    }
                    this.token = 5;
                    return true;
                }
                if (cCharAt20 != 'T' && (cCharAt20 != ' ' || z)) {
                    if (cCharAt20 != '\"' && cCharAt20 != 26 && cCharAt20 != 26085 && cCharAt20 != 51068) {
                        if ((cCharAt20 != '+' && cCharAt20 != '-') || this.len != i11 + 6 || charAt(this.bp + i11 + 3) != ':' || charAt(this.bp + i11 + 4) != '0' || charAt(this.bp + i11 + 5) != '0') {
                            return false;
                        }
                        setTime('0', '0', '0', '0', '0', '0');
                        this.calendar.set(14, 0);
                        setTimeZone(cCharAt20, charAt(this.bp + i11 + 1), charAt(this.bp + i11 + 2));
                        return true;
                    }
                    this.calendar.set(11, 0);
                    this.calendar.set(12, 0);
                    this.calendar.set(13, 0);
                    this.calendar.set(14, 0);
                    int i20 = this.bp + i11;
                    this.bp = i20;
                    this.ch = charAt(i20);
                    this.token = 5;
                    return true;
                }
                if (i < i11 + 9 || charAt(this.bp + i11 + 3) != ':' || charAt(this.bp + i11 + 6) != ':') {
                    return false;
                }
                char cCharAt27 = charAt(this.bp + i11 + 1);
                char cCharAt28 = charAt(this.bp + i11 + 2);
                char cCharAt29 = charAt(this.bp + i11 + 4);
                char cCharAt30 = charAt(this.bp + i11 + 5);
                char cCharAt31 = charAt(this.bp + i11 + 7);
                char cCharAt32 = charAt(this.bp + i11 + 8);
                if (!checkTime(cCharAt27, cCharAt28, cCharAt29, cCharAt30, cCharAt31, cCharAt32)) {
                    return false;
                }
                setTime(cCharAt27, cCharAt28, cCharAt29, cCharAt30, cCharAt31, cCharAt32);
                if (charAt(this.bp + i11 + 9) == '.') {
                    int i21 = i11 + 11;
                    if (i < i21 || (cCharAt3 = charAt(this.bp + i11 + 10)) < '0' || cCharAt3 > '9') {
                        return false;
                    }
                    int i22 = cCharAt3 - '0';
                    if (i <= i21 || (cCharAt5 = charAt(this.bp + i11 + 11)) < '0' || cCharAt5 > '9') {
                        i15 = 2;
                        i12 = 1;
                    } else {
                        i22 = (i22 * 10) + (cCharAt5 - '0');
                        i15 = 2;
                        i12 = 2;
                    }
                    if (i12 != i15 || (cCharAt4 = charAt(this.bp + i11 + 12)) < '0' || cCharAt4 > '9') {
                        i13 = i22;
                    } else {
                        i13 = (cCharAt4 - '0') + (i22 * 10);
                        i12 = i2;
                    }
                } else {
                    i12 = -1;
                    i13 = 0;
                }
                this.calendar.set(14, i13);
                char cCharAt33 = charAt(this.bp + i11 + 10 + i12);
                if (cCharAt33 == ' ') {
                    i12++;
                    cCharAt33 = charAt(this.bp + i11 + 10 + i12);
                }
                int i23 = i12;
                if (cCharAt33 == '+' || cCharAt33 == '-') {
                    char cCharAt34 = charAt(this.bp + i11 + 10 + i23 + 1);
                    if (cCharAt34 < '0' || cCharAt34 > '1' || (cCharAt2 = charAt(this.bp + i11 + 10 + i23 + 2)) < '0' || cCharAt2 > '9') {
                        return false;
                    }
                    char cCharAt35 = charAt(this.bp + i11 + 10 + i23 + 3);
                    if (cCharAt35 == ':') {
                        char cCharAt36 = charAt(this.bp + i11 + 10 + i23 + 4);
                        char cCharAt37 = charAt(this.bp + i11 + 10 + i23 + 5);
                        if (cCharAt36 == '4' && cCharAt37 == '5') {
                            if (cCharAt34 != '1' || (cCharAt2 != '2' && cCharAt2 != '3')) {
                                if (cCharAt34 != '0') {
                                    return false;
                                }
                                if (cCharAt2 != '5' && cCharAt2 != '8') {
                                    return false;
                                }
                            }
                        } else if ((cCharAt36 != '0' && cCharAt36 != '3') || cCharAt37 != '0') {
                            return false;
                        }
                        c24 = cCharAt36;
                        c23 = cCharAt2;
                        c25 = cCharAt37;
                        i14 = 6;
                    } else if (cCharAt35 == '0') {
                        char cCharAt38 = charAt(this.bp + i11 + 10 + i23 + 4);
                        if (cCharAt38 != '0' && cCharAt38 != '3') {
                            return false;
                        }
                        c24 = cCharAt38;
                        c23 = cCharAt2;
                        i14 = 5;
                        c25 = '0';
                    } else {
                        if (cCharAt35 == '3') {
                            c22 = '0';
                            if (charAt(this.bp + i11 + 10 + i23 + 4) == '0') {
                                c23 = cCharAt2;
                                c24 = '3';
                                c25 = '0';
                            }
                            i14 = 5;
                        } else {
                            c22 = '0';
                        }
                        if (cCharAt35 == '4' && charAt(this.bp + i11 + 10 + i23 + 4) == '5') {
                            c25 = '5';
                            c23 = cCharAt2;
                            c24 = '4';
                            i14 = 5;
                        } else {
                            c23 = cCharAt2;
                            c24 = c22;
                            c25 = c24;
                            i14 = i2;
                        }
                    }
                    setTimeZone(cCharAt33, cCharAt34, c23, c24, c25);
                } else if (cCharAt33 == 'Z') {
                    if (this.calendar.getTimeZone().getRawOffset() != 0) {
                        String[] availableIDs2 = TimeZone.getAvailableIDs(0);
                        if (availableIDs2.length > 0) {
                            this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs2[0]));
                        }
                    }
                    i14 = 1;
                } else {
                    i14 = 0;
                }
                int i24 = i11 + 10 + i23 + i14;
                char cCharAt39 = charAt(this.bp + i24);
                if (cCharAt39 != 26 && cCharAt39 != '\"') {
                    return false;
                }
                int i25 = this.bp + i24;
                this.bp = i25;
                this.ch = charAt(i25);
                this.token = 5;
                return true;
            }
            c2 = '0';
            i3 = 5;
            i4 = 11;
            c = '9';
        }
        if (z) {
            return z2;
        }
        char cCharAt40 = charAt(this.bp + 8);
        boolean z4 = cCharAt10 == '-' && cCharAt13 == '-';
        boolean z5 = z4 && i == 16;
        boolean z6 = z4 && i == 17;
        if (z6 || z5) {
            cCharAt13 = charAt(this.bp + 9);
            c3 = cCharAt6;
            c4 = 'T';
            c5 = cCharAt11;
            c6 = cCharAt9;
            c7 = cCharAt12;
            i5 = i4;
            c8 = cCharAt40;
        } else {
            if (cCharAt10 == '-' && cCharAt12 == '-') {
                c3 = cCharAt6;
                c4 = 'T';
                c7 = cCharAt11;
                c6 = cCharAt9;
                c5 = c2;
                c8 = c5;
            } else {
                c3 = cCharAt6;
                c4 = 'T';
                c5 = cCharAt10;
                c7 = cCharAt11;
                c6 = cCharAt9;
                c8 = cCharAt12;
            }
            i5 = i4;
        }
        char c34 = cCharAt13;
        char c35 = c5;
        char c36 = c7;
        char c37 = c8;
        if (!checkDate(c3, cCharAt7, cCharAt8, c6, c5, c7, c8, c34)) {
            return false;
        }
        char c38 = c6;
        char c39 = c4;
        char c40 = c3;
        int i26 = i5;
        char c41 = c;
        setCalendar(c40, cCharAt7, cCharAt8, c38, c35, c36, c37, c34);
        if (i != 8) {
            char cCharAt41 = charAt(this.bp + 9);
            char cCharAt42 = charAt(this.bp + 10);
            char cCharAt43 = charAt(this.bp + i26);
            char cCharAt44 = charAt(this.bp + 12);
            char cCharAt45 = charAt(this.bp + 13);
            if ((z6 && cCharAt42 == c39 && cCharAt45 == ':' && charAt(this.bp + 16) == 'Z') || (z5 && ((cCharAt42 == ' ' || cCharAt42 == c39) && cCharAt45 == ':'))) {
                char cCharAt46 = charAt(this.bp + 14);
                cCharAt = charAt(this.bp + 15);
                c13 = cCharAt43;
                c11 = cCharAt46;
                c12 = cCharAt44;
                c10 = c2;
                c9 = c10;
            } else {
                c9 = cCharAt45;
                c10 = cCharAt44;
                cCharAt = cCharAt43;
                c11 = cCharAt42;
                c12 = cCharAt41;
                c13 = cCharAt40;
            }
            boolean zCheckTime = checkTime(c13, c12, c11, cCharAt, c10, c9);
            char c42 = c11;
            char c43 = c13;
            char c44 = c12;
            if (!zCheckTime) {
                return false;
            }
            if (i != 17 || z6) {
                i10 = 0;
            } else {
                char cCharAt47 = charAt(this.bp + 14);
                char cCharAt48 = charAt(this.bp + 15);
                char cCharAt49 = charAt(this.bp + 16);
                if (cCharAt47 < c2 || cCharAt47 > c41 || cCharAt48 < c2 || cCharAt48 > c41 || cCharAt49 < c2 || cCharAt49 > c41) {
                    return false;
                }
                i10 = ((cCharAt47 - c2) * 100) + ((cCharAt48 - c2) * 10) + (cCharAt49 - c2);
            }
            int i27 = (c44 - c2) + ((c43 - c2) * 10);
            i7 = ((c42 - '0') * 10) + (cCharAt - c2);
            int i28 = ((c10 - c2) * 10) + (c9 - c2);
            i9 = i27;
            i6 = i28;
            i8 = i10;
        } else {
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        }
        this.calendar.set(i26, i9);
        this.calendar.set(12, i7);
        this.calendar.set(13, i6);
        this.calendar.set(14, i8);
        this.token = i3;
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final boolean charArrayCompare(char[] cArr) {
        return charArrayCompare(this.text, this.bp, cArr);
    }

    public JSONScanner(char[] cArr, int i) {
        this(cArr, i, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(char[] cArr, int i, int i2) {
        this(new String(cArr, 0, i), i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String[] scanFieldStringArray(char[] cArr, int i, SymbolTable symbolTable) throws NumberFormatException {
        int i2;
        char cCharAt;
        int i3 = this.bp;
        char c = this.ch;
        while (JSONLexerBase.isWhitespace(this.ch)) {
            next();
        }
        if (cArr != null) {
            this.matchStat = 0;
            if (!charArrayCompare(cArr)) {
                this.matchStat = -2;
                return null;
            }
            int length = this.bp + cArr.length;
            int i4 = length + 1;
            char cCharAt2 = this.text.charAt(length);
            while (JSONLexerBase.isWhitespace(cCharAt2)) {
                cCharAt2 = this.text.charAt(i4);
                i4++;
            }
            if (cCharAt2 == ':') {
                i2 = i4 + 1;
                cCharAt = this.text.charAt(i4);
                while (JSONLexerBase.isWhitespace(cCharAt)) {
                    cCharAt = this.text.charAt(i2);
                    i2++;
                }
            } else {
                this.matchStat = -1;
                return null;
            }
        } else {
            i2 = this.bp + 1;
            cCharAt = this.ch;
        }
        if (cCharAt == '[') {
            this.bp = i2;
            this.ch = this.text.charAt(i2);
            String[] strArr = i >= 0 ? new String[i] : new String[4];
            int i5 = 0;
            while (true) {
                if (JSONLexerBase.isWhitespace(this.ch)) {
                    next();
                } else {
                    if (this.ch != '\"') {
                        this.bp = i3;
                        this.ch = c;
                        this.matchStat = -1;
                        return null;
                    }
                    String strScanSymbol = scanSymbol(symbolTable, '\"');
                    if (i5 == strArr.length) {
                        String[] strArr2 = new String[strArr.length + (strArr.length >> 1) + 1];
                        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                        strArr = strArr2;
                    }
                    int i6 = i5 + 1;
                    strArr[i5] = strScanSymbol;
                    while (JSONLexerBase.isWhitespace(this.ch)) {
                        next();
                    }
                    if (this.ch == ',') {
                        next();
                        i5 = i6;
                    } else {
                        if (strArr.length != i6) {
                            String[] strArr3 = new String[i6];
                            System.arraycopy(strArr, 0, strArr3, 0, i6);
                            strArr = strArr3;
                        }
                        while (JSONLexerBase.isWhitespace(this.ch)) {
                            next();
                        }
                        if (this.ch == ']') {
                            next();
                            return strArr;
                        }
                        this.bp = i3;
                        this.ch = c;
                        this.matchStat = -1;
                        return null;
                    }
                }
            }
        } else {
            if (cCharAt == 'n' && this.text.startsWith("ull", this.bp + 1)) {
                int i7 = this.bp + 4;
                this.bp = i7;
                this.ch = this.text.charAt(i7);
                return null;
            }
            this.matchStat = -1;
            return null;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long[] jArr) {
        char c;
        int i = this.token;
        if (i != 12 && i != 16) {
            throw new UnsupportedOperationException();
        }
        while (true) {
            char c2 = this.ch;
            if (c2 == '}') {
                next();
                nextToken();
                this.matchStat = -1;
                return -1;
            }
            char cCharAt = JSONLexer.EOI;
            if (c2 == 26) {
                this.matchStat = -1;
                return -1;
            }
            if (c2 != '\"') {
                skipWhitespace();
            }
            if (this.ch == '\"') {
                int i2 = this.bp + 1;
                long j = TypeUtils.fnv1a_64_magic_hashcode;
                while (true) {
                    if (i2 >= this.text.length()) {
                        break;
                    }
                    char cCharAt2 = this.text.charAt(i2);
                    if (cCharAt2 == '\\') {
                        i2++;
                        if (i2 != this.text.length()) {
                            cCharAt2 = this.text.charAt(i2);
                        } else {
                            throw new JSONException("unclosed str, " + info());
                        }
                    }
                    if (cCharAt2 == '\"') {
                        int i3 = i2 + 1;
                        this.bp = i3;
                        this.ch = i3 >= this.text.length() ? (char) 26 : this.text.charAt(this.bp);
                    } else {
                        j = (j ^ cCharAt2) * TypeUtils.fnv1a_64_magic_prime;
                        i2++;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (i4 >= jArr.length) {
                        i4 = -1;
                        break;
                    }
                    if (j == jArr[i4]) {
                        break;
                    }
                    i4++;
                }
                if (i4 != -1) {
                    if (this.ch != ':') {
                        skipWhitespace();
                    }
                    if (this.ch == ':') {
                        int i5 = this.bp + 1;
                        this.bp = i5;
                        char cCharAt3 = i5 >= this.text.length() ? (char) 26 : this.text.charAt(i5);
                        this.ch = cCharAt3;
                        if (cCharAt3 == ',') {
                            int i6 = this.bp + 1;
                            this.bp = i6;
                            if (i6 < this.text.length()) {
                                cCharAt = this.text.charAt(i6);
                            }
                            this.ch = cCharAt;
                            this.token = 16;
                        } else if (cCharAt3 == ']') {
                            int i7 = this.bp + 1;
                            this.bp = i7;
                            if (i7 < this.text.length()) {
                                cCharAt = this.text.charAt(i7);
                            }
                            this.ch = cCharAt;
                            this.token = 15;
                        } else if (cCharAt3 == '}') {
                            int i8 = this.bp + 1;
                            this.bp = i8;
                            if (i8 < this.text.length()) {
                                cCharAt = this.text.charAt(i8);
                            }
                            this.ch = cCharAt;
                            this.token = 13;
                        } else if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                            this.sp = 0;
                            this.pos = this.bp;
                            scanNumber();
                        } else {
                            nextToken(2);
                        }
                    }
                    this.matchStat = 3;
                    return i4;
                }
                if (this.ch != ':') {
                    skipWhitespace();
                }
                if (this.ch == ':') {
                    int i9 = this.bp + 1;
                    this.bp = i9;
                    char cCharAt4 = i9 >= this.text.length() ? (char) 26 : this.text.charAt(i9);
                    this.ch = cCharAt4;
                    if (cCharAt4 != '\"' && cCharAt4 != '\'' && cCharAt4 != '{' && cCharAt4 != '[' && cCharAt4 != '0' && cCharAt4 != '1' && cCharAt4 != '2' && cCharAt4 != '3' && cCharAt4 != '4' && cCharAt4 != '5' && cCharAt4 != '6' && cCharAt4 != '7' && cCharAt4 != '8' && cCharAt4 != '9' && cCharAt4 != '+' && cCharAt4 != '-') {
                        skipWhitespace();
                    }
                    char c3 = this.ch;
                    if (c3 == '-' || c3 == '+' || (c3 >= '0' && c3 <= '9')) {
                        next();
                        while (true) {
                            c = this.ch;
                            if (c < '0' || c > '9') {
                                break;
                            }
                            next();
                        }
                        if (c == '.') {
                            next();
                            while (true) {
                                char c4 = this.ch;
                                if (c4 < '0' || c4 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        char c5 = this.ch;
                        if (c5 == 'E' || c5 == 'e') {
                            next();
                            char c6 = this.ch;
                            if (c6 == '-' || c6 == '+') {
                                next();
                            }
                            while (true) {
                                char c7 = this.ch;
                                if (c7 < '0' || c7 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        if (this.ch != ',') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c3 == '\"') {
                        skipString();
                        char c8 = this.ch;
                        if (c8 != ',' && c8 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c3 == '{') {
                        int i10 = this.bp + 1;
                        this.bp = i10;
                        if (i10 < this.text.length()) {
                            cCharAt = this.text.charAt(i10);
                        }
                        this.ch = cCharAt;
                        skipObject(false);
                    } else if (c3 == '[') {
                        next();
                        skipArray(false);
                    } else {
                        throw new UnsupportedOperationException();
                    }
                } else {
                    throw new JSONException("illegal json, " + info());
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
    }
}
