package com.oplus.aiunit.vision;

import androidx.media3.common.C;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.sporthealth.blib.Consistents;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.Instant;
import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalTime;
import org.threeten.bp.Period;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.format.ResolverStyle;
import org.threeten.bp.temporal.ChronoField;

/* loaded from: classes6.dex */
public final class e55 extends nd5 implements b5n, Cloneable {
    public final Map<f5n, Long> i = new HashMap();
    public org.threeten.bp.chrono.b j;
    public ZoneId k;
    public org.threeten.bp.chrono.a l;
    public LocalTime m;
    public boolean n;
    public Period o;

    public final boolean C(ResolverStyle resolverStyle) {
        int i = 0;
        loop0: while (i < 100) {
            Iterator<Map.Entry<f5n, Long>> it = this.i.entrySet().iterator();
            while (it.hasNext()) {
                f5n key = it.next().getKey();
                b5n b5nVarResolve = key.resolve(this.i, this, resolverStyle);
                if (b5nVarResolve != null) {
                    if (b5nVarResolve instanceof u63) {
                        u63 u63Var = (u63) b5nVarResolve;
                        ZoneId zoneId = this.k;
                        if (zoneId == null) {
                            this.k = u63Var.getZone();
                        } else if (!zoneId.equals(u63Var.getZone())) {
                            throw new DateTimeException("ChronoZonedDateTime must use the effective parsed zone: " + this.k);
                        }
                        b5nVarResolve = u63Var.toLocalDateTime();
                    }
                    if (b5nVarResolve instanceof org.threeten.bp.chrono.a) {
                        K(key, (org.threeten.bp.chrono.a) b5nVarResolve);
                    } else if (b5nVarResolve instanceof LocalTime) {
                        J(key, (LocalTime) b5nVarResolve);
                    } else {
                        if (!(b5nVarResolve instanceof q63)) {
                            throw new DateTimeException("Unknown type: " + b5nVarResolve.getClass().getName());
                        }
                        q63 q63Var = (q63) b5nVarResolve;
                        K(key, q63Var.toLocalDate());
                        J(key, q63Var.toLocalTime());
                    }
                } else if (!this.i.containsKey(key)) {
                    break;
                }
                i++;
            }
        }
        if (i != 100) {
            return i > 0;
        }
        throw new DateTimeException("Badly written field");
    }

    public final void H() {
        if (this.m == null) {
            if (this.i.containsKey(ChronoField.INSTANT_SECONDS) || this.i.containsKey(ChronoField.SECOND_OF_DAY) || this.i.containsKey(ChronoField.SECOND_OF_MINUTE)) {
                Map<f5n, Long> map = this.i;
                ChronoField chronoField = ChronoField.NANO_OF_SECOND;
                if (map.containsKey(chronoField)) {
                    long jLongValue = this.i.get(chronoField).longValue();
                    this.i.put(ChronoField.MICRO_OF_SECOND, Long.valueOf(jLongValue / 1000));
                    this.i.put(ChronoField.MILLI_OF_SECOND, Long.valueOf(jLongValue / 1000000));
                } else {
                    this.i.put(chronoField, 0L);
                    this.i.put(ChronoField.MICRO_OF_SECOND, 0L);
                    this.i.put(ChronoField.MILLI_OF_SECOND, 0L);
                }
            }
        }
    }

    public final void I() {
        if (this.l == null || this.m == null) {
            return;
        }
        Long l = this.i.get(ChronoField.OFFSET_SECONDS);
        if (l != null) {
            md5 md5VarAtZone = this.l.atTime(this.m).atZone(ZoneOffset.ofTotalSeconds(l.intValue()));
            f5n f5nVar = ChronoField.INSTANT_SECONDS;
            this.i.put(f5nVar, Long.valueOf(md5VarAtZone.getLong(f5nVar)));
            return;
        }
        if (this.k != null) {
            md5 md5VarAtZone2 = this.l.atTime(this.m).atZone(this.k);
            f5n f5nVar2 = ChronoField.INSTANT_SECONDS;
            this.i.put(f5nVar2, Long.valueOf(md5VarAtZone2.getLong(f5nVar2)));
        }
    }

