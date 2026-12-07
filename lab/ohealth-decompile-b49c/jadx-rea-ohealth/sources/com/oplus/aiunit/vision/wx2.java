package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes9.dex */
public interface wx2 {
    Drawable getCardBackground();

    View getCardView();

    boolean getPreventCornerOverlap();

    boolean getUseCompatPadding();

    void setCardBackground(Drawable drawable);

    void setShadowPadding(int i, int i2, int i3, int i4);
}
