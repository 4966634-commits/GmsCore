package com.oplus.aiunit.vision;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes7.dex */
public class qt9 {
    public static void a(Closeable closeable, String str) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                n75.c(str, "[closeQuietly] --> " + e.getMessage());
            }
        }
    }
}