    public final void J(f5n f5nVar, LocalTime localTime) {
        long nanoOfDay = localTime.toNanoOfDay();
        Long lPut = this.i.put(ChronoField.NANO_OF_DAY, Long.valueOf(nanoOfDay));
        if (lPut == null || lPut.longValue() == nanoOfDay) {
            return;
        }
        throw new DateTimeException("Conflict found: " + LocalTime.ofNanoOfDay(lPut.longValue()) + " differs from " + localTime + " while resolving  " + f5nVar);
    }

    public final void K(f5n f5nVar, org.threeten.bp.chrono.a aVar) {
        if (!this.j.equals(aVar.getChronology())) {
            throw new DateTimeException("ChronoLocalDate must use the effective parsed chronology: " + this.j);
        }
        long epochDay = aVar.toEpochDay();
        Long lPut = this.i.put(ChronoField.EPOCH_DAY, Long.valueOf(epochDay));
        if (lPut == null || lPut.longValue() == epochDay) {
            return;
        }
        throw new DateTimeException("Conflict found: " + LocalDate.ofEpochDay(lPut.longValue()) + " differs from " + LocalDate.ofEpochDay(epochDay) + " while resolving  " + f5nVar);
    }

    public final void L(ResolverStyle resolverStyle) {
        Map<f5n, Long> map = this.i;
        ChronoField chronoField = ChronoField.HOUR_OF_DAY;
        Long l = map.get(chronoField);
        Map<f5n, Long> map2 = this.i;
        ChronoField chronoField2 = ChronoField.MINUTE_OF_HOUR;
        Long l2 = map2.get(chronoField2);
        Map<f5n, Long> map3 = this.i;
        ChronoField chronoField3 = ChronoField.SECOND_OF_MINUTE;
        Long l3 = map3.get(chronoField3);
        Map<f5n, Long> map4 = this.i;
        ChronoField chronoField4 = ChronoField.NANO_OF_SECOND;
        Long l4 = map4.get(chronoField4);
        if (l == null) {
            return;
        }
        if (l2 != null || (l3 == null && l4 == null)) {
            if (l2 == null || l3 != null || l4 == null) {
                if (resolverStyle != ResolverStyle.LENIENT) {
                    if (resolverStyle == ResolverStyle.SMART && l.longValue() == 24 && ((l2 == null || l2.longValue() == 0) && ((l3 == null || l3.longValue() == 0) && (l4 == null || l4.longValue() == 0)))) {
                        l = 0L;
                        this.o = Period.ofDays(1);
                    }
                    int iCheckValidIntValue = chronoField.checkValidIntValue(l.longValue());
                    if (l2 != null) {
                        int iCheckValidIntValue2 = chronoField2.checkValidIntValue(l2.longValue());
                        if (l3 != null) {
                            int iCheckValidIntValue3 = chronoField3.checkValidIntValue(l3.longValue());
                            if (l4 != null) {
                                c(LocalTime.of(iCheckValidIntValue, iCheckValidIntValue2, iCheckValidIntValue3, chronoField4.checkValidIntValue(l4.longValue())));
                            } else {
                                c(LocalTime.of(iCheckValidIntValue, iCheckValidIntValue2, iCheckValidIntValue3));
                            }
                        } else if (l4 == null) {
                            c(LocalTime.of(iCheckValidIntValue, iCheckValidIntValue2));
                        }
                    } else if (l3 == null && l4 == null) {
                        c(LocalTime.of(iCheckValidIntValue, 0));
                    }
                } else {
                    long jLongValue = l.longValue();
                    if (l2 == null) {
                        int iQ = oha.q(oha.e(jLongValue, 24L));
                        c(LocalTime.of(oha.g(jLongValue, 24), 0));
                        this.o = Period.ofDays(iQ);
                    } else if (l3 != null) {
                        if (l4 == null) {
                            l4 = 0L;
                        }
                        long jK = oha.k(oha.k(oha.k(oha.n(jLongValue, 3600000000000L), oha.n(l2.longValue(), 60000000000L)), oha.n(l3.longValue(), C.NANOS_PER_SECOND)), l4.longValue());
                        int iE = (int) oha.e(jK, 86400000000000L);
                        c(LocalTime.ofNanoOfDay(oha.h(jK, 86400000000000L)));
                        this.o = Period.ofDays(iE);
                    } else {
                        long jK2 = oha.k(oha.n(jLongValue, 3600L), oha.n(l2.longValue(), 60L));
                        int iE2 = (int) oha.e(jK2, 86400L);
                        c(LocalTime.ofSecondOfDay(oha.h(jK2, 86400L)));
                        this.o = Period.ofDays(iE2);
                    }
                }
                this.i.remove(chronoField);
                this.i.remove(chronoField2);
                this.i.remove(chronoField3);
                this.i.remove(chronoField4);
            }
        }
    }

