package com.heytap.health.hr.jni;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes10.dex */
public interface HrLogListener {
    void debug(String str);

    void error(String str);

    void info(String str);
}
