package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public interface vta {
    @Nullable
    Activity A();

    void B(@NonNull String str, @NonNull sta staVar);

    @Nullable
    <T extends sta> T m(@NonNull String str, @NonNull Class<T> cls);

    void startActivityForResult(@NonNull Intent intent, int i);
}
