package com.heytap.health.settings.watch.widget;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes11.dex */
public class CircleImageView extends com.heytap.health.watch.watchface.view.CircleImageView {
    public CircleImageView(Context context) {
        this(context, null);
    }

    @Override // com.heytap.health.watch.watchface.view.CircleImageView, android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        setType(1);
        super.onMeasure(i, i2);
        setType(0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
