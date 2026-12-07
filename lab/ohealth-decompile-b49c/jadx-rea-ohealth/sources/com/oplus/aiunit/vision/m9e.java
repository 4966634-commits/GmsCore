package com.oplus.aiunit.vision;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.d;
import com.oplus.aiunit.vision.bn0;

/* loaded from: classes9.dex */
public class m9e implements d.c {
    public String i;
    public wv6 j;
    public o9e<?, ?> l;
    public float o;
    public float p;
    public Matrix4 m = new Matrix4();
    public Vector3 n = new Vector3(1.0f, 1.0f, 1.0f);
    public bn0<k6a> k = new bn0<>(true, 3, new in0() { // from class: com.oplus.aiunit.vision.l9e
        @Override // com.oplus.aiunit.vision.in0
        public final Object get(int i) {
            return m9e.a(i);
        }
    });

    public m9e() {
        e(0.016666668f);
    }

    public static /* synthetic */ k6a[] a(int i) {
        return new k6a[i];
    }

    @Override // com.badlogic.gdx.utils.d.c
    public void b(com.badlogic.gdx.utils.d dVar, JsonValue jsonValue) {
        this.i = (String) dVar.l("name", String.class, jsonValue);
        this.j = (wv6) dVar.l("emitter", wv6.class, jsonValue);
        this.k.b((bn0) dVar.m("influencers", bn0.class, k6a.class, jsonValue));
        this.l = (o9e) dVar.l("renderer", o9e.class, jsonValue);
    }

    public void c() {
        this.j.dispose();
        bn0.b<k6a> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
    }

    public void d(to0 to0Var, k0h k0hVar) {
        this.j.h(to0Var, k0hVar);
        bn0.b<k6a> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().h(to0Var, k0hVar);
        }
        this.l.h(to0Var, k0hVar);
    }

    public final void e(float f) {
        this.o = f;
        this.p = f * f;
    }
}
