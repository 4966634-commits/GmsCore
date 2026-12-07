package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;

/* loaded from: classes9.dex */
public interface ra6 {

    public interface a {
        @Nullable
        ra6 build();
    }

    public interface b {
        boolean a(@NonNull File file);
    }

    @Nullable
    File a(nka nkaVar);

    void b(nka nkaVar, b bVar);
}
