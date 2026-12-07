package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes9.dex */
public abstract class sun implements Closeable, AutoCloseable {

    public interface a {
        a a(Context context);

        sun build();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        h().close();
    }

    public abstract o07 h();

    public abstract run v();
}
