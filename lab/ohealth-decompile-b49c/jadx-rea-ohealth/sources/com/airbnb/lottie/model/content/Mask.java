package com.airbnb.lottie.model.content;

import com.oplus.aiunit.vision.md0;
import com.oplus.aiunit.vision.wd0;

/* loaded from: classes9.dex */
public class Mask {
    public final MaskMode a;
    public final wd0 b;
    public final md0 c;
    public final boolean d;

    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(MaskMode maskMode, wd0 wd0Var, md0 md0Var, boolean z) {
        this.a = maskMode;
        this.b = wd0Var;
        this.c = md0Var;
        this.d = z;
    }

    public MaskMode a() {
        return this.a;
    }

    public wd0 b() {
        return this.b;
    }

    public md0 c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }
}
