package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes9.dex */
public interface h5b extends Closeable {
    @Nullable
    String a();

    @Nullable
    String c();

    @NonNull
    InputStream d() throws IOException;

    boolean isSuccessful();
}
