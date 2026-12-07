package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public final class tv0 {

    @Nullable
    public static volatile py1 a;

    public static boolean a(py1 py1Var) {
        if (py1Var == null) {
            throw new NullPointerException("defaultChecker == null");
        }
        py1 py1Var2 = a;
        try {
            return py1Var2 == null ? py1Var.getAsBoolean() : py1Var2.getAsBoolean();
        } catch (Throwable th) {
            throw u17.a(th);
        }
    }
}
