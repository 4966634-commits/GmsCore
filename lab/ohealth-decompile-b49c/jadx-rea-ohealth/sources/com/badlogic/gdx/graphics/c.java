package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.u8n;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class c extends a {
    public static final Map<Application, bn0<c>> q = new HashMap();

    public static void y(Application application) {
        q.remove(application);
    }

    public static void z(Application application) {
        bn0<c> bn0Var = q.get(application);
        if (bn0Var == null) {
            return;
        }
        for (int i = 0; i < bn0Var.j; i++) {
            bn0Var.get(i).C();
        }
    }

    public boolean A() {
        throw null;
    }

    public final void B(u8n u8nVar) {
        bind();
        ec8.i.Z(35866, 0, u8nVar.b(), u8nVar.getWidth(), u8nVar.getHeight(), u8nVar.getDepth(), 0, u8nVar.b(), u8nVar.d(), null);
        if (!u8nVar.a()) {
            u8nVar.prepare();
        }
        u8nVar.c();
        r(this.k, this.l);
        s(this.m, this.n);
        ec8.g.Y(this.i, 0);
    }

    public void C() {
        if (!A()) {
            throw new GdxRuntimeException("Tried to reload an unmanaged TextureArray");
        }
        this.j = ec8.g.b();
        B(null);
    }
}
