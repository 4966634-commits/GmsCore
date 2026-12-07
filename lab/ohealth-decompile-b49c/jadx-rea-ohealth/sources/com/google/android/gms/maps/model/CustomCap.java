package com.google.android.gms.maps.model;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.fm1;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class CustomCap extends Cap {

    @NonNull
    public final fm1 bitmapDescriptor;
    public final float refWidth;

    public CustomCap(@NonNull fm1 fm1Var) {
        this(fm1Var, 10.0f);
    }

    @Override // com.google.android.gms.maps.model.Cap
    @NonNull
    public String toString() {
        return "[CustomCap: bitmapDescriptor=" + String.valueOf(this.bitmapDescriptor) + " refWidth=" + this.refWidth + "]";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomCap(@NonNull fm1 fm1Var, float f) {
        fm1 fm1Var2 = (fm1) ise.m(fm1Var, "bitmapDescriptor must not be null");
        if (f <= 0.0f) {
            throw new IllegalArgumentException("refWidth must be positive");
        }
        super(fm1Var2, f);
        this.bitmapDescriptor = fm1Var;
        this.refWidth = f;
    }
}
