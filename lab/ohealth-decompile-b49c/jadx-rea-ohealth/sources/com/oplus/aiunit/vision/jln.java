package com.oplus.aiunit.vision;

import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes8.dex */
public class jln {
    public static String a() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (i > 1 && i <= 5) {
                sb.append("(");
                sb.append(stackTraceElement.getClassName());
                sb.append(Consistents.CONTACT_DOS);
                sb.append(stackTraceElement.getMethodName());
                sb.append("),");
            }
            if (i > 4) {
                break;
            }
            i++;
        }
        return sb.toString();
    }

    public static boolean b() {
        return hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_AGREE_PROTOCOL, false);
    }
}
