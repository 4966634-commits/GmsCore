package com.oplus.aiunit.vision;

import android.app.Activity;

/* loaded from: classes8.dex */
public interface z61 {
    default void finishToMoveBack(Activity activity) {
        if (activity.getIntent() == null || activity.getIntent().getStringExtra("moveToBack") == null || !activity.getIntent().getStringExtra("moveToBack").equals("0")) {
            return;
        }
        activity.moveTaskToBack(true);
    }
}
