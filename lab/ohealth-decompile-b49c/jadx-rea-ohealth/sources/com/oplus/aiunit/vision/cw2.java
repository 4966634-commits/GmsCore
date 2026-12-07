package com.oplus.aiunit.vision;

import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.homecard.constant.HomeCardDataEnum$SpanNum;
import com.heytap.health.homecard.recycle.CardMsg;
import com.heytap.health.homecard.recycle.CardSerializeHelper;
import com.heytap.health.main.card.common.HealthBaseCard;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public class cw2<T> {
    public List<CardMsg> a(List<CardMsg> list) {
        f2b.g("HomeCardFillWorker", "====== doFillMsg ======:" + jln.a());
        kw2 kw2Var = new kw2();
        f2b.o("HomeCardFillWorker", "beforeMsg:" + kw2Var.a(list));
        cw2 cw2Var = new cw2();
        dw2 dw2Var = new dw2();
        boolean z = true;
        List<CardMsg> listF = dw2Var.f(list, true);
        List<CardMsg> listF2 = dw2Var.f(list, false);
        int[] iArrE = cw2Var.e(listF, listF.size(), true);
        if (cw2Var.g(list, iArrE)) {
            Collections.swap(listF, iArrE[0], iArrE[1]);
        } else {
            z = false;
        }
        f2b.g("HomeCardFillWorker", "======================================");
        f2b.o("HomeCardFillWorker", "afterMsg:" + kw2Var.a(list));
        listF.addAll(listF2);
        if (z) {
            f2b.o("HomeCardFillWorker", "after fill,msg has changed,save fillCardMsg and upload");
            CardSerializeHelper.k(sx2.c(listF));
        }
        return listF;
    }

    public final int b(List<T> list, int i) {
        HomeCardDataEnum$DataType dataType;
        HomeCardDataEnum$CardUiMode cardUiMode;
        if (bwa.a(list)) {
            return -1;
        }
        HomeCardDataEnum$CardUiMode homeCardDataEnum$CardUiMode = null;
        HomeCardDataEnum$DataType homeCardDataEnum$DataType = null;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            T t = list.get(i3);
            if (t instanceof HealthBaseCard) {
                HealthBaseCard healthBaseCard = (HealthBaseCard) t;
                dataType = healthBaseCard.i();
                cardUiMode = healthBaseCard.f();
            } else {
                if (t instanceof CardMsg) {
                    CardMsg cardMsg = (CardMsg) t;
                    dataType = cardMsg.getDataType();
                    cardUiMode = cardMsg.getCardUiMode();
                }
                if (homeCardDataEnum$CardUiMode == null || homeCardDataEnum$DataType == null) {
                    break;
                }
                HomeCardDataEnum$SpanNum homeCardDataEnum$SpanNum = homeCardDataEnum$CardUiMode.span;
                if (homeCardDataEnum$SpanNum == HomeCardDataEnum$SpanNum.ONE_LINE) {
                    if (i2 % 2 != 0) {
                        f2b.c("HomeCardFillWorker", "littleCardNum:" + i2 + "find empty pos:" + i3 + ",cardName:" + homeCardDataEnum$DataType);
                        return i3;
                    }
                    i2 = 0;
                }
                i2 += homeCardDataEnum$SpanNum == HomeCardDataEnum$SpanNum.HALF_LINE ? 1 : 0;
            }
            HomeCardDataEnum$CardUiMode homeCardDataEnum$CardUiMode2 = cardUiMode;
            homeCardDataEnum$DataType = dataType;
            homeCardDataEnum$CardUiMode = homeCardDataEnum$CardUiMode2;
            if (homeCardDataEnum$CardUiMode == null) {
                break;
            }
            break;
            break;
        }
        return -1;
    }

    public final int c(List<T> list, int i, int i2, boolean z) {
        HomeCardDataEnum$CardUiMode cardUiMode;
        HomeCardDataEnum$CardUiMode cardUiMode2;
        if (!bwa.a(list) && i2 <= i) {
            int iD = d(list, i2, true);
            int iD2 = d(list, i2, false);
            Object obj = list.get(f(list, iD));
            Object obj2 = list.get(f(list, iD2));
            f2b.c("HomeCardFillWorker", "findJumpPos before:" + obj + ",after:" + obj2);
            if ((obj instanceof HealthBaseCard) && (obj2 instanceof HealthBaseCard)) {
                cardUiMode = ((HealthBaseCard) obj).f();
                cardUiMode2 = ((HealthBaseCard) obj2).f();
            } else if ((obj instanceof CardMsg) && (obj2 instanceof CardMsg)) {
                cardUiMode = ((CardMsg) obj).getCardUiMode();
                cardUiMode2 = ((CardMsg) obj2).getCardUiMode();
            } else {
                cardUiMode = null;
                cardUiMode2 = null;
            }
            if (cardUiMode != null && cardUiMode2 != null) {
                boolean z2 = z && cardUiMode2.span == HomeCardDataEnum$SpanNum.HALF_LINE && h(list, i2 + 1);
                boolean z3 = !z && cardUiMode.span == HomeCardDataEnum$SpanNum.HALF_LINE && h(list, i2 - 1);
                if (z2) {
                    return f(list, iD2);
                }
                if (z3) {
                    return f(list, iD);
                }
                if (h(list, iD2)) {
                    return f(list, iD2);
                }
                if (h(list, iD)) {
                    return f(list, iD);
                }
            }
        }
        return -1;
    }

    public final int d(List<T> list, int i, boolean z) {
        if (list == null) {
            return -1;
        }
        while (i >= 0 && i < list.size()) {
            T t = list.get(i);
            if (((t instanceof HealthBaseCard) && ((HealthBaseCard) t).f().span == HomeCardDataEnum$SpanNum.HALF_LINE) || ((t instanceof CardMsg) && ((CardMsg) t).getCardUiMode().span == HomeCardDataEnum$SpanNum.HALF_LINE)) {
                return i;
            }
            i += z ? -1 : 1;
        }
        return -1;
    }

    public int[] e(List<T> list, int i, boolean z) {
        int iB = b(list, i);
        return new int[]{iB, c(list, i, iB, z)};
    }

    public final int f(List<T> list, int i) {
        return Math.min(list.size() - 1, Math.max(i, 0));
    }

    public boolean g(List<T> list, int[] iArr) {
        return iArr != null && iArr.length == 2 && !bwa.a(list) && h(list, iArr[0]) && h(list, iArr[1]);
    }

    public final boolean h(List<T> list, int i) {
        return i >= 0 && i < list.size();
    }
}
