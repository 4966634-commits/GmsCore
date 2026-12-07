package com.oplus.aiunit.vision;

import org.threeten.bp.DayOfWeek;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;

/* loaded from: classes6.dex */
public final class d5n {

    public static final class b implements c5n {
        public final int i;
        public final int j;

        @Override // com.oplus.aiunit.vision.c5n
        public a5n adjustInto(a5n a5nVar) {
            int i = a5nVar.get(ChronoField.DAY_OF_WEEK);
            int i2 = this.i;
            if (i2 < 2 && i == this.j) {
                return a5nVar;
            }
            if ((i2 & 1) == 0) {
                return a5nVar.plus(i - this.j >= 0 ? 7 - r0 : -r0, ChronoUnit.DAYS);
            }
            return a5nVar.minus(this.j - i >= 0 ? 7 - r3 : -r3, ChronoUnit.DAYS);
        }

        public b(int i, DayOfWeek dayOfWeek) {
            oha.i(dayOfWeek, "dayOfWeek");
            this.i = i;
            this.j = dayOfWeek.getValue();
        }
    }

    public static c5n a(DayOfWeek dayOfWeek) {
        return new b(0, dayOfWeek);
    }

    public static c5n b(DayOfWeek dayOfWeek) {
        return new b(1, dayOfWeek);
    }
}
