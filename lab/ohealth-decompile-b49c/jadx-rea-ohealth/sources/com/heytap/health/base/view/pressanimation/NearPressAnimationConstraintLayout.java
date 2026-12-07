package com.heytap.health.base.view.pressanimation;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.aiunit.vision.fv9;

/* loaded from: classes8.dex */
public class NearPressAnimationConstraintLayout extends ConstraintLayout implements fv9 {
    public NearPressAnimationConstraintLayout(@NonNull Context context) {
        this(context, null);
    }

    public NearPressAnimationConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NearPressAnimationConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(this);
    }
}
