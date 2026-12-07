package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.d;
import com.badlogic.gdx.utils.i;
import com.badlogic.gdx.utils.reflect.ReflectionException;
import com.oplus.aiunit.vision.bn0;

/* loaded from: classes9.dex */
public class k0h<T> implements d.c {
    public com.badlogic.gdx.utils.i<String, b> i = new com.badlogic.gdx.utils.i<>();
    public bn0<b> j = new bn0<>(true, 3, new in0() { // from class: com.oplus.aiunit.vision.j0h
        @Override // com.oplus.aiunit.vision.in0
        public final Object get(int i) {
            return k0h.a(i);
        }
    });
    public bn0<a> k = new bn0<>();
    public int l = 0;
    public T m;

    public static class a<T> implements d.c {
        public String i;
        public Class<T> j;

        @Override // com.badlogic.gdx.utils.d.c
        public void b(com.badlogic.gdx.utils.d dVar, JsonValue jsonValue) {
            this.i = (String) dVar.l("filename", String.class, jsonValue);
            String str = (String) dVar.l("type", String.class, jsonValue);
            try {
                this.j = i73.a(str);
            } catch (ReflectionException e) {
                throw new GdxRuntimeException("Class not found: " + str, e);
            }
        }
    }

    public static class b implements d.c {
        public com.badlogic.gdx.utils.i<String, Object> i = new com.badlogic.gdx.utils.i<>();
        public gda j = new gda();
        public int k = 0;
        public k0h l;

        @Override // com.badlogic.gdx.utils.d.c
        public void b(com.badlogic.gdx.utils.d dVar, JsonValue jsonValue) {
            this.i = (com.badlogic.gdx.utils.i) dVar.l("data", com.badlogic.gdx.utils.i.class, jsonValue);
            this.j.b((int[]) dVar.l("indices", int[].class, jsonValue));
        }
    }

    public static /* synthetic */ b[] a(int i) {
        return new b[i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.utils.d.c
    public void b(com.badlogic.gdx.utils.d dVar, JsonValue jsonValue) {
        com.badlogic.gdx.utils.i<String, b> iVar = (com.badlogic.gdx.utils.i) dVar.l("unique", com.badlogic.gdx.utils.i.class, jsonValue);
        this.i = iVar;
        i.a<String, b> it = iVar.c().iterator();
        while (it.hasNext()) {
            ((b) it.next().b).l = this;
        }
        bn0<b> bn0Var = (bn0) dVar.m("data", bn0.class, b.class, jsonValue);
        this.j = bn0Var;
        bn0.b<b> it2 = bn0Var.iterator();
        while (it2.hasNext()) {
            it2.next().l = this;
        }
        this.k.b((bn0) dVar.m("assets", bn0.class, a.class, jsonValue));
        this.m = (T) dVar.l("resource", null, jsonValue);
    }

    public bn0<a> c() {
        return this.k;
    }
}
