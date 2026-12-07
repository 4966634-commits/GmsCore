package com.oplus.aiunit.vision;

import com.adobe.xmp.XMPException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.SimpleTimeZone;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.threeten.bp.Year;

/* loaded from: classes9.dex */
public final class fw9 {
    public static h0q a(String str) throws XMPException {
        return b(str, new i0q());
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0224  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static h0q b(String str, h0q h0qVar) throws XMPException {
        int i;
        int i2;
        int i3;
        if (str == null) {
            throw new XMPException("Parameter must not be null", 4);
        }
        if (str.length() == 0) {
            return h0qVar;
        }
        t8e t8eVar = new t8e(str);
        int iC = 0;
        if (t8eVar.b(0) == '-') {
            t8eVar.f();
        }
        int iC2 = t8eVar.c("Invalid year in date string", 9999);
        if (t8eVar.d() && t8eVar.a() != '-') {
            throw new XMPException("Invalid date string, after year", 5);
        }
        if (t8eVar.b(0) == '-') {
            iC2 = -iC2;
        }
        h0qVar.F(iC2);
        if (t8eVar.d()) {
            t8eVar.f();
            int iC3 = t8eVar.c("Invalid month in date string", 12);
            if (t8eVar.d() && t8eVar.a() != '-') {
                throw new XMPException("Invalid date string, after month", 5);
            }
            h0qVar.A(iC3);
            if (t8eVar.d()) {
                t8eVar.f();
                int iC4 = t8eVar.c("Invalid day in date string", 31);
                if (t8eVar.d() && t8eVar.a() != 'T') {
                    throw new XMPException("Invalid date string, after day", 5);
                }
                h0qVar.x(iC4);
                if (t8eVar.d()) {
                    t8eVar.f();
                    h0qVar.D(t8eVar.c("Invalid hour in date string", 23));
                    if (t8eVar.d()) {
                        if (t8eVar.a() == ':') {
                            t8eVar.f();
                            int iC5 = t8eVar.c("Invalid minute in date string", 59);
                            if (t8eVar.d() && t8eVar.a() != ':' && t8eVar.a() != 'Z' && t8eVar.a() != '+' && t8eVar.a() != '-') {
                                throw new XMPException("Invalid date string, after minute", 5);
                            }
                            h0qVar.E(iC5);
                        }
                        if (t8eVar.d()) {
                            if (t8eVar.d() && t8eVar.a() == ':') {
                                t8eVar.f();
                                int iC6 = t8eVar.c("Invalid whole seconds in date string", 59);
                                if (t8eVar.d() && t8eVar.a() != '.' && t8eVar.a() != 'Z' && t8eVar.a() != '+' && t8eVar.a() != '-') {
                                    throw new XMPException("Invalid date string, after whole seconds", 5);
                                }
                                h0qVar.G(iC6);
                                if (t8eVar.a() == '.') {
                                    t8eVar.f();
                                    int iE = t8eVar.e();
                                    int iC7 = t8eVar.c("Invalid fractional seconds in date string", Year.MAX_VALUE);
                                    if (t8eVar.d() && t8eVar.a() != 'Z' && t8eVar.a() != '+' && t8eVar.a() != '-') {
                                        throw new XMPException("Invalid date string, after fractional second", 5);
                                    }
                                    int iE2 = t8eVar.e() - iE;
                                    while (iE2 > 9) {
                                        iC7 /= 10;
                                        iE2--;
                                    }
                                    while (iE2 < 9) {
                                        iC7 *= 10;
                                        iE2++;
                                    }
                                    h0qVar.z(iC7);
                                }
                            } else if (t8eVar.a() != 'Z' && t8eVar.a() != '+' && t8eVar.a() != '-') {
                                throw new XMPException("Invalid date string, after time", 5);
                            }
                            if (t8eVar.d()) {
                                if (t8eVar.a() == 'Z') {
                                    t8eVar.f();
                                } else {
                                    if (t8eVar.d()) {
                                        if (t8eVar.a() == '+') {
                                            i = 1;
                                        } else {
                                            if (t8eVar.a() != '-') {
                                                throw new XMPException("Time zone must begin with 'Z', '+', or '-'", 5);
                                            }
                                            i = -1;
                                        }
                                        t8eVar.f();
                                        int iC8 = t8eVar.c("Invalid time zone hour in date string", 23);
                                        if (t8eVar.d()) {
                                            if (t8eVar.a() != ':') {
                                                throw new XMPException("Invalid date string, after time zone hour", 5);
                                            }
                                            t8eVar.f();
                                            iC = t8eVar.c("Invalid time zone minute in date string", 59);
                                        }
                                        int i4 = i;
                                        i2 = iC;
                                        iC = iC8;
                                        i3 = i4;
                                    }
                                    h0qVar.setTimeZone(new SimpleTimeZone(((iC * 3600000) + (i2 * 60000)) * i3, ""));
                                    if (t8eVar.d()) {
                                        throw new XMPException("Invalid date string, extra chars at end", 5);
                                    }
                                }
                                i2 = 0;
                                i3 = 0;
                                h0qVar.setTimeZone(new SimpleTimeZone(((iC * 3600000) + (i2 * 60000)) * i3, ""));
                                if (t8eVar.d()) {
                                }
                            }
                        }
                    }
                }
            }
        }
        return h0qVar;
    }

    public static String c(h0q h0qVar) {
        StringBuffer stringBuffer = new StringBuffer();
        if (h0qVar.t()) {
            DecimalFormat decimalFormat = new DecimalFormat("0000", new DecimalFormatSymbols(Locale.ENGLISH));
            stringBuffer.append(decimalFormat.format(h0qVar.getYear()));
            if (h0qVar.getMonth() == 0) {
                return stringBuffer.toString();
            }
            decimalFormat.applyPattern("'-'00");
            stringBuffer.append(decimalFormat.format(h0qVar.getMonth()));
            if (h0qVar.getDay() == 0) {
                return stringBuffer.toString();
            }
            stringBuffer.append(decimalFormat.format(h0qVar.getDay()));
            if (h0qVar.s()) {
                stringBuffer.append('T');
                decimalFormat.applyPattern("00");
                stringBuffer.append(decimalFormat.format(h0qVar.getHour()));
                stringBuffer.append(AbstractJsonLexerKt.COLON);
                stringBuffer.append(decimalFormat.format(h0qVar.getMinute()));
                if (h0qVar.getSecond() != 0 || h0qVar.v() != 0) {
                    decimalFormat.applyPattern(":00.#########");
                    stringBuffer.append(decimalFormat.format(h0qVar.getSecond() + (h0qVar.v() / 1.0E9d)));
                }
                if (h0qVar.w()) {
                    int offset = h0qVar.getTimeZone().getOffset(h0qVar.y().getTimeInMillis());
                    if (offset == 0) {
                        stringBuffer.append('Z');
                    } else {
                        int i = offset / 3600000;
                        int iAbs = Math.abs((offset % 3600000) / 60000);
                        decimalFormat.applyPattern("+00;-00");
                        stringBuffer.append(decimalFormat.format(i));
                        decimalFormat.applyPattern(":00");
                        stringBuffer.append(decimalFormat.format(iAbs));
                    }
                }
            }
        }
        return stringBuffer.toString();
    }
}
