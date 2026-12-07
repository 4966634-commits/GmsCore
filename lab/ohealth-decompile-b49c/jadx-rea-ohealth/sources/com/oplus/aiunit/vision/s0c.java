package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public class s0c {
    public static void a(long j) {
        b(j, null);
    }

    public static void b(long j, String str) {
        String str2 = "menstrual_symptom_config_notify_symptom_notify_time";
        if (str != null) {
            str2 = "menstrual_symptom_config_notify_symptom_notify_time_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Long.valueOf(j));
    }
}
