package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes8.dex */
public class bc6 {
    public static int a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void b(MenuItem menuItem, int i) {
        if (!xim.z() || menuItem == null) {
            return;
        }
        menuItem.setIcon(i);
    }

    public static int c(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
