package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.Map;

/* loaded from: classes11.dex */
public interface no9 {
    void a(String str, String str2, Context context, long j, Object obj, Map<String, String> map);

    void b(String str, String str2, Context context, Map<String, String> map);

    default long c(long j) {
        return System.currentTimeMillis() - j;
    }

    long getStartTime();
}
