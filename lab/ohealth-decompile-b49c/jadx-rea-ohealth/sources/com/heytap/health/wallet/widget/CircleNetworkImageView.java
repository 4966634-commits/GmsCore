package com.heytap.health.wallet.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatImageView;
import com.oppo.lib.common.R;

/* loaded from: classes10.dex */
public class CircleNetworkImageView extends AppCompatImageView {
    public int i;
    public int j;

    @DrawableRes
    public int k;

    public CircleNetworkImageView(Context context) {
        super(context);
        this.i = -1;
        this.j = 10;
        this.k = 0;
    }

    public final void d(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircleNetworkImageView);
        this.i = typedArrayObtainStyledAttributes.getInteger(R.styleable.CircleNetworkImageView_image_type, -1);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CircleNetworkImageView_radius, 3);
        this.k = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CircleNetworkImageView_place_holder, R.drawable.bg_placeholder);
        typedArrayObtainStyledAttributes.recycle();
    }

    public CircleNetworkImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = -1;
        this.j = 10;
        this.k = 0;
        d(context, attributeSet);
    }

    public CircleNetworkImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = -1;
        this.j = 10;
        this.k = 0;
        d(context, attributeSet);
    }
}
