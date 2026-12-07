package org.threeten.bp.format;

import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.band.cities.CityBean;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.a2q;
import com.oplus.aiunit.vision.b5n;
import com.oplus.aiunit.vision.f55;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.g5n;
import com.oplus.aiunit.vision.h5n;
import com.oplus.aiunit.vision.oha;
import com.oplus.aiunit.vision.z75;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.Instant;
import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalDateTime;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;
import org.threeten.bp.format.c;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.IsoFields;
import org.threeten.bp.temporal.ValueRange;

/* loaded from: classes6.dex */
public final class DateTimeFormatterBuilder {
    public static final h5n<ZoneId> h = new a();
    public static final Map<Character, f5n> i;
    public static final Comparator<String> j;
    public DateTimeFormatterBuilder a;
    public final DateTimeFormatterBuilder b;
    public final List<h> c;
    public final boolean d;
    public int e;
    public char f;
    public int g;

    public enum SettingsParser implements h {
        SENSITIVE,
        INSENSITIVE,
        STRICT,
        LENIENT;

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                aVar.n(true);
                return i;
            }
            if (iOrdinal == 1) {
                aVar.n(false);
                return i;
            }
            if (iOrdinal == 2) {
                aVar.s(true);
                return i;
            }
            if (iOrdinal != 3) {
                return i;
            }
            aVar.s(false);
            return i;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            return true;
        }

        @Override // java.lang.Enum
        public String toString() {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                return "ParseCaseSensitive(true)";
            }
            if (iOrdinal == 1) {
                return "ParseCaseSensitive(false)";
            }
            if (iOrdinal == 2) {
                return "ParseStrict(true)";
            }
            if (iOrdinal == 3) {
                return "ParseStrict(false)";
            }
            throw new IllegalStateException("Unreachable");
        }
    }

    public class a implements h5n<ZoneId> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZoneId a(b5n b5nVar) {
            ZoneId zoneId = (ZoneId) b5nVar.query(g5n.g());
            if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                return null;
            }
            return zoneId;
        }
    }

    public class b extends org.threeten.bp.format.b {
        public final /* synthetic */ c.b b;

        public b(c.b bVar) {
            this.b = bVar;
        }

        @Override // org.threeten.bp.format.b
        public String c(f5n f5nVar, long j, TextStyle textStyle, Locale locale) {
            return this.b.a(j, textStyle);
        }

        @Override // org.threeten.bp.format.b
        public Iterator<Map.Entry<String, Long>> d(f5n f5nVar, TextStyle textStyle, Locale locale) {
            return this.b.b(textStyle);
        }
    }

    public class c implements Comparator<String> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str.length() == str2.length() ? str.compareTo(str2) : str.length() - str2.length();
        }
    }

    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SignStyle.values().length];
            a = iArr;
            try {
                iArr[SignStyle.EXCEEDS_PAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SignStyle.ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SignStyle.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SignStyle.NOT_NEGATIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class e implements h {
        public final char i;

        public e(char c) {
            this.i = c;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            if (i == charSequence.length()) {
                return ~i;
            }
            return !aVar.c(this.i, charSequence.charAt(i)) ? ~i : i + 1;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            sb.append(this.i);
            return true;
        }

        public String toString() {
            if (this.i == '\'') {
                return "''";
            }
            return "'" + this.i + "'";
        }
    }

    public static final class f implements h {
        public final TextStyle i;

        public f(TextStyle textStyle) {
            this.i = textStyle;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            org.threeten.bp.format.a aVar2;
            CharSequence charSequence2;
            int i2;
            if (i < 0 || i > charSequence.length()) {
                throw new IndexOutOfBoundsException();
            }
            org.threeten.bp.chrono.b bVar = null;
            int i3 = -1;
            for (org.threeten.bp.chrono.b bVar2 : org.threeten.bp.chrono.b.getAvailableChronologies()) {
                String id = bVar2.getId();
                int length = id.length();
                if (length > i3) {
                    aVar2 = aVar;
                    charSequence2 = charSequence;
                    i2 = i;
                    if (aVar2.u(charSequence2, i2, id, 0, length)) {
                        bVar = bVar2;
                        i3 = length;
                    }
                } else {
                    aVar2 = aVar;
                    charSequence2 = charSequence;
                    i2 = i;
                }
                aVar = aVar2;
                charSequence = charSequence2;
                i = i2;
            }
            org.threeten.bp.format.a aVar3 = aVar;
            int i4 = i;
            if (bVar == null) {
                return ~i4;
            }
            aVar3.p(bVar);
            return i4 + i3;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            org.threeten.bp.chrono.b bVar = (org.threeten.bp.chrono.b) f55Var.g(g5n.a());
            if (bVar == null) {
                return false;
            }
            if (this.i == null) {
                sb.append(bVar.getId());
                return true;
            }
            try {
                sb.append(ResourceBundle.getBundle("org.threeten.bp.format.ChronologyText", f55Var.c(), DateTimeFormatterBuilder.class.getClassLoader()).getString(bVar.getId()));
                return true;
            } catch (MissingResourceException unused) {
                sb.append(bVar.getId());
                return true;
            }
        }
    }

    public static final class g implements h {
        public final h[] i;
        public final boolean j;

        public g(List<h> list, boolean z) {
            this((h[]) list.toArray(new h[list.size()]), z);
        }

        public g a(boolean z) {
            return z == this.j ? this : new g(this.i, z);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            if (!this.j) {
                for (h hVar : this.i) {
                    i = hVar.parse(aVar, charSequence, i);
                    if (i < 0) {
                        return i;
                    }
                }
                return i;
            }
            aVar.t();
            int i2 = i;
            for (h hVar2 : this.i) {
                i2 = hVar2.parse(aVar, charSequence, i2);
                if (i2 < 0) {
                    aVar.g(false);
                    return i;
                }
            }
            aVar.g(true);
            return i2;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            int length = sb.length();
            if (this.j) {
                f55Var.h();
            }
            try {
                for (h hVar : this.i) {
                    if (!hVar.print(f55Var, sb)) {
                        sb.setLength(length);
                        return true;
                    }
                }
                if (this.j) {
                    f55Var.b();
                }
                return true;
            } finally {
                if (this.j) {
                    f55Var.b();
                }
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.i != null) {
                sb.append(this.j ? "[" : "(");
                for (h hVar : this.i) {
                    sb.append(hVar);
                }
                sb.append(this.j ? "]" : ")");
            }
            return sb.toString();
        }

        public g(h[] hVarArr, boolean z) {
            this.i = hVarArr;
            this.j = z;
        }
    }

    public interface h {
        int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i);

        boolean print(f55 f55Var, StringBuilder sb);
    }

    public static final class i implements h {
        public final f5n i;
        public final int j;
        public final int k;
        public final boolean l;

        public i(f5n f5nVar, int i, int i2, boolean z) {
            oha.i(f5nVar, DataCollection.FIELD);
            if (!f5nVar.range().isFixed()) {
                throw new IllegalArgumentException("Field must have a fixed set of values: " + f5nVar);
            }
            if (i < 0 || i > 9) {
                throw new IllegalArgumentException("Minimum width must be from 0 to 9 inclusive but was " + i);
            }
            if (i2 < 1 || i2 > 9) {
                throw new IllegalArgumentException("Maximum width must be from 1 to 9 inclusive but was " + i2);
            }
            if (i2 >= i) {
                this.i = f5nVar;
                this.j = i;
                this.k = i2;
                this.l = z;
                return;
            }
            throw new IllegalArgumentException("Maximum width must exceed or equal the minimum width but " + i2 + " < " + i);
        }

        public final long a(BigDecimal bigDecimal) {
            ValueRange valueRangeRange = this.i.range();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(valueRangeRange.getMinimum());
            return bigDecimal.multiply(BigDecimal.valueOf(valueRangeRange.getMaximum()).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).longValueExact();
        }

        public final BigDecimal b(long j) {
            ValueRange valueRangeRange = this.i.range();
            valueRangeRange.checkValidValue(j, this.i);
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(valueRangeRange.getMinimum());
            BigDecimal bigDecimalDivide = BigDecimal.valueOf(j).subtract(bigDecimalValueOf).divide(BigDecimal.valueOf(valueRangeRange.getMaximum()).subtract(bigDecimalValueOf).add(BigDecimal.ONE), 9, RoundingMode.FLOOR);
            BigDecimal bigDecimal = BigDecimal.ZERO;
            return bigDecimalDivide.compareTo(bigDecimal) == 0 ? bigDecimal : bigDecimalDivide.stripTrailingZeros();
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            int i2 = 0;
            int i3 = aVar.m() ? this.j : 0;
            int i4 = aVar.m() ? this.k : 9;
            int length = charSequence.length();
            if (i != length) {
                if (this.l) {
                    if (charSequence.charAt(i) == aVar.k().c()) {
                        i++;
                    } else if (i3 > 0) {
                        return ~i;
                    }
                }
                int i5 = i;
                int i6 = i3 + i5;
                if (i6 > length) {
                    return ~i5;
                }
                int iMin = Math.min(i4 + i5, length);
                int i7 = i5;
                while (true) {
                    if (i7 >= iMin) {
                        break;
                    }
                    int i8 = i7 + 1;
                    int iB = aVar.k().b(charSequence.charAt(i7));
                    if (iB >= 0) {
                        i2 = (i2 * 10) + iB;
                        i7 = i8;
                    } else if (i8 < i6) {
                        return ~i5;
                    }
                }
                return aVar.q(this.i, a(new BigDecimal(i2).movePointLeft(i7 - i5)), i5, i7);
            }
            if (i3 > 0) {
                return ~i;
            }
            return i;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            Long lF = f55Var.f(this.i);
            if (lF == null) {
                return false;
            }
            z75 z75VarD = f55Var.d();
            BigDecimal bigDecimalB = b(lF.longValue());
            if (bigDecimalB.scale() != 0) {
                String strA = z75VarD.a(bigDecimalB.setScale(Math.min(Math.max(bigDecimalB.scale(), this.j), this.k), RoundingMode.FLOOR).toPlainString().substring(2));
                if (this.l) {
                    sb.append(z75VarD.c());
                }
                sb.append(strA);
                return true;
            }
            if (this.j <= 0) {
                return true;
            }
            if (this.l) {
                sb.append(z75VarD.c());
            }
            for (int i = 0; i < this.j; i++) {
                sb.append(z75VarD.f());
            }
            return true;
        }

        public String toString() {
            return "Fraction(" + this.i + Consistents.CONTACT_DOS + this.j + Consistents.CONTACT_DOS + this.k + (this.l ? ",DecimalPoint" : "") + ")";
        }
    }

    public static final class j implements h {
        public final int i;

        public j(int i) {
            this.i = i;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            int i2;
            int i3;
            org.threeten.bp.format.a aVarE = aVar.e();
            int i4 = this.i;
            int i5 = 0;
            int i6 = i4 < 0 ? 0 : i4;
            if (i4 < 0) {
                i4 = 9;
            }
            DateTimeFormatterBuilder dateTimeFormatterBuilderF = new DateTimeFormatterBuilder().a(DateTimeFormatter.h).f('T');
            ChronoField chronoField = ChronoField.HOUR_OF_DAY;
            DateTimeFormatterBuilder dateTimeFormatterBuilderF2 = dateTimeFormatterBuilderF.l(chronoField, 2).f(AbstractJsonLexerKt.COLON);
            ChronoField chronoField2 = ChronoField.MINUTE_OF_HOUR;
            DateTimeFormatterBuilder dateTimeFormatterBuilderF3 = dateTimeFormatterBuilderF2.l(chronoField2, 2).f(AbstractJsonLexerKt.COLON);
            ChronoField chronoField3 = ChronoField.SECOND_OF_MINUTE;
            DateTimeFormatterBuilder dateTimeFormatterBuilderL = dateTimeFormatterBuilderF3.l(chronoField3, 2);
            ChronoField chronoField4 = ChronoField.NANO_OF_SECOND;
            int i7 = dateTimeFormatterBuilderL.c(chronoField4, i6, i4, true).f('Z').v().o(false).parse(aVarE, charSequence, i);
            if (i7 < 0) {
                return i7;
            }
            long jLongValue = aVarE.j(ChronoField.YEAR).longValue();
            int iIntValue = aVarE.j(ChronoField.MONTH_OF_YEAR).intValue();
            int iIntValue2 = aVarE.j(ChronoField.DAY_OF_MONTH).intValue();
            int iIntValue3 = aVarE.j(chronoField).intValue();
            int iIntValue4 = aVarE.j(chronoField2).intValue();
            Long lJ = aVarE.j(chronoField3);
            Long lJ2 = aVarE.j(chronoField4);
            int iIntValue5 = lJ != null ? lJ.intValue() : 0;
            int iIntValue6 = lJ2 != null ? lJ2.intValue() : 0;
            int i8 = ((int) jLongValue) % 10000;
            if (iIntValue3 == 24 && iIntValue4 == 0 && iIntValue5 == 0 && iIntValue6 == 0) {
                i2 = 0;
                i3 = iIntValue5;
                i5 = 1;
            } else if (iIntValue3 == 23 && iIntValue4 == 59 && iIntValue5 == 60) {
                aVar.r();
                i3 = 59;
                i2 = iIntValue3;
            } else {
                i2 = iIntValue3;
                i3 = iIntValue5;
            }
            try {
                return aVar.q(chronoField4, iIntValue6, i, aVar.q(ChronoField.INSTANT_SECONDS, oha.n(jLongValue / 10000, 315569520000L) + LocalDateTime.of(i8, iIntValue, iIntValue2, i2, iIntValue4, i3, 0).plusDays(i5).toEpochSecond(ZoneOffset.UTC), i, i7));
            } catch (RuntimeException unused) {
                return ~i;
            }
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            Long lF = f55Var.f(ChronoField.INSTANT_SECONDS);
            b5n b5nVarE = f55Var.e();
            ChronoField chronoField = ChronoField.NANO_OF_SECOND;
            Long lValueOf = b5nVarE.isSupported(chronoField) ? Long.valueOf(f55Var.e().getLong(chronoField)) : 0L;
            int i = 0;
            if (lF == null) {
                return false;
            }
            long jLongValue = lF.longValue();
            int iCheckValidIntValue = chronoField.checkValidIntValue(lValueOf.longValue());
            if (jLongValue >= -62167219200L) {
                long j = jLongValue - 253402300800L;
                long jE = oha.e(j, 315569520000L) + 1;
                LocalDateTime localDateTimeOfEpochSecond = LocalDateTime.ofEpochSecond(oha.h(j, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
                if (jE > 0) {
                    sb.append('+');
                    sb.append(jE);
                }
                sb.append(localDateTimeOfEpochSecond);
                if (localDateTimeOfEpochSecond.getSecond() == 0) {
                    sb.append(":00");
                }
            } else {
                long j2 = jLongValue + 62167219200L;
                long j3 = j2 / 315569520000L;
                long j4 = j2 % 315569520000L;
                LocalDateTime localDateTimeOfEpochSecond2 = LocalDateTime.ofEpochSecond(j4 - 62167219200L, 0, ZoneOffset.UTC);
                int length = sb.length();
                sb.append(localDateTimeOfEpochSecond2);
                if (localDateTimeOfEpochSecond2.getSecond() == 0) {
                    sb.append(":00");
                }
                if (j3 < 0) {
                    if (localDateTimeOfEpochSecond2.getYear() == -10000) {
                        sb.replace(length, length + 2, Long.toString(j3 - 1));
                    } else if (j4 == 0) {
                        sb.insert(length, j3);
                    } else {
                        sb.insert(length + 1, Math.abs(j3));
                    }
                }
            }
            int i2 = this.i;
            if (i2 == -2) {
                if (iCheckValidIntValue != 0) {
                    sb.append('.');
                    if (iCheckValidIntValue % 1000000 == 0) {
                        sb.append(Integer.toString((iCheckValidIntValue / 1000000) + 1000).substring(1));
                    } else if (iCheckValidIntValue % 1000 == 0) {
                        sb.append(Integer.toString((iCheckValidIntValue / 1000) + 1000000).substring(1));
                    } else {
                        sb.append(Integer.toString(iCheckValidIntValue + 1000000000).substring(1));
                    }
                }
            } else if (i2 > 0 || (i2 == -1 && iCheckValidIntValue > 0)) {
                sb.append('.');
                int i3 = 100000000;
                while (true) {
                    int i4 = this.i;
                    if ((i4 != -1 || iCheckValidIntValue <= 0) && i >= i4) {
                        break;
                    }
                    int i5 = iCheckValidIntValue / i3;
                    sb.append((char) (i5 + 48));
                    iCheckValidIntValue -= i5 * i3;
                    i3 /= 10;
                    i++;
                }
            }
            sb.append('Z');
            return true;
        }

        public String toString() {
            return "Instant()";
        }
    }

    public static class k implements h {
        public static final int[] n = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
        public final f5n i;
        public final int j;
        public final int k;
        public final SignStyle l;
        public final int m;

        public /* synthetic */ k(f5n f5nVar, int i, int i2, SignStyle signStyle, int i3, a aVar) {
            this(f5nVar, i, i2, signStyle, i3);
        }

        public long a(f55 f55Var, long j) {
            return j;
        }

        public boolean b(org.threeten.bp.format.a aVar) {
            int i = this.m;
            if (i != -1) {
                return i > 0 && this.j == this.k && this.l == SignStyle.NOT_NEGATIVE;
            }
            return true;
        }

        public int c(org.threeten.bp.format.a aVar, long j, int i, int i2) {
            return aVar.q(this.i, j, i, i2);
        }

        public k d() {
            return this.m == -1 ? this : new k(this.i, this.j, this.k, this.l, -1);
        }

        public k e(int i) {
            return new k(this.i, this.j, this.k, this.l, this.m + i);
        }

        /* JADX WARN: Code restructure failed: missing block: B:101:0x014f, code lost:
        
            if (r1 > r22.j) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x0154, code lost:
        
            return ~(r4 - 1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x0157, code lost:
        
            if (r1 <= r22.j) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:107:0x015a, code lost:
        
            return ~r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:108:0x015b, code lost:
        
            if (r13 == null) goto L114;
         */
        /* JADX WARN: Code restructure failed: missing block: B:110:0x0163, code lost:
        
            if (r13.bitLength() <= 63) goto L112;
         */
        /* JADX WARN: Code restructure failed: missing block: B:111:0x0165, code lost:
        
            r13 = r13.divide(java.math.BigInteger.TEN);
            r5 = r5 - 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x0177, code lost:
        
            return c(r23, r13.longValue(), r4, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:115:0x017e, code lost:
        
            return c(r23, r2, r4, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x0108, code lost:
        
            r5 = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0111, code lost:
        
            if (r1 == false) goto L94;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0113, code lost:
        
            if (r13 == null) goto L87;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x011b, code lost:
        
            if (r13.equals(java.math.BigInteger.ZERO) == false) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x0121, code lost:
        
            if (r23.m() == false) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0126, code lost:
        
            return ~(r4 - 1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x0127, code lost:
        
            r13 = r13.negate();
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x012b, code lost:
        
            r2 = r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x012f, code lost:
        
            if (r14 != r18) goto L93;
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x0135, code lost:
        
            if (r23.m() == false) goto L93;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x013a, code lost:
        
            return ~(r4 - 1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x013b, code lost:
        
            r14 = -r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:95:0x0141, code lost:
        
            if (r22.l != org.threeten.bp.format.SignStyle.EXCEEDS_PAD) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:97:0x0147, code lost:
        
            if (r23.m() == false) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x0149, code lost:
        
            r1 = r5 - r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x014b, code lost:
        
            if (r3 == false) goto L104;
         */
        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            int i2;
            boolean z;
            boolean z2;
            long j;
            long j2;
            boolean z3;
            int length = charSequence.length();
            if (i != length) {
                char cCharAt = charSequence.charAt(i);
                int i3 = 0;
                boolean z4 = true;
                if (cCharAt == aVar.k().e()) {
                    if (!this.l.parse(true, aVar.m(), this.j == this.k)) {
                        return ~i;
                    }
                    i2 = i + 1;
                    z = false;
                    z2 = true;
                } else if (cCharAt == aVar.k().d()) {
                    if (!this.l.parse(false, aVar.m(), this.j == this.k)) {
                        return ~i;
                    }
                    i2 = i + 1;
                    z2 = false;
                    z = true;
                } else {
                    if (this.l == SignStyle.ALWAYS && aVar.m()) {
                        return ~i;
                    }
                    i2 = i;
                    z = false;
                    z2 = false;
                }
                int i4 = (aVar.m() || b(aVar)) ? this.j : 1;
                int i5 = i2 + i4;
                if (i5 <= length) {
                    int iMax = ((aVar.m() || b(aVar)) ? this.k : 9) + Math.max(this.m, 0);
                    while (true) {
                        BigInteger bigIntegerDivide = null;
                        if (i3 >= 2) {
                            j = 0;
                            int i6 = i2;
                            j2 = 0;
                            break;
                        }
                        int iMin = Math.min(iMax + i2, length);
                        int i7 = i2;
                        j2 = 0;
                        while (true) {
                            if (i7 >= iMin) {
                                z3 = z4;
                                j = 0;
                                break;
                            }
                            int i8 = i7 + 1;
                            z3 = z4;
                            j = 0;
                            int iB = aVar.k().b(charSequence.charAt(i7));
                            if (iB >= 0) {
                                if (i8 - i2 > 18) {
                                    if (bigIntegerDivide == null) {
                                        bigIntegerDivide = BigInteger.valueOf(j2);
                                    }
                                    bigIntegerDivide = bigIntegerDivide.multiply(BigInteger.TEN).add(BigInteger.valueOf(iB));
                                } else {
                                    j2 = (j2 * 10) + iB;
                                }
                                i7 = i8;
                                z4 = z3;
                            } else if (i7 < i5) {
                                return ~i2;
                            }
                        }
                        int i9 = this.m;
                        if (i9 <= 0 || i3 != 0) {
                            break;
                        }
                        iMax = Math.max(i4, (i7 - i2) - i9);
                        i3++;
                        z4 = z3;
                    }
                } else {
                    return ~i2;
                }
            } else {
                return ~i;
            }
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            Long lF = f55Var.f(this.i);
            if (lF == null) {
                return false;
            }
            long jA = a(f55Var, lF.longValue());
            z75 z75VarD = f55Var.d();
            String string = jA == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jA));
            if (string.length() > this.k) {
                throw new DateTimeException("Field " + this.i + " cannot be printed as the value " + jA + " exceeds the maximum print width of " + this.k);
            }
            String strA = z75VarD.a(string);
            if (jA >= 0) {
                int i = d.a[this.l.ordinal()];
                if (i == 1) {
                    if (this.j < 19 && jA >= n[r4]) {
                        sb.append(z75VarD.e());
                    }
                } else if (i == 2) {
                    sb.append(z75VarD.e());
                }
            } else {
                int i2 = d.a[this.l.ordinal()];
                if (i2 == 1 || i2 == 2 || i2 == 3) {
                    sb.append(z75VarD.d());
                } else if (i2 == 4) {
                    throw new DateTimeException("Field " + this.i + " cannot be printed as the value " + jA + " cannot be negative according to the SignStyle");
                }
            }
            for (int i3 = 0; i3 < this.j - strA.length(); i3++) {
                sb.append(z75VarD.f());
            }
            sb.append(strA);
            return true;
        }

        public String toString() {
            int i = this.j;
            if (i == 1 && this.k == 19 && this.l == SignStyle.NORMAL) {
                return "Value(" + this.i + ")";
            }
            if (i == this.k && this.l == SignStyle.NOT_NEGATIVE) {
                return "Value(" + this.i + Consistents.CONTACT_DOS + this.j + ")";
            }
            return "Value(" + this.i + Consistents.CONTACT_DOS + this.j + Consistents.CONTACT_DOS + this.k + Consistents.CONTACT_DOS + this.l + ")";
        }

        public k(f5n f5nVar, int i, int i2, SignStyle signStyle) {
            this.i = f5nVar;
            this.j = i;
            this.k = i2;
            this.l = signStyle;
            this.m = 0;
        }

        public k(f5n f5nVar, int i, int i2, SignStyle signStyle, int i3) {
            this.i = f5nVar;
            this.j = i;
            this.k = i2;
            this.l = signStyle;
            this.m = i3;
        }
    }

    public static final class l implements h {
        public static final String[] k = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS"};
        public static final l l = new l("Z", "+HH:MM:ss");
        public final String i;
        public final int j;

        public l(String str, String str2) {
            oha.i(str, "noOffsetText");
            oha.i(str2, "pattern");
            this.i = str;
            this.j = a(str2);
        }

        public final int a(String str) {
            int i = 0;
            while (true) {
                String[] strArr = k;
                if (i >= strArr.length) {
                    throw new IllegalArgumentException("Invalid zone offset pattern: " + str);
                }
                if (strArr[i].equals(str)) {
                    return i;
                }
                i++;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean b(int[] iArr, int i, CharSequence charSequence, boolean z) {
            int i2;
            int i3 = this.j;
            if ((i3 + 3) / 2 < i) {
                return false;
            }
            int i4 = iArr[0];
            if (i3 % 2 == 0 && i > 1) {
                int i5 = i4 + 1;
                if (i5 <= charSequence.length() && charSequence.charAt(i4) == ':') {
                    i4 = i5;
                    if (i4 + 2 <= charSequence.length()) {
                    }
                }
            } else if (i4 + 2 <= charSequence.length()) {
                int i6 = i4 + 1;
                char cCharAt = charSequence.charAt(i4);
                int i7 = i4 + 2;
                char cCharAt2 = charSequence.charAt(i6);
                if (cCharAt >= '0' && cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9' && (i2 = ((cCharAt - '0') * 10) + (cCharAt2 - '0')) >= 0 && i2 <= 59) {
                    iArr[i] = i2;
                    iArr[0] = i7;
                    return false;
                }
            }
            return z;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            int length = charSequence.length();
            int length2 = this.i.length();
            if (length2 == 0) {
                if (i == length) {
                    return aVar.q(ChronoField.OFFSET_SECONDS, 0L, i, i);
                }
            } else {
                if (i == length) {
                    return ~i;
                }
                if (aVar.u(charSequence, i, this.i, 0, length2)) {
                    return aVar.q(ChronoField.OFFSET_SECONDS, 0L, i, i + length2);
                }
            }
            char cCharAt = charSequence.charAt(i);
            if (cCharAt == '+' || cCharAt == '-') {
                int i2 = cCharAt == '-' ? -1 : 1;
                int[] iArr = new int[4];
                iArr[0] = i + 1;
                if (!b(iArr, 1, charSequence, true)) {
                    if (!b(iArr, 2, charSequence, this.j >= 3) && !b(iArr, 3, charSequence, false)) {
                        return aVar.q(ChronoField.OFFSET_SECONDS, i2 * ((iArr[1] * 3600) + (iArr[2] * 60) + iArr[3]), i, iArr[0]);
                    }
                }
            }
            return length2 == 0 ? aVar.q(ChronoField.OFFSET_SECONDS, 0L, i, i + length2) : ~i;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            Long lF = f55Var.f(ChronoField.OFFSET_SECONDS);
            if (lF == null) {
                return false;
            }
            int iQ = oha.q(lF.longValue());
            if (iQ == 0) {
                sb.append(this.i);
            } else {
                int iAbs = Math.abs((iQ / 3600) % 100);
                int iAbs2 = Math.abs((iQ / 60) % 60);
                int iAbs3 = Math.abs(iQ % 60);
                int length = sb.length();
                sb.append(iQ < 0 ? "-" : "+");
                sb.append((char) ((iAbs / 10) + 48));
                sb.append((char) ((iAbs % 10) + 48));
                int i = this.j;
                if (i >= 3 || (i >= 1 && iAbs2 > 0)) {
                    sb.append(i % 2 == 0 ? ":" : "");
                    sb.append((char) ((iAbs2 / 10) + 48));
                    sb.append((char) ((iAbs2 % 10) + 48));
                    iAbs += iAbs2;
                    int i2 = this.j;
                    if (i2 >= 7 || (i2 >= 5 && iAbs3 > 0)) {
                        sb.append(i2 % 2 == 0 ? ":" : "");
                        sb.append((char) ((iAbs3 / 10) + 48));
                        sb.append((char) ((iAbs3 % 10) + 48));
                        iAbs += iAbs3;
                    }
                }
                if (iAbs == 0) {
                    sb.setLength(length);
                    sb.append(this.i);
                }
            }
            return true;
        }

        public String toString() {
            return "Offset(" + k[this.j] + ",'" + this.i.replace("'", "''") + "')";
        }
    }

    public static final class m implements h {
        public final h i;
        public final int j;
        public final char k;

        public m(h hVar, int i, char c) {
            this.i = hVar;
            this.j = i;
            this.k = c;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            boolean zM = aVar.m();
            boolean zL = aVar.l();
            if (i > charSequence.length()) {
                throw new IndexOutOfBoundsException();
            }
            if (i == charSequence.length()) {
                return ~i;
            }
            int length = this.j + i;
            if (length > charSequence.length()) {
                if (zM) {
                    return ~i;
                }
                length = charSequence.length();
            }
            int i2 = i;
            while (i2 < length) {
                if (!zL) {
                    if (!aVar.c(charSequence.charAt(i2), this.k)) {
                        break;
                    }
                    i2++;
                } else {
                    if (charSequence.charAt(i2) != this.k) {
                        break;
                    }
                    i2++;
                }
            }
            int i3 = this.i.parse(aVar, charSequence.subSequence(0, length), i2);
            return (i3 == length || !zM) ? i3 : ~(i + i2);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            int length = sb.length();
            if (!this.i.print(f55Var, sb)) {
                return false;
            }
            int length2 = sb.length() - length;
            if (length2 <= this.j) {
                for (int i = 0; i < this.j - length2; i++) {
                    sb.insert(length, this.k);
                }
                return true;
            }
            throw new DateTimeException("Cannot print as output of " + length2 + " characters exceeds pad width of " + this.j);
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("Pad(");
            sb.append(this.i);
            sb.append(Consistents.CONTACT_DOS);
            sb.append(this.j);
            if (this.k == ' ') {
                str = ")";
            } else {
                str = ",'" + this.k + "')";
            }
            sb.append(str);
            return sb.toString();
        }
    }

    public static final class n extends k {
        public static final LocalDate q = LocalDate.of(2000, 1, 1);
        public final int o;
        public final org.threeten.bp.chrono.a p;

        public n(f5n f5nVar, int i, int i2, int i3, org.threeten.bp.chrono.a aVar, int i4) {
            super(f5nVar, i, i2, SignStyle.NOT_NEGATIVE, i4, null);
            this.o = i3;
            this.p = aVar;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.k
        public long a(f55 f55Var, long j) {
            long jAbs = Math.abs(j);
            int i = this.o;
            if (this.p != null) {
                i = org.threeten.bp.chrono.b.from(f55Var.e()).date(this.p).get(this.i);
            }
            if (j >= i) {
                int i2 = k.n[this.j];
                if (j < i + i2) {
                    return jAbs % i2;
                }
            }
            return jAbs % k.n[this.k];
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.k
        public boolean b(org.threeten.bp.format.a aVar) {
            if (aVar.m()) {
                return super.b(aVar);
            }
            return false;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.k
        public int c(org.threeten.bp.format.a aVar, long j, int i, int i2) {
            n nVar;
            org.threeten.bp.format.a aVar2;
            int i3 = this.o;
            if (this.p != null) {
                i3 = aVar.h().date(this.p).get(this.i);
                nVar = this;
                aVar2 = aVar;
                aVar2.b(nVar, j, i, i2);
            } else {
                nVar = this;
                aVar2 = aVar;
            }
            int i4 = i2 - i;
            int i5 = nVar.j;
            if (i4 == i5 && j >= 0) {
                long j2 = k.n[i5];
                long j3 = i3;
                long j4 = j3 - (j3 % j2);
                j = i3 > 0 ? j4 + j : j4 - j;
                if (j < j3) {
                    j += j2;
                }
            }
            return aVar2.q(nVar.i, j, i, i2);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.k
        public k d() {
            return this.m == -1 ? this : new n(this.i, this.j, this.k, this.o, this.p, -1);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.k
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public n e(int i) {
            return new n(this.i, this.j, this.k, this.o, this.p, this.m + i);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.k
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("ReducedValue(");
            sb.append(this.i);
            sb.append(Consistents.CONTACT_DOS);
            sb.append(this.j);
            sb.append(Consistents.CONTACT_DOS);
            sb.append(this.k);
            sb.append(Consistents.CONTACT_DOS);
            Object objValueOf = this.p;
            if (objValueOf == null) {
                objValueOf = Integer.valueOf(this.o);
            }
            sb.append(objValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    public static final class o implements h {
        public final String i;

        public o(String str) {
            this.i = str;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            if (i > charSequence.length() || i < 0) {
                throw new IndexOutOfBoundsException();
            }
            String str = this.i;
            return !aVar.u(charSequence, i, str, 0, str.length()) ? ~i : i + this.i.length();
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            sb.append(this.i);
            return true;
        }

        public String toString() {
            return "'" + this.i.replace("'", "''") + "'";
        }
    }

    public static final class p implements h {
        public final f5n i;
        public final TextStyle j;
        public final org.threeten.bp.format.b k;
        public volatile k l;

        public p(f5n f5nVar, TextStyle textStyle, org.threeten.bp.format.b bVar) {
            this.i = f5nVar;
            this.j = textStyle;
            this.k = bVar;
        }

        public final k a() {
            if (this.l == null) {
                this.l = new k(this.i, 1, 19, SignStyle.NORMAL);
            }
            return this.l;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            org.threeten.bp.format.a aVar2;
            CharSequence charSequence2;
            int i2;
            int length = charSequence.length();
            if (i < 0 || i > length) {
                throw new IndexOutOfBoundsException();
            }
            Iterator<Map.Entry<String, Long>> itD = this.k.d(this.i, aVar.m() ? this.j : null, aVar.i());
            if (itD != null) {
                while (itD.hasNext()) {
                    Map.Entry<String, Long> next = itD.next();
                    String key = next.getKey();
                    org.threeten.bp.format.a aVar3 = aVar;
                    CharSequence charSequence3 = charSequence;
                    int i3 = i;
                    if (aVar3.u(key, 0, charSequence3, i3, key.length())) {
                        return aVar3.q(this.i, next.getValue().longValue(), i3, i3 + key.length());
                    }
                    aVar = aVar3;
                    charSequence = charSequence3;
                    i = i3;
                }
                aVar2 = aVar;
                charSequence2 = charSequence;
                i2 = i;
                if (aVar2.m()) {
                    return ~i2;
                }
            } else {
                aVar2 = aVar;
                charSequence2 = charSequence;
                i2 = i;
            }
            return a().parse(aVar2, charSequence2, i2);
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            Long lF = f55Var.f(this.i);
            if (lF == null) {
                return false;
            }
            String strC = this.k.c(this.i, lF.longValue(), this.j, f55Var.c());
            if (strC == null) {
                return a().print(f55Var, sb);
            }
            sb.append(strC);
            return true;
        }

        public String toString() {
            if (this.j == TextStyle.FULL) {
                return "Text(" + this.i + ")";
            }
            return "Text(" + this.i + Consistents.CONTACT_DOS + this.j + ")";
        }
    }

    public static final class q implements h {
        public static volatile Map.Entry<Integer, a> k;
        public final h5n<ZoneId> i;
        public final String j;

        public static final class a {
            public final int a;
            public final Map<CharSequence, a> b;
            public final Map<String, a> c;

            public /* synthetic */ a(int i, a aVar) {
                this(i);
            }

            public final void c(String str) {
                int length = str.length();
                int i = this.a;
                if (length == i) {
                    this.b.put(str, null);
                    this.c.put(str.toLowerCase(Locale.ENGLISH), null);
                } else if (length > i) {
                    String strSubstring = str.substring(0, i);
                    a aVar = this.b.get(strSubstring);
                    if (aVar == null) {
                        aVar = new a(length);
                        this.b.put(strSubstring, aVar);
                        this.c.put(strSubstring.toLowerCase(Locale.ENGLISH), aVar);
                    }
                    aVar.c(str);
                }
            }

            public final a d(CharSequence charSequence, boolean z) {
                return z ? this.b.get(charSequence) : this.c.get(charSequence.toString().toLowerCase(Locale.ENGLISH));
            }

            public a(int i) {
                this.b = new HashMap();
                this.c = new HashMap();
                this.a = i;
            }
        }

        public q(h5n<ZoneId> h5nVar, String str) {
            this.i = h5nVar;
            this.j = str;
        }

        public static a c(Set<String> set) {
            ArrayList arrayList = new ArrayList(set);
            Collections.sort(arrayList, DateTimeFormatterBuilder.j);
            a aVar = new a(((String) arrayList.get(0)).length(), null);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                aVar.c((String) it.next());
            }
            return aVar;
        }

        public final ZoneId a(Set<String> set, String str, boolean z) {
            if (str == null) {
                return null;
            }
            if (z) {
                if (set.contains(str)) {
                    return ZoneId.of(str);
                }
                return null;
            }
            for (String str2 : set) {
                if (str2.equalsIgnoreCase(str)) {
                    return ZoneId.of(str2);
                }
            }
            return null;
        }

        public final int b(org.threeten.bp.format.a aVar, CharSequence charSequence, int i, int i2) {
            String upperCase = charSequence.subSequence(i, i2).toString().toUpperCase();
            org.threeten.bp.format.a aVarE = aVar.e();
            if (i2 < charSequence.length() && aVar.c(charSequence.charAt(i2), 'Z')) {
                aVar.o(ZoneId.ofOffset(upperCase, ZoneOffset.UTC));
                return i2;
            }
            int i3 = l.l.parse(aVarE, charSequence, i2);
            if (i3 < 0) {
                aVar.o(ZoneId.ofOffset(upperCase, ZoneOffset.UTC));
                return i2;
            }
            aVar.o(ZoneId.ofOffset(upperCase, ZoneOffset.ofTotalSeconds((int) aVarE.j(ChronoField.OFFSET_SECONDS).longValue())));
            return i3;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            int i2;
            int length = charSequence.length();
            if (i > length) {
                throw new IndexOutOfBoundsException();
            }
            if (i == length) {
                return ~i;
            }
            char cCharAt = charSequence.charAt(i);
            if (cCharAt == '+' || cCharAt == '-') {
                org.threeten.bp.format.a aVarE = aVar.e();
                int i3 = l.l.parse(aVarE, charSequence, i);
                if (i3 < 0) {
                    return i3;
                }
                aVar.o(ZoneOffset.ofTotalSeconds((int) aVarE.j(ChronoField.OFFSET_SECONDS).longValue()));
                return i3;
            }
            int i4 = i + 2;
            if (length >= i4) {
                char cCharAt2 = charSequence.charAt(i + 1);
                if (aVar.c(cCharAt, 'U') && aVar.c(cCharAt2, 'T')) {
                    int i5 = i + 3;
                    return (length < i5 || !aVar.c(charSequence.charAt(i4), 'C')) ? b(aVar, charSequence, i, i4) : b(aVar, charSequence, i, i5);
                }
                if (aVar.c(cCharAt, 'G') && length >= (i2 = i + 3) && aVar.c(cCharAt2, 'M') && aVar.c(charSequence.charAt(i4), 'T')) {
                    return b(aVar, charSequence, i, i2);
                }
            }
            Set<String> setA = a2q.a();
            int size = setA.size();
            Map.Entry<Integer, a> simpleImmutableEntry = k;
            if (simpleImmutableEntry == null || simpleImmutableEntry.getKey().intValue() != size) {
                synchronized (this) {
                    try {
                        simpleImmutableEntry = k;
                        if (simpleImmutableEntry == null || simpleImmutableEntry.getKey().intValue() != size) {
                            simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry<>(Integer.valueOf(size), c(setA));
                            k = simpleImmutableEntry;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            a value = simpleImmutableEntry.getValue();
            String str = null;
            String str2 = null;
            while (value != null) {
                int i6 = value.a + i;
                if (i6 > length) {
                    break;
                }
                String string = charSequence.subSequence(i, i6).toString();
                value = value.d(string, aVar.l());
                str2 = str;
                str = string;
            }
            ZoneId zoneIdA = a(setA, str, aVar.l());
            if (zoneIdA == null) {
                zoneIdA = a(setA, str2, aVar.l());
                if (zoneIdA == null) {
                    if (!aVar.c(cCharAt, 'Z')) {
                        return ~i;
                    }
                    aVar.o(ZoneOffset.UTC);
                    return i + 1;
                }
                str = str2;
            }
            aVar.o(zoneIdA);
            return i + str.length();
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            ZoneId zoneId = (ZoneId) f55Var.g(this.i);
            if (zoneId == null) {
                return false;
            }
            sb.append(zoneId.getId());
            return true;
        }

        public String toString() {
            return this.j;
        }
    }

    public static final class r implements h {
        public static final Comparator<String> j = new a();
        public final TextStyle i;

        public class a implements Comparator<String> {
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(String str, String str2) {
                int length = str2.length() - str.length();
                return length == 0 ? str.compareTo(str2) : length;
            }
        }

        public r(TextStyle textStyle) {
            this.i = (TextStyle) oha.i(textStyle, "textStyle");
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public int parse(org.threeten.bp.format.a aVar, CharSequence charSequence, int i) {
            TreeMap treeMap = new TreeMap(j);
            for (String str : ZoneId.getAvailableZoneIds()) {
                treeMap.put(str, str);
                TimeZone timeZone = TimeZone.getTimeZone(str);
                int i2 = this.i.asNormal() == TextStyle.FULL ? 1 : 0;
                String displayName = timeZone.getDisplayName(false, i2, aVar.i());
                if (str.startsWith("Etc/") || (!displayName.startsWith("GMT+") && !displayName.startsWith("GMT+"))) {
                    treeMap.put(displayName, str);
                }
                String displayName2 = timeZone.getDisplayName(true, i2, aVar.i());
                if (str.startsWith("Etc/") || (!displayName2.startsWith("GMT+") && !displayName2.startsWith("GMT+"))) {
                    treeMap.put(displayName2, str);
                }
            }
            for (Map.Entry entry : treeMap.entrySet()) {
                String str2 = (String) entry.getKey();
                org.threeten.bp.format.a aVar2 = aVar;
                CharSequence charSequence2 = charSequence;
                int i3 = i;
                if (aVar2.u(charSequence2, i3, str2, 0, str2.length())) {
                    aVar2.o(ZoneId.of((String) entry.getValue()));
                    return i3 + str2.length();
                }
                aVar = aVar2;
                charSequence = charSequence2;
                i = i3;
            }
            return ~i;
        }

        @Override // org.threeten.bp.format.DateTimeFormatterBuilder.h
        public boolean print(f55 f55Var, StringBuilder sb) {
            ZoneId zoneId = (ZoneId) f55Var.g(g5n.g());
            if (zoneId == null) {
                return false;
            }
            if (zoneId.normalized() instanceof ZoneOffset) {
                sb.append(zoneId.getId());
                return true;
            }
            b5n b5nVarE = f55Var.e();
            ChronoField chronoField = ChronoField.INSTANT_SECONDS;
            sb.append(TimeZone.getTimeZone(zoneId.getId()).getDisplayName(b5nVarE.isSupported(chronoField) ? zoneId.getRules().isDaylightSavings(Instant.ofEpochSecond(b5nVarE.getLong(chronoField))) : false, this.i.asNormal() == TextStyle.FULL ? 1 : 0, f55Var.c()));
            return true;
        }

        public String toString() {
            return "ZoneText(" + this.i + ")";
        }
    }

    static {
        HashMap map = new HashMap();
        i = map;
        map.put('G', ChronoField.ERA);
        map.put('y', ChronoField.YEAR_OF_ERA);
        map.put(Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC), ChronoField.YEAR);
        f5n f5nVar = IsoFields.b;
        map.put('Q', f5nVar);
        map.put('q', f5nVar);
        ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
        map.put('M', chronoField);
        map.put('L', chronoField);
        map.put('D', ChronoField.DAY_OF_YEAR);
        map.put('d', ChronoField.DAY_OF_MONTH);
        map.put('F', ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        ChronoField chronoField2 = ChronoField.DAY_OF_WEEK;
        map.put('E', chronoField2);
        map.put('c', chronoField2);
        map.put('e', chronoField2);
        map.put('a', ChronoField.AMPM_OF_DAY);
        map.put('H', ChronoField.HOUR_OF_DAY);
        map.put('k', ChronoField.CLOCK_HOUR_OF_DAY);
        map.put('K', ChronoField.HOUR_OF_AMPM);
        map.put('h', ChronoField.CLOCK_HOUR_OF_AMPM);
        map.put('m', ChronoField.MINUTE_OF_HOUR);
        map.put('s', ChronoField.SECOND_OF_MINUTE);
        ChronoField chronoField3 = ChronoField.NANO_OF_SECOND;
        map.put('S', chronoField3);
        map.put('A', ChronoField.MILLI_OF_DAY);
        map.put('n', chronoField3);
        map.put('N', ChronoField.NANO_OF_DAY);
        j = new c();
    }

    public DateTimeFormatterBuilder() {
        this.a = this;
        this.c = new ArrayList();
        this.g = -1;
        this.b = null;
        this.d = false;
    }

    public DateTimeFormatterBuilder a(DateTimeFormatter dateTimeFormatter) {
        oha.i(dateTimeFormatter, "formatter");
        e(dateTimeFormatter.o(false));
        return this;
    }

    public DateTimeFormatterBuilder b(TextStyle textStyle) {
        oha.i(textStyle, "textStyle");
        e(new f(textStyle));
        return this;
    }

    public DateTimeFormatterBuilder c(f5n f5nVar, int i2, int i3, boolean z) {
        e(new i(f5nVar, i2, i3, z));
        return this;
    }

    public DateTimeFormatterBuilder d() {
        e(new j(-2));
        return this;
    }

    public final int e(h hVar) {
        oha.i(hVar, "pp");
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.a;
        int i2 = dateTimeFormatterBuilder.e;
        if (i2 > 0) {
            if (hVar != null) {
                hVar = new m(hVar, i2, dateTimeFormatterBuilder.f);
            }
            DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.a;
            dateTimeFormatterBuilder2.e = 0;
            dateTimeFormatterBuilder2.f = (char) 0;
        }
        this.a.c.add(hVar);
        this.a.g = -1;
        return r3.c.size() - 1;
    }

    public DateTimeFormatterBuilder f(char c2) {
        e(new e(c2));
        return this;
    }

    public DateTimeFormatterBuilder g(String str) {
        oha.i(str, "literal");
        if (str.length() > 0) {
            if (str.length() == 1) {
                e(new e(str.charAt(0)));
                return this;
            }
            e(new o(str));
        }
        return this;
    }

    public DateTimeFormatterBuilder h(String str, String str2) {
        e(new l(str2, str));
        return this;
    }

    public DateTimeFormatterBuilder i() {
        e(l.l);
        return this;
    }

    public DateTimeFormatterBuilder j(f5n f5nVar, Map<Long, String> map) {
        oha.i(f5nVar, DataCollection.FIELD);
        oha.i(map, "textLookup");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        TextStyle textStyle = TextStyle.FULL;
        e(new p(f5nVar, textStyle, new b(new c.b(Collections.singletonMap(textStyle, linkedHashMap)))));
        return this;
    }

    public DateTimeFormatterBuilder k(f5n f5nVar, TextStyle textStyle) {
        oha.i(f5nVar, DataCollection.FIELD);
        oha.i(textStyle, "textStyle");
        e(new p(f5nVar, textStyle, org.threeten.bp.format.b.b()));
        return this;
    }

    public DateTimeFormatterBuilder l(f5n f5nVar, int i2) {
        oha.i(f5nVar, DataCollection.FIELD);
        if (i2 >= 1 && i2 <= 19) {
            n(new k(f5nVar, i2, i2, SignStyle.NOT_NEGATIVE));
            return this;
        }
        throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i2);
    }

    public DateTimeFormatterBuilder m(f5n f5nVar, int i2, int i3, SignStyle signStyle) {
        if (i2 == i3 && signStyle == SignStyle.NOT_NEGATIVE) {
            return l(f5nVar, i3);
        }
        oha.i(f5nVar, DataCollection.FIELD);
        oha.i(signStyle, "signStyle");
        if (i2 < 1 || i2 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i2);
        }
        if (i3 < 1 || i3 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i3);
        }
        if (i3 >= i2) {
            n(new k(f5nVar, i2, i3, signStyle));
            return this;
        }
        throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i3 + " < " + i2);
    }

    public final DateTimeFormatterBuilder n(k kVar) {
        k kVarD;
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.a;
        int i2 = dateTimeFormatterBuilder.g;
        if (i2 < 0 || !(dateTimeFormatterBuilder.c.get(i2) instanceof k)) {
            this.a.g = e(kVar);
            return this;
        }
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.a;
        int i3 = dateTimeFormatterBuilder2.g;
        k kVar2 = (k) dateTimeFormatterBuilder2.c.get(i3);
        int i4 = kVar.j;
        int i5 = kVar.k;
        if (i4 == i5 && kVar.l == SignStyle.NOT_NEGATIVE) {
            kVarD = kVar2.e(i5);
            e(kVar.d());
            this.a.g = i3;
        } else {
            kVarD = kVar2.d();
            this.a.g = e(kVar);
        }
        this.a.c.set(i3, kVarD);
        return this;
    }

    public DateTimeFormatterBuilder o() {
        e(new q(h, "ZoneRegionId()"));
        return this;
    }

    public DateTimeFormatterBuilder p(TextStyle textStyle) {
        e(new r(textStyle));
        return this;
    }

    public DateTimeFormatterBuilder q() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.a;
        if (dateTimeFormatterBuilder.b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (dateTimeFormatterBuilder.c.size() <= 0) {
            this.a = this.a.b;
            return this;
        }
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.a;
        g gVar = new g(dateTimeFormatterBuilder2.c, dateTimeFormatterBuilder2.d);
        this.a = this.a.b;
        e(gVar);
        return this;
    }

    public DateTimeFormatterBuilder r() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.a;
        dateTimeFormatterBuilder.g = -1;
        this.a = new DateTimeFormatterBuilder(dateTimeFormatterBuilder, true);
        return this;
    }

    public DateTimeFormatterBuilder s() {
        e(SettingsParser.INSENSITIVE);
        return this;
    }

    public DateTimeFormatterBuilder t() {
        e(SettingsParser.SENSITIVE);
        return this;
    }

    public DateTimeFormatterBuilder u() {
        e(SettingsParser.LENIENT);
        return this;
    }

    public DateTimeFormatter v() {
        return w(Locale.getDefault());
    }

    public DateTimeFormatter w(Locale locale) {
        oha.i(locale, CityBean.LOCALE);
        while (this.a.b != null) {
            q();
        }
        return new DateTimeFormatter(new g(this.c, false), locale, z75.e, ResolverStyle.SMART, null, null, null);
    }

    public DateTimeFormatter x(ResolverStyle resolverStyle) {
        return v().q(resolverStyle);
    }

    public DateTimeFormatterBuilder(DateTimeFormatterBuilder dateTimeFormatterBuilder, boolean z) {
        this.a = this;
        this.c = new ArrayList();
        this.g = -1;
        this.b = dateTimeFormatterBuilder;
        this.d = z;
    }
}
