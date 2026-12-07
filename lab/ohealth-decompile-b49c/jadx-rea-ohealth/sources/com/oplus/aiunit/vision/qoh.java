package com.oplus.aiunit.vision;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes8.dex */
public class qoh {
    public static void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                f2b.h("SafeCloser", e.getMessage(), e);
            }
        }
    }
}
