package com.google.android.gms.maps;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.hpq;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public class StreetViewPanoramaView extends FrameLayout {
    public final hpq i;

    public StreetViewPanoramaView(@NonNull Context context) {
        super((Context) ise.m(context, "context must not be null"));
        this.i = new hpq(this, context, null);
    }

    public StreetViewPanoramaView(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super((Context) ise.m(context, "context must not be null"), attributeSet);
        this.i = new hpq(this, context, null);
    }

    public StreetViewPanoramaView(@NonNull Context context, @NonNull AttributeSet attributeSet, int i) {
        super((Context) ise.m(context, "context must not be null"), attributeSet, i);
        this.i = new hpq(this, context, null);
    }
}
