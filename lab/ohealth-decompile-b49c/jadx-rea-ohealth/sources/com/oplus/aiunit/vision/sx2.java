package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.home.homecard.CardConstant;
import com.heytap.health.home.homecard.CardUploadBean;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.homecard.recycle.CardMsg;
import com.heytap.health.main.card.common.HealthBaseCard;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class sx2 {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[CardConstant.values().length];
            b = iArr;
            try {
                iArr[CardConstant.CALORIE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[CardConstant.SLEEP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[CardConstant.RELAX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[CardConstant.STEP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[CardConstant.SPORT_RECORD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[CardConstant.ECG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[CardConstant.STRESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[CardConstant.BLOOD_OX.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[CardConstant.HEART_RATE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[CardConstant.CARDIOVASCULAR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[CardConstant.CERVICAL_SPINE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[CardConstant.DAILY_ACTIVITY.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[CardConstant.HRV.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[CardConstant.WRIST_TEMPERATURE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[CardConstant.MENSTRUAL_PERIOD.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[CardConstant.SUNSHINE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            int[] iArr2 = new int[HomeCardDataEnum$DataType.values().length];
            a = iArr2;
            try {
                iArr2[HomeCardDataEnum$DataType.NOT_VALID_DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[HomeCardDataEnum$DataType.ECG.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[HomeCardDataEnum$DataType.STEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[HomeCardDataEnum$DataType.RELAX.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[HomeCardDataEnum$DataType.SLEEP.ordinal()] = 5;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[HomeCardDataEnum$DataType.SPORT_RECORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[HomeCardDataEnum$DataType.STRESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[HomeCardDataEnum$DataType.CALORIE.ordinal()] = 8;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[HomeCardDataEnum$DataType.BLOOD_OX.ordinal()] = 9;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[HomeCardDataEnum$DataType.HEART_RATE.ordinal()] = 10;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[HomeCardDataEnum$DataType.DAILY_ACTIVITY.ordinal()] = 11;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                a[HomeCardDataEnum$DataType.CARDIOVASCULAR.ordinal()] = 12;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                a[HomeCardDataEnum$DataType.CERVICAL_SPINE.ordinal()] = 13;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                a[HomeCardDataEnum$DataType.MENSTRUAL_PERIOD.ordinal()] = 14;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                a[HomeCardDataEnum$DataType.WRIST_TEMPERATURE.ordinal()] = 15;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                a[HomeCardDataEnum$DataType.HRV.ordinal()] = 16;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                a[HomeCardDataEnum$DataType.SUNSHINE.ordinal()] = 17;
            } catch (NoSuchFieldError unused33) {
            }
        }
    }

    public static HealthBaseCard a(FragmentActivity fragmentActivity, CardMsg cardMsg, HealthBaseCard.CardMode cardMode, MultiLayoutAdapter multiLayoutAdapter) {
        if (cardMsg.getDataType() == null) {
            f2b.g("HomeCardTypeTransfer", "has no this card dataType");
            return null;
        }
        switch (a.a[cardMsg.getDataType().ordinal()]) {
            case 1:
                if (cardMsg.getCardUiMode() != HomeCardDataEnum$CardUiMode.TEXT_ONE_LINE) {
                    break;
                } else {
                    break;
                }
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            default:
                f2b.g("HomeCardTypeTransfer", "getCardFromDataType cardMsg:" + cardMsg.toString());
                break;
        }
        return null;
    }

    public static List<HealthBaseCard> b(FragmentActivity fragmentActivity, List<CardMsg> list, HealthBaseCard.CardMode cardMode, MultiLayoutAdapter multiLayoutAdapter) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            CardMsg cardMsg = list.get(i);
            HealthBaseCard healthBaseCardA = a(fragmentActivity, cardMsg, cardMode, multiLayoutAdapter);
            if (healthBaseCardA != null && cardMsg.getDataType() != null) {
                healthBaseCardA.z(i);
                healthBaseCardA.x(cardMsg.getCardUiMode());
                healthBaseCardA.y(cardMsg.getDataType());
                if (healthBaseCardA instanceof g7n) {
                    ((g7n) healthBaseCardA).C(cardMsg.getStyle());
                }
                arrayList.add(healthBaseCardA);
            }
        }
        return arrayList;
    }

    public static List<CardUploadBean> c(List<CardMsg> list) {
        if (list == null || list.size() <= 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        for (CardMsg cardMsg : list) {
            if (cardMsg.getDataType() != null && cardMsg.getCardUiMode().followed) {
                arrayList.add(new CardUploadBean(String.valueOf(cardMsg.getDataType().netCardCode), i));
                i++;
            }
        }
        return arrayList;
    }

    public static List<CardMsg> d(List<HealthBaseCard> list) {
        if (list == null || list.size() <= 0) {
            return new ArrayList();
        }
        f2b.o("HomeCardTypeTransfer", "transUiCommonCardToMsg:" + new kw2().b(list));
        ArrayList arrayList = new ArrayList();
        for (HealthBaseCard healthBaseCard : list) {
            if (healthBaseCard.i() != null) {
                CardMsg cardMsg = new CardMsg();
                cardMsg.setCardUiMode(healthBaseCard.f());
                cardMsg.setDataType(healthBaseCard.i());
                cardMsg.setClassName(healthBaseCard.getClass().getName());
                if (healthBaseCard instanceof g7n) {
                    cardMsg.setStyle(((g7n) healthBaseCard).B());
                }
                arrayList.add(cardMsg);
            }
        }
        return arrayList;
    }
}
