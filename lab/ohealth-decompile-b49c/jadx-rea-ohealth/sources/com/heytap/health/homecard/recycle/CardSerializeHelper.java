package com.heytap.health.homecard.recycle;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.home.homecard.CardUploadBean;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.main.card.common.HealthBaseCard;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.dw2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jln;
import com.oplus.aiunit.vision.jw2;
import com.oplus.aiunit.vision.kw2;
import com.oplus.aiunit.vision.sx2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class CardSerializeHelper {
    public static final CardSerializeKt a = CardSerializeKt.a;

    /* renamed from: com.heytap.health.homecard.recycle.CardSerializeHelper$1, reason: invalid class name */
    class AnonymousClass1 extends TypeToken<List<CardUploadBean>> {
    }

    public static boolean a(List<CardMsg> list) {
        List<CardMsg> listF = f("all_home_card_key");
        dw2 dw2Var = new dw2();
        List<CardMsg> listF2 = dw2Var.f(listF, true);
        dw2Var.c(listF2);
        List<CardMsg> listF3 = dw2Var.f(list, true);
        dw2Var.c(listF3);
        return g(listF2, listF3);
    }

    public static boolean b(List<CardMsg> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        CardMsg cardMsg = new CardMsg(HomeCardDataEnum$DataType.SUNSHINE);
        if (list.contains(cardMsg)) {
            return false;
        }
        cardMsg.setCardUiMode(HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_NOT_FOLLOWED);
        list.add(cardMsg);
        return true;
    }

    public static List<HealthBaseCard> c(List<HealthBaseCard> list) {
        if (list == null || list.size() <= 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (HealthBaseCard healthBaseCard : list) {
            if (healthBaseCard.i() == HomeCardDataEnum$DataType.NOT_VALID_DATA) {
                arrayList.add(healthBaseCard);
            }
        }
        return arrayList;
    }

    public static List<HealthBaseCard> d(HealthBaseCard.CardMode cardMode, Activity activity) {
        return e(cardMode, activity, null);
    }

    public static List<HealthBaseCard> e(HealthBaseCard.CardMode cardMode, Activity activity, MultiLayoutAdapter multiLayoutAdapter) {
        List<CardMsg> listF = f("all_home_text_msg");
        List<CardMsg> listF2 = f("all_home_card_key");
        kw2 kw2Var = new kw2();
        f2b.o("CardSerializeHelper", "getAllHomeData card msg from sp:" + kw2Var.a(listF2));
        jw2 jw2Var = new jw2();
        if (listF2 == null || listF2.isEmpty()) {
            listF2 = jw2Var.e();
            f2b.o("CardSerializeHelper", "getAllHomeData generate default cardMsgs:" + kw2Var.a(listF2));
        } else if (b(listF2)) {
            f2b.o("CardSerializeHelper", "getAllHomeData add missing sunshine card for legacy cache");
            i(listF2, false, false);
        }
        if (listF == null || listF.isEmpty()) {
            listF = jw2Var.d(listF2);
        }
        dw2 dw2Var = new dw2();
        List<CardMsg> listB = dw2Var.b(listF2);
        dw2Var.c(listB);
        f2b.o("CardSerializeHelper", "getAllHomeData after filter complicate:" + kw2Var.a(listB));
        List<CardMsg> listB2 = jw2Var.b(listF, listB);
        f2b.o("CardSerializeHelper", "getAllHomeData after handle hearing:" + kw2Var.a(listB));
        return sx2.b((FragmentActivity) activity, listB2, cardMode, multiLayoutAdapter);
    }

    public static List<CardMsg> f(String str) {
        String strT = hnh.m("card_save_sp").t(str);
        f2b.o("CardSerializeHelper", "getCardMsgFromSp caller:" + jln.a() + Consistents.CONTACT_DOS + strT);
        try {
            List<CardMsg> list = (List) new Gson().fromJson(strT, new TypeToken<List<CardMsg>>() { // from class: com.heytap.health.homecard.recycle.CardSerializeHelper.2
            }.getType());
            if (list != null && list.size() > 0) {
                Iterator<CardMsg> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().getDataType() == null) {
                        it.remove();
                    }
                }
            }
            return list;
        } catch (JsonSyntaxException unused) {
            f2b.g("CardSerializeHelper", "getCardUploadBeanFromSp json parse error!");
            return new ArrayList();
        }
    }

    public static boolean g(List<CardMsg> list, List<CardMsg> list2) {
        if (list == null && list2 == null) {
            return false;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return true;
        }
        for (int i = 0; i < list.size(); i++) {
            CardMsg cardMsg = list2.get(i);
            CardMsg cardMsg2 = list.get(i);
            if (cardMsg.getDataType() != cardMsg2.getDataType() || cardMsg.getCardUiMode() != cardMsg2.getCardUiMode()) {
                return true;
            }
        }
        return false;
    }

    public static void h(List<CardMsg> list, boolean z) {
        a.d(list, z, false);
    }

    public static void i(List<CardMsg> list, boolean z, boolean z2) {
        a.d(list, z, z2);
    }

    public static void j(List<HealthBaseCard> list) {
        a.e(list);
    }

    public static void k(List<CardUploadBean> list) {
        if (list == null) {
            f2b.g("CardSerializeHelper", "saveCardNetBeanToSp CardFollowedBean == null!");
            return;
        }
        f2b.o("CardSerializeHelper", "saveUpLoadCardMsgToSp");
        hnh.m("card_upload_sp").B("upload_card_msg", new Gson().toJson(list));
    }
}
