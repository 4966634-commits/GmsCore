package com.oplus.aiunit.vision;

import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

/* loaded from: classes3.dex */
public abstract class r1r {
    public static r1r a = new e2r();

    public static synchronized r1r a() {
        return a;
    }

    public abstract URLConnection b(URL url, String str) throws IOException;
}
