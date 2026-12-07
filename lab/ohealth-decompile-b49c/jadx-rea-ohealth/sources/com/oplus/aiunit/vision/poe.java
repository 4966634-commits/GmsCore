package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Pixmap;

/* loaded from: classes9.dex */
public class poe extends vp0<Pixmap, a> {
    public Pixmap b;

    public static class a extends ro0<Pixmap> {
    }

    public poe(um7 um7Var) {
        super(um7Var);
    }

    @Override // com.oplus.aiunit.vision.qo0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public bn0<oo0> a(String str, rm7 rm7Var, a aVar) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(to0 to0Var, String str, rm7 rm7Var, a aVar) {
        this.b = null;
        this.b = new Pixmap(rm7Var);
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Pixmap d(to0 to0Var, String str, rm7 rm7Var, a aVar) {
        Pixmap pixmap = this.b;
        this.b = null;
        return pixmap;
    }
}
