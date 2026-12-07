package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class qj {
    @NonNull
    public static Map<String, String> a(@NonNull String str) {
        HashMap map = new HashMap(3);
        map.put("log_tag", "ac_sdk_refresh");
        map.put("event_id", "entry");
        map.put("login_status", str);
        return Collections.unmodifiableMap(map);
    }

    @NonNull
    public static Map<String, String> b(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        HashMap map = new HashMap(6);
        map.put("log_tag", "ac_sdk_refresh");
        map.put("event_id", "exit");
        map.put("login_status", str);
        map.put("result_id", str2);
        map.put("error_code", str3);
        map.put("error_msg", str4);
        return Collections.unmodifiableMap(map);
    }
}
