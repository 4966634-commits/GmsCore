package com.heytap.health.base.base;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.rlo;

/* loaded from: classes8.dex */
public interface BaseViewSizeControl extends LifecycleOwner {
    default boolean allowViewSizeControl() {
        return true;
    }

    default void handleContentView(View view) {
        if (allowViewSizeControl()) {
            rlo.d(this, view);
        }
    }
}
