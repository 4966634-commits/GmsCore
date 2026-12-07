package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.d;

/* loaded from: classes9.dex */
public abstract class wv6 extends n9e implements d.c {
    public int s;
    public int t = 4;

    @Override // com.oplus.aiunit.vision.n9e, com.badlogic.gdx.utils.d.c
    public void b(com.badlogic.gdx.utils.d dVar, JsonValue jsonValue) {
        Class cls = Integer.TYPE;
        this.s = ((Integer) dVar.l("minParticleCount", cls, jsonValue)).intValue();
        this.t = ((Integer) dVar.l("maxParticleCount", cls, jsonValue)).intValue();
    }
}
