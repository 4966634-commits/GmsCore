package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class hc8 {
    public static boolean a = false;
    public static boolean b;

    public static synchronized void a() {
        if (b) {
            return;
        }
        if (a) {
            return;
        }
        new com.badlogic.gdx.utils.m().e("gdx");
        b = true;
    }
}
