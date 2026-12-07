package org.threeten.bp;

import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.b5n;
import com.oplus.aiunit.vision.c5n;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.g5n;
import com.oplus.aiunit.vision.h5n;
import java.util.Locale;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.format.DateTimeFormatterBuilder;
import org.threeten.bp.format.TextStyle;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.ValueRange;

/* loaded from: classes6.dex */
public enum Month implements b5n, c5n {
    JANUARY,
    FEBRUARY,
    MARCH,
    APRIL,
    MAY,
    JUNE,
    JULY,
    AUGUST,
    SEPTEMBER,
    OCTOBER,
    NOVEMBER,
    DECEMBER;

    public static final h5n<Month> FROM = new h5n<Month>() { // from class: org.threeten.bp.Month.a
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month a(b5n b5nVar) {
            return Month.from(b5nVar);
        }
    };
    private static final Month[] ENUMS = values();

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Month.values().length];
            a = iArr;
            try {
                iArr[Month.FEBRUARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Month.APRIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Month.JUNE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Month.SEPTEMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Month.NOVEMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Month.JANUARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[Month.MARCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[Month.MAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[Month.JULY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[Month.AUGUST.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[Month.OCTOBER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[Month.DECEMBER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static Month from(b5n b5nVar) {
        if (b5nVar instanceof Month) {
            return (Month) b5nVar;
        }
        try {
            if (!IsoChronology.INSTANCE.equals(org.threeten.bp.chrono.b.from(b5nVar))) {
                b5nVar = LocalDate.from(b5nVar);
            }
            return of(b5nVar.get(ChronoField.MONTH_OF_YEAR));
        } catch (DateTimeException e) {
            throw new DateTimeException("Unable to obtain Month from TemporalAccessor: " + b5nVar + ", type " + b5nVar.getClass().getName(), e);
        }
    }

    public static Month of(int i) {
        if (i >= 1 && i <= 12) {
            return ENUMS[i - 1];
        }
        throw new DateTimeException("Invalid value for MonthOfYear: " + i);
    }

    @Override // com.oplus.aiunit.vision.c5n
    public a5n adjustInto(a5n a5nVar) {
        if (org.threeten.bp.chrono.b.from(a5nVar).equals(IsoChronology.INSTANCE)) {
            return a5nVar.with(ChronoField.MONTH_OF_YEAR, getValue());
        }
        throw new DateTimeException("Adjustment only supported on ISO date-time");
    }

    public int firstDayOfYear(boolean z) {
        switch (b.a[ordinal()]) {
            case 1:
                return 32;
            case 2:
                return (z ? 1 : 0) + 91;
            case 3:
                return (z ? 1 : 0) + DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE;
            case 4:
                return (z ? 1 : 0) + Proto.SyncEventMessage.OUTFIT_WF_VERSION_FIELD_NUMBER;
            case 5:
                return (z ? 1 : 0) + 305;
            case 6:
                return 1;
            case 7:
                return (z ? 1 : 0) + 60;
            case 8:
                return (z ? 1 : 0) + 121;
            case 9:
                return (z ? 1 : 0) + 182;
            case 10:
                return (z ? 1 : 0) + 213;
            case 11:
                return (z ? 1 : 0) + 274;
            default:
                return (z ? 1 : 0) + 335;
        }
    }

    public Month firstMonthOfQuarter() {
        return ENUMS[(ordinal() / 3) * 3];
    }

    @Override // com.oplus.aiunit.vision.b5n
    public int get(f5n f5nVar) {
        return f5nVar == ChronoField.MONTH_OF_YEAR ? getValue() : range(f5nVar).checkValidIntValue(getLong(f5nVar), f5nVar);
    }

    public String getDisplayName(TextStyle textStyle, Locale locale) {
        return new DateTimeFormatterBuilder().k(ChronoField.MONTH_OF_YEAR, textStyle).w(locale).d(this);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public long getLong(f5n f5nVar) {
        if (f5nVar == ChronoField.MONTH_OF_YEAR) {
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
        return f5nVar instanceof ChronoField ? f5nVar == ChronoField.MONTH_OF_YEAR : f5nVar != null && f5nVar.isSupportedBy(this);
    }

    public int length(boolean z) {
        int i = b.a[ordinal()];
        return i != 1 ? (i == 2 || i == 3 || i == 4 || i == 5) ? 30 : 31 : z ? 29 : 28;
    }

    public int maxLength() {
        int i = b.a[ordinal()];
        if (i != 1) {
            return (i == 2 || i == 3 || i == 4 || i == 5) ? 30 : 31;
        }
        return 29;
    }

    public int minLength() {
        int i = b.a[ordinal()];
        if (i != 1) {
            return (i == 2 || i == 3 || i == 4 || i == 5) ? 30 : 31;
        }
        return 28;
    }

    public Month minus(long j) {
        return plus(-(j % 12));
    }

    public Month plus(long j) {
        return ENUMS[(ordinal() + (((int) (j % 12)) + 12)) % 12];
    }

    @Override // com.oplus.aiunit.vision.b5n
    public <R> R query(h5n<R> h5nVar) {
        if (h5nVar == g5n.a()) {
            return (R) IsoChronology.INSTANCE;
        }
        if (h5nVar == g5n.e()) {
            return (R) ChronoUnit.MONTHS;
        }
        if (h5nVar == g5n.b() || h5nVar == g5n.c() || h5nVar == g5n.f() || h5nVar == g5n.g() || h5nVar == g5n.d()) {
            return null;
        }
        return h5nVar.a(this);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public ValueRange range(f5n f5nVar) {
        if (f5nVar == ChronoField.MONTH_OF_YEAR) {
            return f5nVar.range();
        }
        if (!(f5nVar instanceof ChronoField)) {
            return f5nVar.rangeRefinedBy(this);
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + f5nVar);
    }
}
