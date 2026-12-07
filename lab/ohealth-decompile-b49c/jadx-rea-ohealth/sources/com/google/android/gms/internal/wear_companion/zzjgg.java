package com.google.android.gms.internal.wear_companion;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.language.Soundex;

/* loaded from: classes3.dex */
public final class zzjgg {
    private static final TimeZone zza = TimeZone.getTimeZone("UTC");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    public static Date zza(String str, ParsePosition parsePosition) throws ParseException {
        ParsePosition parsePosition2;
        String string;
        int i;
        int i2;
        int i3;
        int iZzc;
        int iZzc2;
        int length;
        TimeZone timeZone;
        char cCharAt;
        ?? r3 = "Mismatching time zone indicator: ";
        try {
            int index = parsePosition.getIndex();
            int i4 = index + 4;
            int iZzc3 = zzc(str, index, i4);
            if (zzb(str, i4, Soundex.SILENT_MARKER)) {
                i4 = index + 5;
            }
            int i5 = i4 + 2;
            int iZzc4 = zzc(str, i4, i5);
            if (zzb(str, i5, Soundex.SILENT_MARKER)) {
                i5 = i4 + 3;
            }
            int length2 = i5 + 2;
            int iZzc5 = zzc(str, i5, length2);
            boolean zZzb = zzb(str, length2, 'T');
            if (!zZzb && str.length() <= length2) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iZzc3, iZzc4 - 1, iZzc5);
                gregorianCalendar.setLenient(false);
                parsePosition.setIndex(length2);
                return gregorianCalendar.getTime();
            }
            if (zZzb) {
                int i6 = i5 + 5;
                int iZzc6 = zzc(str, i5 + 3, i6);
                if (zzb(str, i6, AbstractJsonLexerKt.COLON)) {
                    i6 = i5 + 6;
                }
                int i7 = i6 + 2;
                int iZzc7 = zzc(str, i6, i7);
                int i8 = zzb(str, i7, AbstractJsonLexerKt.COLON) ? i6 + 3 : i7;
                if (str.length() <= i8 || (cCharAt = str.charAt(i8)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    length2 = i8;
                    i3 = iZzc7;
                    i2 = iZzc6;
                    iZzc = 0;
                } else {
                    int i9 = i8 + 2;
                    iZzc = zzc(str, i8, i9);
                    if (iZzc > 59 && iZzc < 63) {
                        iZzc = 59;
                    }
                    if (zzb(str, i9, '.')) {
                        int i10 = i8 + 3;
                        int i11 = i8 + 4;
                        while (i11 < str.length()) {
                            char cCharAt2 = str.charAt(i11);
                            int i12 = i11;
                            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                                i11 = i12 + 1;
                            }
                            length2 = i12;
                        }
                        length2 = str.length();
                        int iMin = Math.min(length2, i8 + 6);
                        iZzc2 = zzc(str, i10, iMin);
                        int i13 = iMin - i10;
                        if (i13 == 1) {
                            iZzc2 *= 100;
                        } else if (i13 == 2) {
                            iZzc2 *= 10;
                        }
                        i3 = iZzc7;
                        i2 = iZzc6;
                        i = iZzc4;
                    } else {
                        length2 = i9;
                        i3 = iZzc7;
                        i2 = iZzc6;
                    }
                }
                iZzc2 = 0;
                i = iZzc4;
            } else {
                i = iZzc4;
                i2 = 0;
                i3 = 0;
                iZzc = 0;
                iZzc2 = 0;
            }
            try {
                if (str.length() <= length2) {
                    throw new IllegalArgumentException("No time zone indicator");
                }
                char cCharAt3 = str.charAt(length2);
                try {
                    if (cCharAt3 == 'Z') {
                        timeZone = zza;
                        length = length2 + 1;
                    } else {
                        if (cCharAt3 != '+' && cCharAt3 != '-') {
                            StringBuilder sb = new StringBuilder(String.valueOf(cCharAt3).length() + 30);
                            sb.append("Invalid time zone indicator '");
                            sb.append(cCharAt3);
                            sb.append("'");
                            throw new IndexOutOfBoundsException(sb.toString());
                        }
                        String strSubstring = str.substring(length2);
                        if (strSubstring.length() < 5) {
                            StringBuilder sb2 = new StringBuilder(strSubstring.length() + 2);
                            sb2.append(strSubstring);
                            sb2.append("00");
                            strSubstring = sb2.toString();
                        }
                        length = length2 + strSubstring.length();
                        if (strSubstring.equals("+0000") || strSubstring.equals("+00:00")) {
                            timeZone = zza;
                        } else {
                            StringBuilder sb3 = new StringBuilder(strSubstring.length() + 3);
                            sb3.append("GMT");
                            sb3.append(strSubstring);
                            String string2 = sb3.toString();
                            TimeZone timeZone2 = TimeZone.getTimeZone(string2);
                            String id = timeZone2.getID();
                            if (!id.equals(string2) && !id.replace(":", "").equals(string2)) {
                                String id2 = timeZone2.getID();
                                StringBuilder sb4 = new StringBuilder(string2.length() + 53 + String.valueOf(id2).length());
                                sb4.append("Mismatching time zone indicator: ");
                                sb4.append(string2);
                                sb4.append(" given, resolves to ");
                                sb4.append(id2);
                                throw new IndexOutOfBoundsException(sb4.toString());
                            }
                            timeZone = timeZone2;
                        }
                    }
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                    gregorianCalendar2.setLenient(false);
                    gregorianCalendar2.set(1, iZzc3);
                    gregorianCalendar2.set(2, i - 1);
                    gregorianCalendar2.set(5, iZzc5);
                    gregorianCalendar2.set(11, i2);
                    gregorianCalendar2.set(12, i3);
                    gregorianCalendar2.set(13, iZzc);
                    gregorianCalendar2.set(14, iZzc2);
                    parsePosition.setIndex(length);
                    return gregorianCalendar2.getTime();
                } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
                    e = e;
                    parsePosition2 = parsePosition;
                    if (str == null) {
                        string = null;
                    } else {
                        StringBuilder sb5 = new StringBuilder(str.length() + 2);
                        sb5.append("\"");
                        sb5.append(str);
                        sb5.append("\"");
                        string = sb5.toString();
                    }
                    String message = e.getMessage();
                    if (message == null || message.isEmpty()) {
                        String name = e.getClass().getName();
                        StringBuilder sb6 = new StringBuilder(name.length() + 2);
                        sb6.append("(");
                        sb6.append(name);
                        sb6.append(")");
                        message = sb6.toString();
                    }
                    StringBuilder sb7 = new StringBuilder(String.valueOf(string).length() + 25 + message.length());
                    sb7.append("Failed to parse date [");
                    sb7.append(string);
                    sb7.append("]: ");
                    sb7.append(message);
                    ParseException parseException = new ParseException(sb7.toString(), parsePosition2.getIndex());
                    parseException.initCause(e);
                    throw parseException;
                }
            } catch (IllegalArgumentException | IndexOutOfBoundsException e2) {
                e = e2;
                parsePosition2 = r3;
            }
        } catch (IllegalArgumentException | IndexOutOfBoundsException e3) {
            e = e3;
            parsePosition2 = parsePosition;
        }
    }

    private static boolean zzb(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    private static int zzc(String str, int i, int i2) throws NumberFormatException {
        int i3;
        int i4;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i < i2) {
            i4 = i + 1;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: ".concat(String.valueOf(str.substring(i, i2))));
            }
            i3 = -iDigit;
        } else {
            i3 = 0;
            i4 = i;
        }
        while (i4 < i2) {
            int i5 = i4 + 1;
            int iDigit2 = Character.digit(str.charAt(i4), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: ".concat(String.valueOf(str.substring(i, i2))));
            }
            i3 = (i3 * 10) - iDigit2;
            i4 = i5;
        }
        return -i3;
    }
}
