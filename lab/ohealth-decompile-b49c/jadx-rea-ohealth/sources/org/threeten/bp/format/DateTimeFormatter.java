package org.threeten.bp.format;

import com.heytap.health.band.cities.CityBean;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.b5n;
import com.oplus.aiunit.vision.e55;
import com.oplus.aiunit.vision.f55;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.h5n;
import com.oplus.aiunit.vision.oha;
import com.oplus.aiunit.vision.z75;
import java.io.IOException;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.language.Soundex;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.Period;
import org.threeten.bp.ZoneId;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.format.DateTimeFormatterBuilder;
import org.threeten.bp.format.a;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.IsoFields;

/* loaded from: classes6.dex */
public final class DateTimeFormatter {
    public static final DateTimeFormatter h;
    public static final DateTimeFormatter i;
    public static final DateTimeFormatter j;
    public static final DateTimeFormatter k;
    public static final DateTimeFormatter l;
    public static final DateTimeFormatter m;
    public static final DateTimeFormatter n;
    public static final DateTimeFormatter o;
    public static final DateTimeFormatter p;
    public static final DateTimeFormatter q;
    public static final DateTimeFormatter r;
    public static final DateTimeFormatter s;
    public static final DateTimeFormatter t;
    public static final DateTimeFormatter u;
    public static final DateTimeFormatter v;
    public static final h5n<Period> w;
    public static final h5n<Boolean> x;
    public final DateTimeFormatterBuilder.g a;
    public final Locale b;
    public final z75 c;
    public final ResolverStyle d;
    public final Set<f5n> e;
    public final org.threeten.bp.chrono.b f;
    public final ZoneId g;

