package com.oplus.aiunit.vision;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes2.dex */
public class pt9 {
    public static void a(Closeable closeable, String str) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                hnp.b(str, "[closeQuietly] --> " + e.getMessage());
            }
        }
    }
}
