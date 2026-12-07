package com.oplus.aiunit.vision;

import com.badlogic.gdx.math.Vector2;

/* loaded from: classes9.dex */
public class tph extends bmo {
    public sph i;

    public tph(sph sphVar, float f, float f2) {
        this(sphVar, f, f2, new upd());
    }

    public void h(int i, int i2, boolean z) {
        Vector2 vector2A = this.i.a(d(), c(), i, i2);
        int iRound = Math.round(vector2A.x);
        int iRound2 = Math.round(vector2A.y);
        f((i - iRound) / 2, (i2 - iRound2) / 2, iRound, iRound2);
        a(z);
    }

    public tph(sph sphVar, float f, float f2, lr2 lr2Var) {
        this.i = sphVar;
        g(f, f2);
        e(lr2Var);
    }
}
