package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes4.dex */
public interface v90 {

    public interface a {
    }

    public interface b {
        void a(int i, @Nullable Bundle bundle);
    }

    void a(@NonNull String str, @NonNull String str2, @Nullable Bundle bundle);

    void b(@NonNull String str, @NonNull String str2, @NonNull Object obj);

    @Nullable
    a c(@NonNull String str, @NonNull b bVar);
}
