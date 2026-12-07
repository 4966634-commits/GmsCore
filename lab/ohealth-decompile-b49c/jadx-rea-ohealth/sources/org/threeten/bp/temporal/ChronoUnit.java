package org.threeten.bp.temporal;

import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.i5n;
import com.oplus.aiunit.vision.q63;
import com.oplus.aiunit.vision.u63;
import org.threeten.bp.Duration;
import org.threeten.bp.chrono.a;

/* loaded from: classes6.dex */
public enum ChronoUnit implements i5n {
    NANOS("Nanos", Duration.ofNanos(1)),
    MICROS("Micros", Duration.ofNanos(1000)),
    MILLIS("Millis", Duration.ofNanos(1000000)),
    SECONDS("Seconds", Duration.ofSeconds(1)),
    MINUTES("Minutes", Duration.ofSeconds(60)),
    HOURS("Hours", Duration.ofSeconds(3600)),
    HALF_DAYS("HalfDays", Duration.ofSeconds(43200)),
    DAYS("Days", Duration.ofSeconds(86400)),
    WEEKS("Weeks", Duration.ofSeconds(604800)),
    MONTHS("Months", Duration.ofSeconds(2629746)),
    YEARS("Years", Duration.ofSeconds(31556952)),
    DECADES("Decades", Duration.ofSeconds(315569520)),
    CENTURIES("Centuries", Duration.ofSeconds(3155695200L)),
    MILLENNIA("Millennia", Duration.ofSeconds(31556952000L)),
    ERAS("Eras", Duration.ofSeconds(31556952000000000L)),
    FOREVER("Forever", Duration.ofSeconds(Long.MAX_VALUE, 999999999));

    private final Duration duration;
    private final String name;

    ChronoUnit(String str, Duration duration) {
        this.name = str;
        this.duration = duration;
    }

    @Override // com.oplus.aiunit.vision.i5n
    public <R extends a5n> R addTo(R r, long j) {
        return (R) r.plus(j, this);
    }

    @Override // com.oplus.aiunit.vision.i5n
    public long between(a5n a5nVar, a5n a5nVar2) {
        return a5nVar.until(a5nVar2, this);
    }

    @Override // com.oplus.aiunit.vision.i5n
    public Duration getDuration() {
        return this.duration;
    }

    @Override // com.oplus.aiunit.vision.i5n
    public boolean isDateBased() {
        return compareTo(DAYS) >= 0 && this != FOREVER;
    }

    @Override // com.oplus.aiunit.vision.i5n
    public boolean isDurationEstimated() {
        return isDateBased() || this == FOREVER;
    }

    @Override // com.oplus.aiunit.vision.i5n
    public boolean isSupportedBy(a5n a5nVar) {
        if (this == FOREVER) {
            return false;
        }
        if (a5nVar instanceof a) {
            return isDateBased();
        }
        if ((a5nVar instanceof q63) || (a5nVar instanceof u63)) {
            return true;
        }
        try {
            a5nVar.plus(1L, this);
            return true;
        } catch (RuntimeException unused) {
            try {
                a5nVar.plus(-1L, this);
                return true;
            } catch (RuntimeException unused2) {
                return false;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.i5n
    public boolean isTimeBased() {
        return compareTo(DAYS) < 0;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.name;
    }
}
