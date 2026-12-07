package com.oplus.aiunit.vision;

import android.media.Image;

/* loaded from: classes4.dex */
public final class bsq {
    public final Image a;

    public bsq(Image image) {
        this.a = image;
    }

    public final Image a() {
        return this.a;
    }

    public final Image.Plane[] b() {
        return this.a.getPlanes();
    }
}
