package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes7.dex */
public interface mu6 extends Closeable {
    @Nullable
    String a();

    @Nullable
    String c();

    @NonNull
    InputStream d() throws IOException;

    boolean isSuccessful();
}
