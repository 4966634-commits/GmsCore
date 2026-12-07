package com.oplus.aiunit.vision;

import android.graphics.Rect;
import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public interface kre extends pre {
    int getBarrierDirection();

    @NonNull
    Rect getDisplayFrame();

    @NonNull
    Rect getOutsets();

    boolean getPopupMenuRuleEnabled();

    int getType();
}
