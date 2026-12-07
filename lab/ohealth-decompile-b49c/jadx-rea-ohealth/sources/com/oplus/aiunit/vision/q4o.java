package com.oplus.aiunit.vision;

import android.net.UrlQuerySanitizer;
import android.text.TextUtils;

/* loaded from: classes12.dex */
public class q4o {
    public UrlQuerySanitizer a;

    public q4o(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a = new UrlQuerySanitizer(str);
    }

    public static q4o b(String str) {
        return new q4o(str);
    }

    public String a(String str) {
        UrlQuerySanitizer urlQuerySanitizer = this.a;
        return urlQuerySanitizer != null ? urlQuerySanitizer.getValue(str) : "";
    }
}
