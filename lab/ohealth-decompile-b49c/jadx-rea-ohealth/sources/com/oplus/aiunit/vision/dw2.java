package com.oplus.aiunit.vision;

import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.homecard.recycle.CardMsg;
import com.heytap.health.main.card.common.HealthBaseCard;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes10.dex */
public class dw2 {
    public static EnumMap<HomeCardDataEnum$DataType, Integer> d(List<CardMsg> list) {
        if (bwa.a(list)) {
            return null;
        }
        EnumMap<HomeCardDataEnum$DataType, Integer> enumMap = new EnumMap<>(HomeCardDataEnum$DataType.class);
        for (CardMsg cardMsg : list) {
            if (cardMsg.getDataType() != null) {
                if (enumMap.containsKey(cardMsg.getDataType())) {
                    Integer num = enumMap.get(cardMsg.getDataType());
                    enumMap.put((EnumMap<HomeCardDataEnum$DataType, Integer>) cardMsg.getDataType(), (HomeCardDataEnum$DataType) Integer.valueOf(num != null ? 1 + num.intValue() : 1));
                } else {
                    enumMap.put((EnumMap<HomeCardDataEnum$DataType, Integer>) cardMsg.getDataType(), (HomeCardDataEnum$DataType) 1);
                }
            }
        }
        return enumMap;
    }

    public final void a(List<CardMsg> list) {
        f2b.o("HomeCardFilterWorker", "filterCervicalSpineCard");
        if (xim.F()) {
            return;
        }
        f2b.o("HomeCardFilterWorker", "filterUnusedCard notOppoBrand");
        int iIndexOf = list.indexOf(new CardMsg(HomeCardDataEnum$DataType.CERVICAL_SPINE));
        if (iIndexOf != -1) {
            f2b.o("HomeCardFilterWorker", "filterUnusedCard remove CERVICAL_SPINE");
            list.remove(iIndexOf);
        }
    }

    public List<CardMsg> b(List<CardMsg> list) {
        Integer num;
        EnumMap<HomeCardDataEnum$DataType, Integer> enumMapD = d(list);
        if (enumMapD == null) {
            return list;
        }
        ListIterator<CardMsg> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            CardMsg cardMsgPrevious = listIterator.previous();
            if (enumMapD.containsKey(cardMsgPrevious.getDataType()) && (num = enumMapD.get(cardMsgPrevious.getDataType())) != null && num.intValue() > 1) {
                listIterator.remove();
                enumMapD.put((EnumMap<HomeCardDataEnum$DataType, Integer>) cardMsgPrevious.getDataType(), (HomeCardDataEnum$DataType) Integer.valueOf(num.intValue() - 1));
            }
        }
        return list;
    }

    public void c(List<CardMsg> list) {
        f2b.o("HomeCardFilterWorker", "filterUnusedCard");
        a(list);
    }

    public List<HealthBaseCard> e(List<HealthBaseCard> list, boolean z) {
        if (list == null || list.size() <= 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (HealthBaseCard healthBaseCard : list) {
            if (z && healthBaseCard.f().followed) {
                arrayList.add(healthBaseCard);
            } else if (!z && !healthBaseCard.f().followed && healthBaseCard.i() != HomeCardDataEnum$DataType.NOT_VALID_DATA) {
                arrayList.add(healthBaseCard);
            }
        }
        return arrayList;
    }

    public List<CardMsg> f(List<CardMsg> list, boolean z) {
        if (list == null || list.size() <= 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (CardMsg cardMsg : list) {
            if (z && cardMsg.getCardUiMode().followed) {
                arrayList.add(cardMsg);
            } else if (!z && !cardMsg.getCardUiMode().followed && cardMsg.getDataType() != HomeCardDataEnum$DataType.NOT_VALID_DATA) {
                arrayList.add(cardMsg);
            }
        }
        return arrayList;
    }
}
