package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes9.dex */
public class qg2 {
    public static boolean a(Activity activity) {
        return activity != null && activity.isInMultiWindowMode();
    }

    public static boolean b(Context context) {
        return context.getResources().getConfiguration().screenWidthDp >= 600 && context.getResources().getConfiguration().screenHeightDp >= 900;
    }

    public static boolean c(Activity activity) {
        if (activity.getResources().getConfiguration().screenWidthDp >= 600) {
            return activity.getResources().getConfiguration().screenHeightDp >= 480 || a(activity);
        }
        return false;
    }

    public static void d(View view, Context context) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(context.getResources().getDimensionPixelOffset(com.support.sidenavigationbar.R$dimen.coui_side_pane_layout_toolbar_margin_start));
        }
    }
}
