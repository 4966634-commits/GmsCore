package com.oplus.aiunit.vision;

import com.oplus.wearable.linkservice.sdk.Node;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class nvc {
    public static Map<String, Node> a = new HashMap(4);

    public static Node a(String str, String str2, String str3) {
        gp4.a("NodeUtil", "[obtainNode] --> deviceModel:" + str);
        return fuc.a(str).J2(str2, str3);
    }
}
