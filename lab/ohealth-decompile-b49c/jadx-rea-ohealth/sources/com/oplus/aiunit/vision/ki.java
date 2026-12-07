package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class ki {
    @NonNull
    public static Map<String, String> a() {
        HashMap map = new HashMap(2);
        map.put("log_tag", "ac_opencore_getV1Token");
        map.put("event_id", "entry");
        return Collections.unmodifiableMap(map);
    }

    @NonNull
    public static Map<String, String> b(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        HashMap map = new HashMap(5);
        map.put("log_tag", "ac_opensdk_getV1Token");
        map.put("event_id", "exit");
        map.put("result_id", str);
        map.put("error_code", str2);
        map.put("error_msg", str3);
        return Collections.unmodifiableMap(map);
    }

    @NonNull
    public static Map<String, String> c(@NonNull String str) {
        HashMap map = new HashMap(3);
        map.put("log_tag", "ac_opencore_getV1Token");
        map.put("event_id", "token_type");
        map.put("has_account_token", str);
        return Collections.unmodifiableMap(map);
    }
}
