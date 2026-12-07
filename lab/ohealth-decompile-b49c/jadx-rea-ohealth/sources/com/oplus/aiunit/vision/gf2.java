package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes9.dex */
public class gf2 {
    public static void a(View view, int i) {
        if (view == null) {
            return;
        }
        wd2 wd2Var = new wd2(view.getContext());
        wd2Var.u(i);
        view.setBackground(new yg2(new Drawable[]{wd2Var}));
        cc2.c(view, false);
    }

    public static void b(View view, int i, boolean z) {
        if (view == null) {
            return;
        }
        view.setBackground(new ze2(view.getContext(), i, z));
    }
}