    public class a implements h5n<Period> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Period a(b5n b5nVar) {
            return b5nVar instanceof e55 ? ((e55) b5nVar).o : Period.ZERO;
        }
    }

    public class b implements h5n<Boolean> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean a(b5n b5nVar) {
            return b5nVar instanceof e55 ? Boolean.valueOf(((e55) b5nVar).n) : Boolean.FALSE;
        }
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        ChronoField chronoField = ChronoField.YEAR;
        SignStyle signStyle = SignStyle.EXCEEDS_PAD;
        DateTimeFormatterBuilder dateTimeFormatterBuilderF = dateTimeFormatterBuilder.m(chronoField, 4, 10, signStyle).f(Soundex.SILENT_MARKER);
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        DateTimeFormatterBuilder dateTimeFormatterBuilderF2 = dateTimeFormatterBuilderF.l(chronoField2, 2).f(Soundex.SILENT_MARKER);
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        DateTimeFormatterBuilder dateTimeFormatterBuilderL = dateTimeFormatterBuilderF2.l(chronoField3, 2);
        ResolverStyle resolverStyle = ResolverStyle.STRICT;
        DateTimeFormatter dateTimeFormatterX = dateTimeFormatterBuilderL.x(resolverStyle);
        IsoChronology isoChronology = IsoChronology.INSTANCE;
        DateTimeFormatter dateTimeFormatterP = dateTimeFormatterX.p(isoChronology);
        h = dateTimeFormatterP;
        i = new DateTimeFormatterBuilder().s().a(dateTimeFormatterP).i().x(resolverStyle).p(isoChronology);
        j = new DateTimeFormatterBuilder().s().a(dateTimeFormatterP).r().i().x(resolverStyle).p(isoChronology);
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = new DateTimeFormatterBuilder();
        ChronoField chronoField4 = ChronoField.HOUR_OF_DAY;
        DateTimeFormatterBuilder dateTimeFormatterBuilderF3 = dateTimeFormatterBuilder2.l(chronoField4, 2).f(AbstractJsonLexerKt.COLON);
        ChronoField chronoField5 = ChronoField.MINUTE_OF_HOUR;
        DateTimeFormatterBuilder dateTimeFormatterBuilderF4 = dateTimeFormatterBuilderF3.l(chronoField5, 2).r().f(AbstractJsonLexerKt.COLON);
        ChronoField chronoField6 = ChronoField.SECOND_OF_MINUTE;
        DateTimeFormatter dateTimeFormatterX2 = dateTimeFormatterBuilderF4.l(chronoField6, 2).r().c(ChronoField.NANO_OF_SECOND, 0, 9, true).x(resolverStyle);
        k = dateTimeFormatterX2;
        l = new DateTimeFormatterBuilder().s().a(dateTimeFormatterX2).i().x(resolverStyle);
        m = new DateTimeFormatterBuilder().s().a(dateTimeFormatterX2).r().i().x(resolverStyle);
        DateTimeFormatter dateTimeFormatterP2 = new DateTimeFormatterBuilder().s().a(dateTimeFormatterP).f('T').a(dateTimeFormatterX2).x(resolverStyle).p(isoChronology);
        n = dateTimeFormatterP2;
        DateTimeFormatter dateTimeFormatterP3 = new DateTimeFormatterBuilder().s().a(dateTimeFormatterP2).i().x(resolverStyle).p(isoChronology);
        o = dateTimeFormatterP3;
        p = new DateTimeFormatterBuilder().a(dateTimeFormatterP3).r().f(AbstractJsonLexerKt.BEGIN_LIST).t().o().f(AbstractJsonLexerKt.END_LIST).x(resolverStyle).p(isoChronology);
        q = new DateTimeFormatterBuilder().a(dateTimeFormatterP2).r().i().r().f(AbstractJsonLexerKt.BEGIN_LIST).t().o().f(AbstractJsonLexerKt.END_LIST).x(resolverStyle).p(isoChronology);
        r = new DateTimeFormatterBuilder().s().m(chronoField, 4, 10, signStyle).f(Soundex.SILENT_MARKER).l(ChronoField.DAY_OF_YEAR, 3).r().i().x(resolverStyle).p(isoChronology);
        DateTimeFormatterBuilder dateTimeFormatterBuilderF5 = new DateTimeFormatterBuilder().s().m(IsoFields.d, 4, 10, signStyle).g("-W").l(IsoFields.c, 2).f(Soundex.SILENT_MARKER);
        ChronoField chronoField7 = ChronoField.DAY_OF_WEEK;
        s = dateTimeFormatterBuilderF5.l(chronoField7, 1).r().i().x(resolverStyle).p(isoChronology);
        t = new DateTimeFormatterBuilder().s().d().x(resolverStyle);
        u = new DateTimeFormatterBuilder().s().l(chronoField, 4).l(chronoField2, 2).l(chronoField3, 2).r().h("+HHMMss", "Z").x(resolverStyle).p(isoChronology);
        HashMap map = new HashMap();
        map.put(1L, "Mon");
        map.put(2L, "Tue");
        map.put(3L, "Wed");
        map.put(4L, "Thu");
        map.put(5L, "Fri");
        map.put(6L, "Sat");
        map.put(7L, "Sun");
        HashMap map2 = new HashMap();
        map2.put(1L, "Jan");
        map2.put(2L, "Feb");
        map2.put(3L, "Mar");
        map2.put(4L, "Apr");
        map2.put(5L, "May");
        map2.put(6L, "Jun");
        map2.put(7L, "Jul");
        map2.put(8L, "Aug");
        map2.put(9L, "Sep");
        map2.put(10L, "Oct");
        map2.put(11L, "Nov");
        map2.put(12L, "Dec");
        v = new DateTimeFormatterBuilder().s().u().r().j(chronoField7, map).g(Consistents.SPLIT_DOS).q().m(chronoField3, 1, 2, SignStyle.NOT_NEGATIVE).f(' ').j(chronoField2, map2).f(' ').l(chronoField, 4).f(' ').l(chronoField4, 2).f(AbstractJsonLexerKt.COLON).l(chronoField5, 2).r().f(AbstractJsonLexerKt.COLON).l(chronoField6, 2).q().f(' ').h("+HHMM", "GMT").x(ResolverStyle.SMART).p(isoChronology);
        w = new a();
        x = new b();
    }

    public DateTimeFormatter(DateTimeFormatterBuilder.g gVar, Locale locale, z75 z75Var, ResolverStyle resolverStyle, Set<f5n> set, org.threeten.bp.chrono.b bVar, ZoneId zoneId) {
        this.a = (DateTimeFormatterBuilder.g) oha.i(gVar, "printerParser");
        this.b = (Locale) oha.i(locale, CityBean.LOCALE);
        this.c = (z75) oha.i(z75Var, "decimalStyle");
        this.d = (ResolverStyle) oha.i(resolverStyle, "resolverStyle");
        this.e = set;
        this.f = bVar;
        this.g = zoneId;
    }

    public final DateTimeParseException c(CharSequence charSequence, RuntimeException runtimeException) {
        String string;
        if (charSequence.length() > 64) {
            string = charSequence.subSequence(0, 64).toString() + "...";
        } else {
            string = charSequence.toString();
        }
        return new DateTimeParseException("Text '" + string + "' could not be parsed: " + runtimeException.getMessage(), charSequence, 0, runtimeException);
    }

    public String d(b5n b5nVar) throws IOException {
        StringBuilder sb = new StringBuilder(32);
        e(b5nVar, sb);
        return sb.toString();
    }

    public void e(b5n b5nVar, Appendable appendable) throws IOException {
        oha.i(b5nVar, "temporal");
        oha.i(appendable, "appendable");
        try {
            f55 f55Var = new f55(b5nVar, this);
            if (appendable instanceof StringBuilder) {
                this.a.print(f55Var, (StringBuilder) appendable);
                return;
            }
            StringBuilder sb = new StringBuilder(32);
            this.a.print(f55Var, sb);
            appendable.append(sb);
        } catch (IOException e) {
            throw new DateTimeException(e.getMessage(), e);
        }
    }

    public org.threeten.bp.chrono.b f() {
        return this.f;
    }

    public z75 g() {
        return this.c;
    }

    public Locale h() {
        return this.b;
    }

    public Set<f5n> i() {
        return this.e;
    }

    public ResolverStyle j() {
        return this.d;
    }

    public ZoneId k() {
        return this.g;
    }

    public <T> T l(CharSequence charSequence, h5n<T> h5nVar) {
        oha.i(charSequence, "text");
        oha.i(h5nVar, "type");
        try {
            return (T) m(charSequence, null).u(this.d, this.e).i(h5nVar);
        } catch (DateTimeParseException e) {
            throw e;
        } catch (RuntimeException e2) {
            throw this.c(charSequence, e2);
        }
    }

    public final e55 m(CharSequence charSequence, ParsePosition parsePosition) {
        String string;
        ParsePosition parsePosition2 = parsePosition != null ? parsePosition : new ParsePosition(0);
        a.b bVarN = n(charSequence, parsePosition2);
        if (bVarN != null && parsePosition2.getErrorIndex() < 0 && (parsePosition != null || parsePosition2.getIndex() >= charSequence.length())) {
            return bVarN.c();
        }
        if (charSequence.length() > 64) {
            string = charSequence.subSequence(0, 64).toString() + "...";
        } else {
            string = charSequence.toString();
        }
        if (parsePosition2.getErrorIndex() >= 0) {
            throw new DateTimeParseException("Text '" + string + "' could not be parsed at index " + parsePosition2.getErrorIndex(), charSequence, parsePosition2.getErrorIndex());
        }
        throw new DateTimeParseException("Text '" + string + "' could not be parsed, unparsed text found at index " + parsePosition2.getIndex(), charSequence, parsePosition2.getIndex());
    }

    public final a.b n(CharSequence charSequence, ParsePosition parsePosition) {
        oha.i(charSequence, "text");
        oha.i(parsePosition, "position");
        org.threeten.bp.format.a aVar = new org.threeten.bp.format.a(this);
        int i2 = this.a.parse(aVar, charSequence, parsePosition.getIndex());
        if (i2 < 0) {
            parsePosition.setErrorIndex(~i2);
            return null;
        }
        parsePosition.setIndex(i2);
        return aVar.v();
    }

    public DateTimeFormatterBuilder.g o(boolean z) {
        return this.a.a(z);
    }

    public DateTimeFormatter p(org.threeten.bp.chrono.b bVar) {
        return oha.c(this.f, bVar) ? this : new DateTimeFormatter(this.a, this.b, this.c, this.d, this.e, bVar, this.g);
    }

    public DateTimeFormatter q(ResolverStyle resolverStyle) {
        oha.i(resolverStyle, "resolverStyle");
        return oha.c(this.d, resolverStyle) ? this : new DateTimeFormatter(this.a, this.b, this.c, resolverStyle, this.e, this.f, this.g);
    }

    public String toString() {
        String string = this.a.toString();
        return string.startsWith("[") ? string : string.substring(1, string.length() - 1);
    }

    public static class ClassicFormat extends Format {
        private final DateTimeFormatter formatter;
        private final h5n<?> query;

        public ClassicFormat(DateTimeFormatter dateTimeFormatter, h5n<?> h5nVar) {
            this.formatter = dateTimeFormatter;
            this.query = h5nVar;
        }

        @Override // java.text.Format
        public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) throws IOException {
            oha.i(obj, "obj");
            oha.i(stringBuffer, "toAppendTo");
            oha.i(fieldPosition, CityBean.POS);
            if (!(obj instanceof b5n)) {
                throw new IllegalArgumentException("Format target must implement TemporalAccessor");
            }
            fieldPosition.setBeginIndex(0);
            fieldPosition.setEndIndex(0);
            try {
                this.formatter.e((b5n) obj, stringBuffer);
                return stringBuffer;
            } catch (RuntimeException e) {
                throw new IllegalArgumentException(e.getMessage(), e);
            }
        }

        @Override // java.text.Format
        public Object parseObject(String str) throws ParseException {
            oha.i(str, "text");
            try {
                h5n<?> h5nVar = this.query;
                return h5nVar == null ? this.formatter.m(str, null).u(this.formatter.j(), this.formatter.i()) : this.formatter.l(str, h5nVar);
            } catch (DateTimeParseException e) {
                throw new ParseException(e.getMessage(), e.getErrorIndex());
            } catch (RuntimeException e2) {
                throw ((ParseException) new ParseException(e2.getMessage(), 0).initCause(e2));
            }
        }

        @Override // java.text.Format
        public Object parseObject(String str, ParsePosition parsePosition) {
            oha.i(str, "text");
            try {
                a.b bVarN = this.formatter.n(str, parsePosition);
                if (bVarN == null) {
                    if (parsePosition.getErrorIndex() < 0) {
                        parsePosition.setErrorIndex(0);
                    }
                    return null;
                }
                try {
                    e55 e55VarU = bVarN.c().u(this.formatter.j(), this.formatter.i());
                    h5n<?> h5nVar = this.query;
                    return h5nVar == null ? e55VarU : e55VarU.i(h5nVar);
                } catch (RuntimeException unused) {
                    parsePosition.setErrorIndex(0);
                    return null;
                }
            } catch (IndexOutOfBoundsException unused2) {
                if (parsePosition.getErrorIndex() < 0) {
                    parsePosition.setErrorIndex(0);
                }
                return null;
            }
        }
    }
}
