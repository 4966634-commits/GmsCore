package com.heytap.health.base.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.heytap.health.base.R$mipmap;
import com.oplus.aiunit.vision.oth;

/* loaded from: classes8.dex */
public class ShadowLayout extends ConstraintLayout {
    public ShadowLayout(Context context) {
        this(context, null);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setBackground(context.getResources().getDrawable(R$mipmap.lib_base_shadow_bg));
        int iA = oth.a(context, 16.0f);
        setPadding(iA, oth.a(context, 12.0f), iA, oth.a(context, 33.0f));
    }
}
