package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class r63 implements e5n {
    public static r63 between(org.threeten.bp.chrono.a aVar, org.threeten.bp.chrono.a aVar2) {
        oha.i(aVar, "startDateInclusive");
        oha.i(aVar2, "endDateExclusive");
        return aVar.until(aVar2);
    }

    @Override // com.oplus.aiunit.vision.e5n
    public abstract a5n addTo(a5n a5nVar);

    public abstract boolean equals(Object obj);

    @Override // com.oplus.aiunit.vision.e5n
    public abstract long get(i5n i5nVar);

    public abstract org.threeten.bp.chrono.b getChronology();

    @Override // com.oplus.aiunit.vision.e5n
    public abstract List<i5n> getUnits();

    public abstract int hashCode();

    public boolean isNegative() {
        Iterator<i5n> it = getUnits().iterator();
        while (it.hasNext()) {
            if (get(it.next()) < 0) {
                return true;
            }
        }
        return false;
    }

    public boolean isZero() {
        Iterator<i5n> it = getUnits().iterator();
        while (it.hasNext()) {
            if (get(it.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    public abstract r63 minus(e5n e5nVar);

    public abstract r63 multipliedBy(int i);

    public r63 negated() {
        return multipliedBy(-1);
    }

    public abstract r63 normalized();

    public abstract r63 plus(e5n e5nVar);

    @Override // com.oplus.aiunit.vision.e5n
    public abstract a5n subtractFrom(a5n a5nVar);

    public abstract String toString();
}
