package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* loaded from: classes3.dex */
public class gwp {
    public static final gwp b = new gwp();

    @Nullable
    public x3e a = null;

    @NonNull
    public static x3e a(@NonNull Context context) {
        return b.b(context);
    }

    @NonNull
    @VisibleForTesting
    public final synchronized x3e b(@NonNull Context context) {
        try {
            if (this.a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.a = new x3e(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }
}
