package com.oplus.anim.model.content;

import com.oplus.aiunit.vision.ld0;
import com.oplus.aiunit.vision.vd0;

/* loaded from: classes7.dex */
public class Mask {
    public final MaskMode a;
    public final vd0 b;
    public final ld0 c;
    public final boolean d;

    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(MaskMode maskMode, vd0 vd0Var, ld0 ld0Var, boolean z) {
        this.a = maskMode;
        this.b = vd0Var;
        this.c = ld0Var;
        this.d = z;
    }

    public MaskMode a() {
        return this.a;
    }

    public vd0 b() {
        return this.b;
    }

    public ld0 c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }
}
