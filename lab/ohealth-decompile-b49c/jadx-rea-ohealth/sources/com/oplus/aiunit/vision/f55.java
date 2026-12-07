package com.oplus.aiunit.vision;

import java.util.Locale;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.Instant;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.format.DateTimeFormatter;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ValueRange;

/* loaded from: classes6.dex */
public final class f55 {
    public b5n a;
    public Locale b;
    public z75 c;
    public int d;

    public class a extends nd5 {
        public final /* synthetic */ org.threeten.bp.chrono.a i;
        public final /* synthetic */ b5n j;
        public final /* synthetic */ org.threeten.bp.chrono.b k;
        public final /* synthetic */ ZoneId l;

        public a(org.threeten.bp.chrono.a aVar, b5n b5nVar, org.threeten.bp.chrono.b bVar, ZoneId zoneId) {
            this.i = aVar;
            this.j = b5nVar;
            this.k = bVar;
            this.l = zoneId;
        }

        @Override // com.oplus.aiunit.vision.b5n
        public long getLong(f5n f5nVar) {
            return (this.i == null || !f5nVar.isDateBased()) ? this.j.getLong(f5nVar) : this.i.getLong(f5nVar);
        }

        @Override // com.oplus.aiunit.vision.b5n
        public boolean isSupported(f5n f5nVar) {
            return (this.i == null || !f5nVar.isDateBased()) ? this.j.isSupported(f5nVar) : this.i.isSupported(f5nVar);
        }

        @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
        public <R> R query(h5n<R> h5nVar) {
            return h5nVar == g5n.a() ? (R) this.k : h5nVar == g5n.g() ? (R) this.l : h5nVar == g5n.e() ? (R) this.j.query(h5nVar) : h5nVar.a(this);
        }

        @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
        public ValueRange range(f5n f5nVar) {
            return (this.i == null || !f5nVar.isDateBased()) ? this.j.range(f5nVar) : this.i.range(f5nVar);
        }
    }

    public f55(b5n b5nVar, DateTimeFormatter dateTimeFormatter) {
        this.a = a(b5nVar, dateTimeFormatter);
        this.b = dateTimeFormatter.h();
        this.c = dateTimeFormatter.g();
    }

    public static b5n a(b5n b5nVar, DateTimeFormatter dateTimeFormatter) {
        org.threeten.bp.chrono.b bVarF = dateTimeFormatter.f();
        ZoneId zoneIdK = dateTimeFormatter.k();
        if (bVarF == null && zoneIdK == null) {
            return b5nVar;
        }
        org.threeten.bp.chrono.b bVar = (org.threeten.bp.chrono.b) b5nVar.query(g5n.a());
        ZoneId zoneId = (ZoneId) b5nVar.query(g5n.g());
        org.threeten.bp.chrono.a aVarDate = null;
        if (oha.c(bVar, bVarF)) {
            bVarF = null;
        }
        if (oha.c(zoneId, zoneIdK)) {
            zoneIdK = null;
        }
        if (bVarF == null && zoneIdK == null) {
            return b5nVar;
        }
        org.threeten.bp.chrono.b bVar2 = bVarF != null ? bVarF : bVar;
        if (zoneIdK != null) {
            zoneId = zoneIdK;
        }
        if (zoneIdK != null) {
            if (b5nVar.isSupported(ChronoField.INSTANT_SECONDS)) {
                if (bVar2 == null) {
                    bVar2 = IsoChronology.INSTANCE;
                }
                return bVar2.zonedDateTime(Instant.from(b5nVar), zoneIdK);
            }
            ZoneId zoneIdNormalized = zoneIdK.normalized();
            ZoneOffset zoneOffset = (ZoneOffset) b5nVar.query(g5n.d());
            if ((zoneIdNormalized instanceof ZoneOffset) && zoneOffset != null && !zoneIdNormalized.equals(zoneOffset)) {
                throw new DateTimeException("Invalid override zone for temporal: " + zoneIdK + " " + b5nVar);
            }
        }
        if (bVarF != null) {
            if (b5nVar.isSupported(ChronoField.EPOCH_DAY)) {
                aVarDate = bVar2.date(b5nVar);
            } else if (bVarF != IsoChronology.INSTANCE || bVar != null) {
                for (ChronoField chronoField : ChronoField.values()) {
                    if (chronoField.isDateBased() && b5nVar.isSupported(chronoField)) {
                        throw new DateTimeException("Invalid override chronology for temporal: " + bVarF + " " + b5nVar);
                    }
                }
            }
        }
        return new a(aVarDate, b5nVar, bVar2, zoneId);
    }

    public void b() {
        this.d--;
    }

    public Locale c() {
        return this.b;
    }

    public z75 d() {
        return this.c;
    }

    public b5n e() {
        return this.a;
    }

    public Long f(f5n f5nVar) {
        try {
            return Long.valueOf(this.a.getLong(f5nVar));
        } catch (DateTimeException e) {
            if (this.d > 0) {
                return null;
            }
            throw e;
        }
    }

    public <R> R g(h5n<R> h5nVar) {
        R r = (R) this.a.query(h5nVar);
        if (r != null || this.d != 0) {
            return r;
        }
        throw new DateTimeException("Unable to extract value: " + this.a.getClass());
    }

    public void h() {
        this.d++;
    }

    public String toString() {
        return this.a.toString();
    }
}
