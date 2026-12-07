package com.heytap.health.homecard.viewmodel;

import android.app.Activity;
import androidx.lifecycle.ViewModel;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.homecard.recycle.CardSerializeHelper;
import com.heytap.health.main.card.common.HealthBaseCard;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.dw2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kw2;
import com.oplus.aiunit.vision.pqc;
import java.util.List;

/* loaded from: classes10.dex */
public class HomeCardEditViewModel extends ViewModel {
    public List<HealthBaseCard> n(Activity activity) {
        return CardSerializeHelper.d(HealthBaseCard.CardMode.DRAG, activity);
    }

    public final int o(List<HealthBaseCard> list, HealthBaseCard healthBaseCard, int i) {
        if (bwa.a(list)) {
            return -1;
        }
        int iIndexOf = list.indexOf(healthBaseCard);
        return (iIndexOf == -1 || healthBaseCard.f().followed) ? iIndexOf : (iIndexOf - i) - 2;
    }

    public void p(List<HealthBaseCard> list) {
        if (bwa.a(list)) {
            return;
        }
        int size = new dw2().e(list, true).size();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (int i = 0; i < list.size(); i++) {
            HealthBaseCard healthBaseCard = list.get(i);
            if (healthBaseCard.i() != HomeCardDataEnum$DataType.NOT_VALID_DATA) {
                if (!healthBaseCard.f().followed) {
                    return;
                } else {
                    pqc.b().a("elementid", healthBaseCard.i()).a("datatime", Long.valueOf(jCurrentTimeMillis)).c("position1", Integer.valueOf(o(list, healthBaseCard, size)));
                }
            }
        }
    }

    public void r(List<HealthBaseCard> list) {
        f2b.c("HomeCardEditViewModel", "saveCardSort:" + new kw2().b(list));
        CardSerializeHelper.j(list);
    }
}
