package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class ni {
    @NonNull
    public static Map<String, String> a(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        HashMap map = new HashMap(5);
        map.put("log_tag", "ac_opencore_oauth_code_net");
        map.put("event_id", TtmlNode.END);
        map.put("result_id", str);
        map.put("error_code", str2);
        map.put("error_msg", str3);
        return Collections.unmodifiableMap(map);
    }

    @NonNull
    public static Map<String, String> b(@NonNull String str) {
        HashMap map = new HashMap(3);
        map.put("log_tag", "ac_opencore_oauth_code_net");
        map.put("event_id", TtmlNode.START);
        map.put("scope", str);
        return Collections.unmodifiableMap(map);
    }
}
