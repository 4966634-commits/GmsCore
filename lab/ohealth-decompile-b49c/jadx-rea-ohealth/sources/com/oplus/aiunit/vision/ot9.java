package com.oplus.aiunit.vision;

import java.io.Closeable;

/* loaded from: classes2.dex */
public class ot9 {
    public static void a(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                f2b.g(str, "[closeQuietly] --> " + e.getMessage());
            }
        }
    }
}
