package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class li {
    @NonNull
    public static Map<String, String> a(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        HashMap map = new HashMap(6);
        map.put("log_tag", "ac_opencore_login_web");
        map.put("event_id", "login_process_end");
        map.put("scene", str);
        map.put("result_id", str2);
        map.put("error_code", str3);
        map.put("error_msg", str4);
        return Collections.unmodifiableMap(map);
    }

    @NonNull
    public static Map<String, String> b(@NonNull String str) {
        HashMap map = new HashMap(3);
        map.put("log_tag", "ac_opencore_login_web");
        map.put("event_id", "login_process_start");
        map.put("scene", str);
        return Collections.unmodifiableMap(map);
    }

    @NonNull
    public static Map<String, String> c(@NonNull String str) {
        HashMap map = new HashMap(3);
        map.put("log_tag", "ac_opencore_login_web");
        map.put("event_id", TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
        map.put("scene", str);
        return Collections.unmodifiableMap(map);
    }

    @NonNull
    public static Map<String, String> d(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        HashMap map = new HashMap(5);
        map.put("log_tag", "ac_opencore_login_web");
        map.put("event_id", "result");
        map.put("result_id", str);
        map.put("error_code", str2);
        map.put("error_msg", str3);
        return Collections.unmodifiableMap(map);
    }
}