    public e55 a(f5n f5nVar, long j) {
        oha.i(f5nVar, DataCollection.FIELD);
        Long lM = m(f5nVar);
        if (lM == null || lM.longValue() == j) {
            return r(f5nVar, j);
        }
        throw new DateTimeException("Conflict found: " + f5nVar + " " + lM + " differs from " + f5nVar + " " + j + ": " + this);
    }

    public void c(LocalTime localTime) {
        this.m = localTime;
    }

    public void f(org.threeten.bp.chrono.a aVar) {
        this.l = aVar;
    }

    @Override // com.oplus.aiunit.vision.b5n
    public long getLong(f5n f5nVar) {
        oha.i(f5nVar, DataCollection.FIELD);
        Long lM = m(f5nVar);
        if (lM != null) {
            return lM.longValue();
        }
        org.threeten.bp.chrono.a aVar = this.l;
        if (aVar != null && aVar.isSupported(f5nVar)) {
            return this.l.getLong(f5nVar);
        }
        LocalTime localTime = this.m;
        if (localTime != null && localTime.isSupported(f5nVar)) {
            return this.m.getLong(f5nVar);
        }
        throw new DateTimeException("Field not found: " + f5nVar);
    }

    public <R> R i(h5n<R> h5nVar) {
        return h5nVar.a(this);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public boolean isSupported(f5n f5nVar) {
        if (f5nVar == null) {
            return false;
        }
        if (this.i.containsKey(f5nVar)) {
            return true;
        }
        org.threeten.bp.chrono.a aVar = this.l;
        if (aVar != null && aVar.isSupported(f5nVar)) {
            return true;
        }
        LocalTime localTime = this.m;
        return localTime != null && localTime.isSupported(f5nVar);
    }

    public final void j(LocalDate localDate) {
        if (localDate != null) {
            f(localDate);
            for (f5n f5nVar : this.i.keySet()) {
                if ((f5nVar instanceof ChronoField) && f5nVar.isDateBased()) {
                    try {
                        long j = localDate.getLong(f5nVar);
                        Long l = this.i.get(f5nVar);
                        if (j != l.longValue()) {
                            throw new DateTimeException("Conflict found: Field " + f5nVar + " " + j + " differs from " + f5nVar + " " + l + " derived from " + localDate);
                        }
                    } catch (DateTimeException unused) {
                        continue;
                    }
                }
            }
        }
    }

    public final void k() {
        LocalTime localTime;
        if (this.i.size() > 0) {
            org.threeten.bp.chrono.a aVar = this.l;
            if (aVar != null && (localTime = this.m) != null) {
                l(aVar.atTime(localTime));
                return;
            }
            if (aVar != null) {
                l(aVar);
                return;
            }
            b5n b5nVar = this.m;
            if (b5nVar != null) {
                l(b5nVar);
            }
        }
    }

    public final void l(b5n b5nVar) {
        Iterator<Map.Entry<f5n, Long>> it = this.i.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<f5n, Long> next = it.next();
            f5n key = next.getKey();
            long jLongValue = next.getValue().longValue();
            if (b5nVar.isSupported(key)) {
                try {
                    long j = b5nVar.getLong(key);
                    if (j != jLongValue) {
                        throw new DateTimeException("Cross check failed: " + key + " " + j + " vs " + key + " " + jLongValue);
                    }
                    it.remove();
                } catch (RuntimeException unused) {
                    continue;
                }
            }
        }
    }

