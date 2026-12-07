package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class ij {
    @NonNull
    public static Map<String, String> a() {
        HashMap map = new HashMap(2);
        map.put("log_tag", "ac_sdk_getInfo");
        map.put("event_id", "entry");
        return Collections.unmodifiableMap(map);
    }

    @NonNull
    public static Map<String, String> b(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5) {
        HashMap map = new HashMap(7);
        map.put("log_tag", "ac_sdk_getInfo");
        map.put("event_id", "exit");
        map.put("is_info_changed", str);
        map.put("login_status", str2);
        map.put("result_id", str3);
        map.put("error_code", str4);
        map.put("error_msg", str5);
        return Collections.unmodifiableMap(map);
    }
}
