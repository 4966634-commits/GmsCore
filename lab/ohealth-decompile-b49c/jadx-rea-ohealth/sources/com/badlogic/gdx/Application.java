package com.badlogic.gdx;

import com.oplus.aiunit.vision.ul0;

/* loaded from: classes9.dex */
public interface Application {

    public enum ApplicationType {
        Android,
        Desktop,
        HeadlessDesktop,
        Applet,
        WebGL,
        iOS
    }

    Graphics X();

    void b(String str, String str2, Throwable th);

    void c(String str, String str2);

    void debug(String str, String str2);

    void error(String str, String str2);

    void error(String str, String str2, Throwable th);

    ApplicationType getType();

    ul0 q();
}
