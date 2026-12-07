package com.heytap.sports.map.ui.home;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes7.dex */
public class GpsPowerView extends View {
    public GpsPowerView(Context context) {
        super(context);
    }

    public void a(int i) {
        f2b.c("GpsPowerView", "updateGpsPower level =  + level");
        getBackground().setLevel(i);
    }

    public GpsPowerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GpsPowerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
