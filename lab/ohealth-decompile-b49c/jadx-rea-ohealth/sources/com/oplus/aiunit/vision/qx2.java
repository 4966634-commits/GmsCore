package com.oplus.aiunit.vision;

import com.heytap.health.main.card.common.HealthBaseCard;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes10.dex */
public class qx2 {

    public static class a implements Comparator<HealthBaseCard> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(HealthBaseCard healthBaseCard, HealthBaseCard healthBaseCard2) {
            if (healthBaseCard.i() == null || healthBaseCard2.i() == null) {
                return 0;
            }
            return healthBaseCard.i().unbindSort - healthBaseCard2.i().unbindSort;
        }
    }

    public static Comparator<HealthBaseCard> a() {
        return new a();
    }

    public static int b(List<HealthBaseCard> list, HealthBaseCard healthBaseCard) {
        dw2 dw2Var = new dw2();
        List<HealthBaseCard> listE = dw2Var.e(list, true);
        List<HealthBaseCard> listE2 = dw2Var.e(list, false);
        listE2.add(healthBaseCard);
        if (listE2.size() > 1) {
            Collections.sort(listE2, a());
        }
        int iBinarySearch = Collections.binarySearch(listE2, healthBaseCard, a());
        return iBinarySearch < 0 ? listE.size() + 1 : listE.size() + 2 + iBinarySearch;
    }
}
