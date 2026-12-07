package com.oplus.aiunit.vision;

import com.heytap.wearable.clock.ClockMsg;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes7.dex */
public class ka3 {

    public static class a {
        public static final ka3 a = new ka3();
    }

    public static ka3 a() {
        return a.a;
    }

    public void b(int i, String str) {
        ClockMsg.OOBELanguageSync.Builder builderNewBuilder = ClockMsg.OOBELanguageSync.newBuilder();
        if (str == null) {
            str = "";
        }
        lo4.deviceMultiple.messageApi.j(lo4.managerApi.m(), new MessageEvent(10, i, builderNewBuilder.setOobeSyncLanguage(str).setClockVersion(nf8.c(jf8.a()) ? 1 : 0).build().toByteArray()));
    }

    public ka3() {
    }
}
