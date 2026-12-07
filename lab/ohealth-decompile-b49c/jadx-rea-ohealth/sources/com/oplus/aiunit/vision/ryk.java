package com.oplus.aiunit.vision;

/* loaded from: classes11.dex */
public class ryk {
    public static String a(String str, String str2) {
        String str3 = "sports_config_auto2RecordDetailsAct";
        if (str != null) {
            str3 = "sports_config_auto2RecordDetailsAct_" + str;
        }
        return (String) nei.b("heytap_health_preference_sports.xml", str3, str2);
    }

    public static void b(String str, String str2) {
        String str3 = "sports_config_auto2RecordDetailsAct";
        if (str2 != null) {
            str3 = "sports_config_auto2RecordDetailsAct_" + str2;
        }
        nei.d("heytap_health_preference_sports.xml", str3, str);
    }
}
