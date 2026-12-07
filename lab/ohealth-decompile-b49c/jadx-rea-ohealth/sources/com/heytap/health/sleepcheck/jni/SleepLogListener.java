package com.heytap.health.sleepcheck.jni;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes11.dex */
public interface SleepLogListener {
    void debug(String str);

    void error(String str);

    void info(String str);
}
