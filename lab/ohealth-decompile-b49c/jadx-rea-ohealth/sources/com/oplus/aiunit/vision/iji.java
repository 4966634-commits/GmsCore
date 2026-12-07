package com.oplus.aiunit.vision;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.annotation.ColorInt;

/* loaded from: classes7.dex */
public class iji extends PorterDuffColorFilter {
    public iji(@ColorInt int i) {
        super(i, PorterDuff.Mode.SRC_ATOP);
    }
}
