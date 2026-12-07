package org.threeten.bp;

import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.b5n;
import com.oplus.aiunit.vision.c5n;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.g5n;
import com.oplus.aiunit.vision.h5n;
import java.util.Locale;
import org.threeten.bp.format.DateTimeFormatterBuilder;
import org.threeten.bp.format.TextStyle;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.ValueRange;

/* loaded from: classes6.dex */
public enum DayOfWeek implements b5n, c5n {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    public static final h5n<DayOfWeek> FROM = new h5n<DayOfWeek>() { // from class: org.threeten.bp.DayOfWeek.a
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DayOfWeek a(b5n b5nVar) {
            return DayOfWeek.from(b5nVar);
        }
    };
    private static final DayOfWeek[] ENUMS = values();

    public static DayOfWeek from(b5n b5nVar) {
        if (b5nVar instanceof DayOfWeek) {
            return (DayOfWeek) b5nVar;
        }
        try {
            return of(b5nVar.get(ChronoField.DAY_OF_WEEK));
        } catch (DateTimeException e) {
            throw new DateTimeException("Unable to obtain DayOfWeek from TemporalAccessor: " + b5nVar + ", type " + b5nVar.getClass().getName(), e);
        }
    }

    public static DayOfWeek of(int i) {
        if (i >= 1 && i <= 7) {
            return ENUMS[i - 1];
        }
        throw new DateTimeException("Invalid value for DayOfWeek: " + i);
    }

    @Override // com.oplus.aiunit.vision.c5n
    public a5n adjustInto(a5n a5nVar) {
        return a5nVar.with(ChronoField.DAY_OF_WEEK, getValue());
    }

    @Override // com.oplus.aiunit.vision.b5n
    public int get(f5n f5nVar) {
        return f5nVar == ChronoField.DAY_OF_WEEK ? getValue() : range(f5nVar).checkValidIntValue(getLong(f5nVar), f5nVar);
    }

    public String getDisplayName(TextStyle textStyle, Locale locale) {
        return new DateTimeFormatterBuilder().k(ChronoField.DAY_OF_WEEK, textStyle).w(locale).d(this);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public long getLong(f5n f5nVar) {
        if (f5nVar == ChronoField.DAY_OF_WEEK) {
            return getValue();
        }
        if (!(f5nVar instanceof ChronoField)) {
            return f5nVar.getFrom(this);
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + f5nVar);
    }

    public int getValue() {
        return ordinal() + 1;
    }

    @Override // com.oplus.aiunit.vision.b5n
    public boolean isSupported(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar == ChronoField.DAY_OF_WEEK : f5nVar != null && f5nVar.isSupportedBy(this);
    }

    public DayOfWeek minus(long j) {
        return plus(-(j % 7));
    }

    public DayOfWeek plus(long j) {
        return ENUMS[(ordinal() + (((int) (j % 7)) + 7)) % 7];
    }

    @Override // com.oplus.aiunit.vision.b5n
    public <R> R query(h5n<R> h5nVar) {
        if (h5nVar == g5n.e()) {
            return (R) ChronoUnit.DAYS;
        }
        if (h5nVar == g5n.b() || h5nVar == g5n.c() || h5nVar == g5n.a() || h5nVar == g5n.f() || h5nVar == g5n.g() || h5nVar == g5n.d()) {
            return null;
        }
        return h5nVar.a(this);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public ValueRange range(f5n f5nVar) {
        if (f5nVar == ChronoField.DAY_OF_WEEK) {
            return f5nVar.range();
        }
        if (!(f5nVar instanceof ChronoField)) {
            return f5nVar.rangeRefinedBy(this);
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + f5nVar);
    }
}
