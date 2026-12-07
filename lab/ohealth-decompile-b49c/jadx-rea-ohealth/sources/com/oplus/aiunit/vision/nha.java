package com.oplus.aiunit.vision;

import java.nio.Buffer;

/* loaded from: classes4.dex */
public final class nha {
    public static void a(Buffer buffer) {
        buffer.clear();
    }

    public static void b(Buffer buffer) {
        buffer.flip();
    }

    public static void c(Buffer buffer, int i) {
        buffer.position(i);
    }
}
