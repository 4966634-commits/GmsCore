package com.oplus.aiunit.vision;

import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalTime;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;
import org.threeten.bp.temporal.ChronoField;

/* loaded from: classes6.dex */
public final class g5n {
    public static final h5n<ZoneId> a = new a();
    public static final h5n<org.threeten.bp.chrono.b> b = new b();
    public static final h5n<i5n> c = new c();
    public static final h5n<ZoneId> d = new d();
    public static final h5n<ZoneOffset> e = new e();
    public static final h5n<LocalDate> f = new f();
    public static final h5n<LocalTime> g = new g();

    public class a implements h5n<ZoneId> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZoneId a(b5n b5nVar) {
            return (ZoneId) b5nVar.query(this);
        }
    }

    public class b implements h5n<org.threeten.bp.chrono.b> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public org.threeten.bp.chrono.b a(b5n b5nVar) {
            return (org.threeten.bp.chrono.b) b5nVar.query(this);
        }
    }

    public class c implements h5n<i5n> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public i5n a(b5n b5nVar) {
            return (i5n) b5nVar.query(this);
        }
    }

    public class d implements h5n<ZoneId> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZoneId a(b5n b5nVar) {
            ZoneId zoneId = (ZoneId) b5nVar.query(g5n.a);
            return zoneId != null ? zoneId : (ZoneId) b5nVar.query(g5n.e);
        }
    }

    public class e implements h5n<ZoneOffset> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZoneOffset a(b5n b5nVar) {
            ChronoField chronoField = ChronoField.OFFSET_SECONDS;
            if (b5nVar.isSupported(chronoField)) {
                return ZoneOffset.ofTotalSeconds(b5nVar.get(chronoField));
            }
            return null;
        }
    }

    public class f implements h5n<LocalDate> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalDate a(b5n b5nVar) {
            ChronoField chronoField = ChronoField.EPOCH_DAY;
            if (b5nVar.isSupported(chronoField)) {
                return LocalDate.ofEpochDay(b5nVar.getLong(chronoField));
            }
            return null;
        }
    }

    public class g implements h5n<LocalTime> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalTime a(b5n b5nVar) {
            ChronoField chronoField = ChronoField.NANO_OF_DAY;
            if (b5nVar.isSupported(chronoField)) {
                return LocalTime.ofNanoOfDay(b5nVar.getLong(chronoField));
            }
            return null;
        }
    }

    public static final h5n<org.threeten.bp.chrono.b> a() {
        return b;
    }

    public static final h5n<LocalDate> b() {
        return f;
    }

    public static final h5n<LocalTime> c() {
        return g;
    }

    public static final h5n<ZoneOffset> d() {
        return e;
    }

    public static final h5n<i5n> e() {
        return c;
    }

    public static final h5n<ZoneId> f() {
        return d;
    }

    public static final h5n<ZoneId> g() {
        return a;
    }
}
