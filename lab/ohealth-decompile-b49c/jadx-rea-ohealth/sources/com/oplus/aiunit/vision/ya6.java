package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class ya6 {
    public static dp8 a(dp8 dp8Var) {
        return b(dp8Var) ? dp8.a(dp8Var.d(), dp8Var.c(), 70.0d) : dp8Var;
    }

    public static boolean b(dp8 dp8Var) {
        return ((((double) Math.round(dp8Var.d())) > 90.0d ? 1 : (((double) Math.round(dp8Var.d())) == 90.0d ? 0 : -1)) >= 0 && (((double) Math.round(dp8Var.d())) > 111.0d ? 1 : (((double) Math.round(dp8Var.d())) == 111.0d ? 0 : -1)) <= 0) && ((((double) Math.round(dp8Var.c())) > 16.0d ? 1 : (((double) Math.round(dp8Var.c())) == 16.0d ? 0 : -1)) > 0) && ((((double) Math.round(dp8Var.e())) > 65.0d ? 1 : (((double) Math.round(dp8Var.e())) == 65.0d ? 0 : -1)) < 0);
    }
}