    public final Long m(f5n f5nVar) {
        return this.i.get(f5nVar);
    }

    public final void n(ResolverStyle resolverStyle) {
        if (this.j instanceof IsoChronology) {
            j(IsoChronology.INSTANCE.resolveDate(this.i, resolverStyle));
            return;
        }
        Map<f5n, Long> map = this.i;
        ChronoField chronoField = ChronoField.EPOCH_DAY;
        if (map.containsKey(chronoField)) {
            j(LocalDate.ofEpochDay(this.i.remove(chronoField).longValue()));
        }
    }

    public final void o() {
        if (this.i.containsKey(ChronoField.INSTANT_SECONDS)) {
            ZoneId zoneId = this.k;
            if (zoneId != null) {
                p(zoneId);
                return;
            }
            Long l = this.i.get(ChronoField.OFFSET_SECONDS);
            if (l != null) {
                p(ZoneOffset.ofTotalSeconds(l.intValue()));
            }
        }
    }

    public final void p(ZoneId zoneId) {
        Map<f5n, Long> map = this.i;
        ChronoField chronoField = ChronoField.INSTANT_SECONDS;
        u63<?> u63VarZonedDateTime = this.j.zonedDateTime(Instant.ofEpochSecond(map.remove(chronoField).longValue()), zoneId);
        if (this.l == null) {
            f(u63VarZonedDateTime.toLocalDate());
        } else {
            K(chronoField, u63VarZonedDateTime.toLocalDate());
        }
        a(ChronoField.SECOND_OF_DAY, u63VarZonedDateTime.toLocalTime().toSecondOfDay());
    }

