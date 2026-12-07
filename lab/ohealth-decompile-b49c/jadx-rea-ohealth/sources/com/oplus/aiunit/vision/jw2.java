package com.oplus.aiunit.vision;

import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.homecard.constant.HomeCardDataEnum$SpanNum;
import com.heytap.health.homecard.constant.HomeCardDataEnum$TextOneSpanStyle;
import com.heytap.health.homecard.recycle.CardMsg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;

/* loaded from: classes10.dex */
public class jw2 {
    public List<CardMsg> b(List<CardMsg> list, List<CardMsg> list2) {
        if (list == null || list.size() <= 0) {
            return list2 != null ? list2 : new ArrayList();
        }
        if (list2 == null || list2.size() <= 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        arrayList.add(list.get(0));
        list.remove(0);
        for (CardMsg cardMsg : list2) {
            if (cardMsg.getCardUiMode().followed || z) {
                arrayList.add(cardMsg);
            } else {
                if (!bwa.a(list)) {
                    arrayList.addAll(list);
                }
                arrayList.add(cardMsg);
                z = true;
            }
        }
        if (!z && !bwa.a(list)) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public List<CardMsg> c() {
        ArrayList arrayList = new ArrayList();
        HomeCardDataEnum$DataType homeCardDataEnum$DataType = HomeCardDataEnum$DataType.NOT_VALID_DATA;
        HomeCardDataEnum$CardUiMode homeCardDataEnum$CardUiMode = HomeCardDataEnum$CardUiMode.TEXT_ONE_LINE;
        arrayList.add(new CardMsg(homeCardDataEnum$DataType, homeCardDataEnum$CardUiMode, HomeCardDataEnum$TextOneSpanStyle.TITLE, 0, ""));
        arrayList.add(new CardMsg(homeCardDataEnum$DataType, homeCardDataEnum$CardUiMode, HomeCardDataEnum$TextOneSpanStyle.TIPS, 0, ""));
        arrayList.add(new CardMsg(homeCardDataEnum$DataType, homeCardDataEnum$CardUiMode, HomeCardDataEnum$TextOneSpanStyle.SECOND_TITLE, 0, ""));
        return arrayList;
    }

    public List<CardMsg> d(List<CardMsg> list) {
        if (bwa.a(list)) {
            return c();
        }
        List<CardMsg> listH = h(list, true);
        List<CardMsg> listH2 = h(list, false);
        if (!bwa.a(listH) && !bwa.a(listH2)) {
            return c();
        }
        ArrayList arrayList = new ArrayList();
        HomeCardDataEnum$DataType homeCardDataEnum$DataType = HomeCardDataEnum$DataType.NOT_VALID_DATA;
        HomeCardDataEnum$CardUiMode homeCardDataEnum$CardUiMode = HomeCardDataEnum$CardUiMode.TEXT_ONE_LINE;
        arrayList.add(new CardMsg(homeCardDataEnum$DataType, homeCardDataEnum$CardUiMode, HomeCardDataEnum$TextOneSpanStyle.TITLE, 0, ""));
        if (bwa.a(listH)) {
            arrayList.add(new CardMsg(homeCardDataEnum$DataType, homeCardDataEnum$CardUiMode, HomeCardDataEnum$TextOneSpanStyle.CONTENT, 0, ""));
            arrayList.add(new CardMsg(homeCardDataEnum$DataType, homeCardDataEnum$CardUiMode, HomeCardDataEnum$TextOneSpanStyle.TIPS, 0, ""));
            arrayList.add(new CardMsg(homeCardDataEnum$DataType, homeCardDataEnum$CardUiMode, HomeCardDataEnum$TextOneSpanStyle.SECOND_TITLE, 0, ""));
        } else if (bwa.a(listH2)) {
            arrayList.add(new CardMsg(homeCardDataEnum$DataType, homeCardDataEnum$CardUiMode, HomeCardDataEnum$TextOneSpanStyle.TIPS, 0, ""));
            arrayList.add(new CardMsg(homeCardDataEnum$DataType, homeCardDataEnum$CardUiMode, HomeCardDataEnum$TextOneSpanStyle.SECOND_TITLE, 0, ""));
            arrayList.add(new CardMsg(homeCardDataEnum$DataType, homeCardDataEnum$CardUiMode, HomeCardDataEnum$TextOneSpanStyle.SECOND_CONTENT, 0, ""));
        }
        return bwa.a(arrayList) ? c() : arrayList;
    }

    public List<CardMsg> e() {
        List<CardMsg> listF = f();
        Collections.sort(listF, Comparator.comparingInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.iw2
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((CardMsg) obj).getDataType().unbindSort;
            }
        }));
        for (CardMsg cardMsg : listF) {
            cardMsg.setCardUiMode(g(cardMsg, cardMsg.getDataType().noDeviceFollowed));
        }
        new dw2().c(listF);
        return i(listF);
    }

    public final List<CardMsg> f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.DAILY_ACTIVITY));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.HEART_RATE));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.SLEEP));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.HRV));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.BLOOD_OX));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.SPORT_RECORD));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.CARDIOVASCULAR));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.ECG));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.WRIST_TEMPERATURE));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.CALORIE));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.STEP));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.MENSTRUAL_PERIOD));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.RELAX));
        if (xim.E() || xim.C() || xim.I()) {
            arrayList.add(new CardMsg(HomeCardDataEnum$DataType.CERVICAL_SPINE));
        }
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.STRESS));
        arrayList.add(new CardMsg(HomeCardDataEnum$DataType.SUNSHINE));
        return arrayList;
    }

    public HomeCardDataEnum$CardUiMode g(CardMsg cardMsg, boolean z) {
        return cardMsg.getDataType().spanNum == HomeCardDataEnum$SpanNum.ONE_LINE ? z ? HomeCardDataEnum$CardUiMode.CARD_ONE_LINE_FOLLOWED : HomeCardDataEnum$CardUiMode.CARD_ONE_LINE_NOT_FOLLOWED : z ? HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_FOLLOWED : HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_NOT_FOLLOWED;
    }

    public final List<CardMsg> h(List<CardMsg> list, boolean z) {
        if (bwa.a(list)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (CardMsg cardMsg : list) {
            if (cardMsg != null && cardMsg.getCardUiMode().followed == z) {
                arrayList.add(cardMsg);
            }
        }
        return arrayList;
    }

    public List<CardMsg> i(List<CardMsg> list) {
        try {
            List<CardMsg> listH = h(list, true);
            listH.addAll(h(list, false));
            return listH;
        } catch (UnsupportedOperationException unused) {
            return list;
        }
    }
}
