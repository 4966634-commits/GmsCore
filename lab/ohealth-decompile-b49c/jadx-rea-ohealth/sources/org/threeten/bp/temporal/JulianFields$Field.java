package org.threeten.bp.temporal;

import com.heytap.health.band.cities.CityBean;
import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.b5n;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.i5n;
import com.oplus.aiunit.vision.oha;
import java.util.Locale;
import java.util.Map;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.chrono.b;
import org.threeten.bp.format.ResolverStyle;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'JULIAN_DAY' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes6.dex */
final class JulianFields$Field implements f5n {
    private static final /* synthetic */ JulianFields$Field[] $VALUES;
    public static final JulianFields$Field JULIAN_DAY;
    public static final JulianFields$Field MODIFIED_JULIAN_DAY;
    public static final JulianFields$Field RATA_DIE;
    private final i5n baseUnit;
    private final String name;
    private final long offset;
    private final ValueRange range;
    private final i5n rangeUnit;

    static {
        ChronoUnit chronoUnit = ChronoUnit.DAYS;
        ChronoUnit chronoUnit2 = ChronoUnit.FOREVER;
        JulianFields$Field julianFields$Field = new JulianFields$Field("JULIAN_DAY", 0, "JulianDay", chronoUnit, chronoUnit2, 2440588L);
        JULIAN_DAY = julianFields$Field;
        JulianFields$Field julianFields$Field2 = new JulianFields$Field("MODIFIED_JULIAN_DAY", 1, "ModifiedJulianDay", chronoUnit, chronoUnit2, 40587L);
        MODIFIED_JULIAN_DAY = julianFields$Field2;
        JulianFields$Field julianFields$Field3 = new JulianFields$Field("RATA_DIE", 2, "RataDie", chronoUnit, chronoUnit2, 719163L);
        RATA_DIE = julianFields$Field3;
        $VALUES = new JulianFields$Field[]{julianFields$Field, julianFields$Field2, julianFields$Field3};
    }

    private JulianFields$Field(String str, int i, String str2, i5n i5nVar, i5n i5nVar2, long j) {
        this.name = str2;
        this.baseUnit = i5nVar;
        this.rangeUnit = i5nVar2;
        this.range = ValueRange.of((-365243219162L) + j, 365241780471L + j);
        this.offset = j;
    }

    public static JulianFields$Field valueOf(String str) {
        return (JulianFields$Field) Enum.valueOf(JulianFields$Field.class, str);
    }

    public static JulianFields$Field[] values() {
        return (JulianFields$Field[]) $VALUES.clone();
    }

    @Override // com.oplus.aiunit.vision.f5n
    public <R extends a5n> R adjustInto(R r, long j) {
        if (range().isValidValue(j)) {
            return (R) r.with(ChronoField.EPOCH_DAY, oha.p(j, this.offset));
        }
        throw new DateTimeException("Invalid value: " + this.name + " " + j);
    }

    public i5n getBaseUnit() {
        return this.baseUnit;
    }

    public String getDisplayName(Locale locale) {
        oha.i(locale, CityBean.LOCALE);
        return toString();
    }

    @Override // com.oplus.aiunit.vision.f5n
    public long getFrom(b5n b5nVar) {
        return b5nVar.getLong(ChronoField.EPOCH_DAY) + this.offset;
    }

    public i5n getRangeUnit() {
        return this.rangeUnit;
    }

    @Override // com.oplus.aiunit.vision.f5n
    public boolean isDateBased() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.f5n
    public boolean isSupportedBy(b5n b5nVar) {
        return b5nVar.isSupported(ChronoField.EPOCH_DAY);
    }

    @Override // com.oplus.aiunit.vision.f5n
    public boolean isTimeBased() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.f5n
    public ValueRange range() {
        return this.range;
    }

    @Override // com.oplus.aiunit.vision.f5n
    public ValueRange rangeRefinedBy(b5n b5nVar) {
        if (isSupportedBy(b5nVar)) {
            return range();
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + this);
    }

    @Override // com.oplus.aiunit.vision.f5n
    public b5n resolve(Map<f5n, Long> map, b5n b5nVar, ResolverStyle resolverStyle) {
        return b.from(b5nVar).dateEpochDay(oha.p(map.remove(this).longValue(), this.offset));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.name;
    }
}
