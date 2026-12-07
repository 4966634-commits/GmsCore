package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.IInterface;
import androidx.annotation.NonNull;
import java.io.PrintWriter;

/* loaded from: classes7.dex */
public interface vo9<T extends IInterface> {
    void a(@NonNull Context context);

    void b(@NonNull Context context);

    @NonNull
    T c();

    default void dump(@NonNull PrintWriter printWriter, String[] strArr) {
    }
}
