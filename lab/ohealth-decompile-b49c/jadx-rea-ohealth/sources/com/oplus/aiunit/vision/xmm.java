package com.oplus.aiunit.vision;

import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import java.util.List;

/* loaded from: classes2.dex */
public class xmm {
    public static String a(String str) {
        SubscriptionManager subscriptionManager;
        List<SubscriptionInfo> activeSubscriptionInfoList;
        Context contextA = jf8.a();
        if (!zde.j(9, "android.permission.READ_PHONE_STATE") && (subscriptionManager = (SubscriptionManager) contextA.getSystemService("telephony_subscription_service")) != null && (activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList()) != null) {
            for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                if (TextUtils.equals(subscriptionInfo.getIccId(), str)) {
                    f2b.o("TelecomUtils", "getSubIdFromPhoneAccountId for phoneAccountId" + str + " " + subscriptionInfo.getSubscriptionId());
                    return String.valueOf(subscriptionInfo.getSubscriptionId());
                }
            }
        }
        return "";
    }
}
