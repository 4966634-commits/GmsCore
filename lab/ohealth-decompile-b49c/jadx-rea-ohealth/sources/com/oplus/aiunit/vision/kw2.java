package com.oplus.aiunit.vision;

import com.heytap.health.homecard.recycle.CardMsg;
import com.heytap.health.main.card.common.HealthBaseCard;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;

/* loaded from: classes10.dex */
public class kw2 {
    public String a(List<CardMsg> list) {
        StringBuilder sb = new StringBuilder();
        if (bwa.a(list)) {
            sb.append("List<CardMsg> is null or size == 0");
            return sb.toString();
        }
        while (true) {
            int i = 0;
            for (CardMsg cardMsg : list) {
                if (cardMsg != null) {
                    i++;
                    sb.append(cardMsg.getDataType());
                    sb.append(Consistents.CONTACT_DOS);
                    sb.append(cardMsg.getCardUiMode());
                    sb.append("  #");
                    if (i >= 3) {
                        break;
                    }
                } else {
                    sb.append("msg == null#");
                }
            }
            return sb.toString();
            sb.append("\n");
        }
    }

    public String b(List<HealthBaseCard> list) {
        StringBuilder sb = new StringBuilder();
        if (bwa.a(list)) {
            sb.append("printHealthBaseCard baseCards == null || size == 0");
            return sb.toString();
        }
        for (HealthBaseCard healthBaseCard : list) {
            if (healthBaseCard == null) {
                sb.append("card == null#");
            } else {
                sb.append("dataType:");
                sb.append(healthBaseCard.i());
                sb.append(",cardType:");
                sb.append(healthBaseCard.f());
                sb.append("#");
            }
        }
        return sb.toString();
    }
}