    public final void q(ResolverStyle resolverStyle) {
        Map<f5n, Long> map = this.i;
        ChronoField chronoField = ChronoField.CLOCK_HOUR_OF_DAY;
        if (map.containsKey(chronoField)) {
            long jLongValue = this.i.remove(chronoField).longValue();
            if (resolverStyle != ResolverStyle.LENIENT && (resolverStyle != ResolverStyle.SMART || jLongValue != 0)) {
                chronoField.checkValidValue(jLongValue);
            }
            ChronoField chronoField2 = ChronoField.HOUR_OF_DAY;
            if (jLongValue == 24) {
                jLongValue = 0;
            }
            a(chronoField2, jLongValue);
        }
        Map<f5n, Long> map2 = this.i;
        ChronoField chronoField3 = ChronoField.CLOCK_HOUR_OF_AMPM;
        if (map2.containsKey(chronoField3)) {
            long jLongValue2 = this.i.remove(chronoField3).longValue();
            if (resolverStyle != ResolverStyle.LENIENT && (resolverStyle != ResolverStyle.SMART || jLongValue2 != 0)) {
                chronoField3.checkValidValue(jLongValue2);
            }
            a(ChronoField.HOUR_OF_AMPM, jLongValue2 != 12 ? jLongValue2 : 0L);
        }
        ResolverStyle resolverStyle2 = ResolverStyle.LENIENT;
        if (resolverStyle != resolverStyle2) {
            Map<f5n, Long> map3 = this.i;
            ChronoField chronoField4 = ChronoField.AMPM_OF_DAY;
            if (map3.containsKey(chronoField4)) {
                chronoField4.checkValidValue(this.i.get(chronoField4).longValue());
            }
            Map<f5n, Long> map4 = this.i;
            ChronoField chronoField5 = ChronoField.HOUR_OF_AMPM;
            if (map4.containsKey(chronoField5)) {
                chronoField5.checkValidValue(this.i.get(chronoField5).longValue());
            }
        }
        Map<f5n, Long> map5 = this.i;
        ChronoField chronoField6 = ChronoField.AMPM_OF_DAY;
        if (map5.containsKey(chronoField6)) {
            Map<f5n, Long> map6 = this.i;
            ChronoField chronoField7 = ChronoField.HOUR_OF_AMPM;
            if (map6.containsKey(chronoField7)) {
                a(ChronoField.HOUR_OF_DAY, (this.i.remove(chronoField6).longValue() * 12) + this.i.remove(chronoField7).longValue());
            }
        }
        Map<f5n, Long> map7 = this.i;
        ChronoField chronoField8 = ChronoField.NANO_OF_DAY;
        if (map7.containsKey(chronoField8)) {
            long jLongValue3 = this.i.remove(chronoField8).longValue();
            if (resolverStyle != resolverStyle2) {
                chronoField8.checkValidValue(jLongValue3);
            }
            a(ChronoField.SECOND_OF_DAY, jLongValue3 / C.NANOS_PER_SECOND);
            a(ChronoField.NANO_OF_SECOND, jLongValue3 % C.NANOS_PER_SECOND);
        }
        Map<f5n, Long> map8 = this.i;
        ChronoField chronoField9 = ChronoField.MICRO_OF_DAY;
        if (map8.containsKey(chronoField9)) {
            long jLongValue4 = this.i.remove(chronoField9).longValue();
            if (resolverStyle != resolverStyle2) {
                chronoField9.checkValidValue(jLongValue4);
            }
            a(ChronoField.SECOND_OF_DAY, jLongValue4 / 1000000);
            a(ChronoField.MICRO_OF_SECOND, jLongValue4 % 1000000);
        }
        Map<f5n, Long> map9 = this.i;
        ChronoField chronoField10 = ChronoField.MILLI_OF_DAY;
        if (map9.containsKey(chronoField10)) {
            long jLongValue5 = this.i.remove(chronoField10).longValue();
            if (resolverStyle != resolverStyle2) {
                chronoField10.checkValidValue(jLongValue5);
            }
            a(ChronoField.SECOND_OF_DAY, jLongValue5 / 1000);
            a(ChronoField.MILLI_OF_SECOND, jLongValue5 % 1000);
        }
        Map<f5n, Long> map10 = this.i;
        ChronoField chronoField11 = ChronoField.SECOND_OF_DAY;
        if (map10.containsKey(chronoField11)) {
            long jLongValue6 = this.i.remove(chronoField11).longValue();
            if (resolverStyle != resolverStyle2) {
                chronoField11.checkValidValue(jLongValue6);
            }
            a(ChronoField.HOUR_OF_DAY, jLongValue6 / 3600);
            a(ChronoField.MINUTE_OF_HOUR, (jLongValue6 / 60) % 60);
            a(ChronoField.SECOND_OF_MINUTE, jLongValue6 % 60);
        }
        Map<f5n, Long> map11 = this.i;
        ChronoField chronoField12 = ChronoField.MINUTE_OF_DAY;
        if (map11.containsKey(chronoField12)) {
            long jLongValue7 = this.i.remove(chronoField12).longValue();
            if (resolverStyle != resolverStyle2) {
                chronoField12.checkValidValue(jLongValue7);
            }
            a(ChronoField.HOUR_OF_DAY, jLongValue7 / 60);
            a(ChronoField.MINUTE_OF_HOUR, jLongValue7 % 60);
        }
        if (resolverStyle != resolverStyle2) {
            Map<f5n, Long> map12 = this.i;
            ChronoField chronoField13 = ChronoField.MILLI_OF_SECOND;
            if (map12.containsKey(chronoField13)) {
                chronoField13.checkValidValue(this.i.get(chronoField13).longValue());
            }
            Map<f5n, Long> map13 = this.i;
            ChronoField chronoField14 = ChronoField.MICRO_OF_SECOND;
            if (map13.containsKey(chronoField14)) {
                chronoField14.checkValidValue(this.i.get(chronoField14).longValue());
            }
        }
        Map<f5n, Long> map14 = this.i;
        ChronoField chronoField15 = ChronoField.MILLI_OF_SECOND;
        if (map14.containsKey(chronoField15)) {
            Map<f5n, Long> map15 = this.i;
            ChronoField chronoField16 = ChronoField.MICRO_OF_SECOND;
            if (map15.containsKey(chronoField16)) {
                a(chronoField16, (this.i.remove(chronoField15).longValue() * 1000) + (this.i.get(chronoField16).longValue() % 1000));
            }
        }
        Map<f5n, Long> map16 = this.i;
        ChronoField chronoField17 = ChronoField.MICRO_OF_SECOND;
        if (map16.containsKey(chronoField17)) {
            Map<f5n, Long> map17 = this.i;
            ChronoField chronoField18 = ChronoField.NANO_OF_SECOND;
            if (map17.containsKey(chronoField18)) {
                a(chronoField17, this.i.get(chronoField18).longValue() / 1000);
                this.i.remove(chronoField17);
            }
        }
        if (this.i.containsKey(chronoField15)) {
            Map<f5n, Long> map18 = this.i;
            ChronoField chronoField19 = ChronoField.NANO_OF_SECOND;
            if (map18.containsKey(chronoField19)) {
                a(chronoField15, this.i.get(chronoField19).longValue() / 1000000);
                this.i.remove(chronoField15);
            }
        }
        if (this.i.containsKey(chronoField17)) {
            a(ChronoField.NANO_OF_SECOND, this.i.remove(chronoField17).longValue() * 1000);
        } else if (this.i.containsKey(chronoField15)) {
            a(ChronoField.NANO_OF_SECOND, this.i.remove(chronoField15).longValue() * 1000000);
        }
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public <R> R query(h5n<R> h5nVar) {
        if (h5nVar == g5n.g()) {
            return (R) this.k;
        }
        if (h5nVar == g5n.a()) {
            return (R) this.j;
        }
        if (h5nVar == g5n.b()) {
            org.threeten.bp.chrono.a aVar = this.l;
            if (aVar != null) {
                return (R) LocalDate.from((b5n) aVar);
            }
            return null;
        }
        if (h5nVar == g5n.c()) {
            return (R) this.m;
        }
        if (h5nVar == g5n.f() || h5nVar == g5n.d()) {
            return h5nVar.a(this);
        }
        if (h5nVar == g5n.e()) {
            return null;
        }
        return h5nVar.a(this);
    }

    public final e55 r(f5n f5nVar, long j) {
        this.i.put(f5nVar, Long.valueOf(j));
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("DateTimeBuilder[");
        if (this.i.size() > 0) {
            sb.append("fields=");
            sb.append(this.i);
        }
        sb.append(Consistents.SPLIT_DOS);
        sb.append(this.j);
        sb.append(Consistents.SPLIT_DOS);
        sb.append(this.k);
        sb.append(Consistents.SPLIT_DOS);
        sb.append(this.l);
        sb.append(Consistents.SPLIT_DOS);
        sb.append(this.m);
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }

    public e55 u(ResolverStyle resolverStyle, Set<f5n> set) {
        org.threeten.bp.chrono.a aVar;
        if (set != null) {
            this.i.keySet().retainAll(set);
        }
        o();
        n(resolverStyle);
        q(resolverStyle);
        if (C(resolverStyle)) {
            o();
            n(resolverStyle);
            q(resolverStyle);
        }
        L(resolverStyle);
        k();
        Period period = this.o;
        if (period != null && !period.isZero() && (aVar = this.l) != null && this.m != null) {
            this.l = aVar.plus((e5n) this.o);
            this.o = Period.ZERO;
        }
        H();
        I();
        return this;
    }
}
