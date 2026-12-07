package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.SerializationException;
import com.badlogic.gdx.utils.d;
import com.badlogic.gdx.utils.i;
import com.badlogic.gdx.utils.reflect.ReflectionException;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.mm1;
import com.oplus.aiunit.vision.v8n;

/* loaded from: classes9.dex */
public class wqi implements dc6 {
    public static final Class[] m = {mm1.class, ff3.class, f.class, itc.class, b4l.class, f9n.class, adn.class, s42.class, h53.class, b0a.class, z3a.class, dqa.class, uva.class, a1f.class, qth.class, zyh.class, ogj.class, avj.class, g6n.class, t6n.class, r8n.class, hln.class, mvn.class, gsp.class};
    public v8n j;
    public final com.badlogic.gdx.utils.i<String, Class> l;
    public com.badlogic.gdx.utils.i<Class, com.badlogic.gdx.utils.i<String, Object>> i = new com.badlogic.gdx.utils.i<>();
    public float k = 1.0f;

    public class a extends com.badlogic.gdx.utils.d {
        public a() {
        }

        @Override // com.badlogic.gdx.utils.d
        public boolean g(Class cls, String str) {
            return str.equals("parent");
        }

        @Override // com.badlogic.gdx.utils.d
        public void i(Object obj, JsonValue jsonValue) throws IllegalAccessException, IllegalArgumentException {
            if (jsonValue.t("parent")) {
                String str = (String) l("parent", String.class, jsonValue);
                Class<?> superclass = obj.getClass();
                do {
                    try {
                        c(wqi.this.n(str, superclass), obj);
                    } catch (GdxRuntimeException unused) {
                        superclass = superclass.getSuperclass();
                    }
                } while (superclass != Object.class);
                SerializationException serializationException = new SerializationException("Unable to find parent resource with name: " + str);
                serializationException.addTrace(jsonValue.n.S());
                throw serializationException;
            }
            super.i(obj, jsonValue);
        }

        @Override // com.badlogic.gdx.utils.d
        public <T> T k(Class<T> cls, Class cls2, JsonValue jsonValue) {
            return (jsonValue == null || !jsonValue.E() || i73.e(CharSequence.class, cls)) ? (T) super.k(cls, cls2, jsonValue) : (T) wqi.this.n(jsonValue.l(), cls);
        }
    }

    public class b extends d.b<wqi> {
        public final /* synthetic */ wqi a;

        public b(wqi wqiVar) {
            this.a = wqiVar;
        }

        @Override // com.badlogic.gdx.utils.d.InterfaceC0151d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public wqi a(com.badlogic.gdx.utils.d dVar, JsonValue jsonValue, Class cls) {
            for (JsonValue jsonValue2 = jsonValue.n; jsonValue2 != null; jsonValue2 = jsonValue2.q) {
                try {
                    Class clsE = dVar.e(jsonValue2.H());
                    if (clsE == null) {
                        clsE = i73.a(jsonValue2.H());
                    }
                    c(dVar, clsE, jsonValue2);
                } catch (ReflectionException e) {
                    throw new SerializationException(e);
                }
            }
            return this.a;
        }

        public final void c(com.badlogic.gdx.utils.d dVar, Class cls, JsonValue jsonValue) {
            Class cls2 = cls == f.class ? tk6.class : cls;
            for (JsonValue jsonValue2 = jsonValue.n; jsonValue2 != null; jsonValue2 = jsonValue2.q) {
                Object objJ = dVar.j(cls, jsonValue2);
                if (objJ != null) {
                    try {
                        wqi.this.h(jsonValue2.m, objJ, cls2);
                        if (cls2 != tk6.class && i73.e(tk6.class, cls2)) {
                            wqi.this.h(jsonValue2.m, objJ, tk6.class);
                        }
                    } catch (Exception e) {
                        throw new SerializationException("Error reading " + i73.d(cls) + ": " + jsonValue2.m, e);
                    }
                }
            }
        }
    }

    public class c extends d.b<mm1> {
        public final /* synthetic */ rm7 a;
        public final /* synthetic */ wqi b;

        public c(rm7 rm7Var, wqi wqiVar) {
            this.a = rm7Var;
            this.b = wqiVar;
        }

        @Override // com.badlogic.gdx.utils.d.InterfaceC0151d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public mm1 a(com.badlogic.gdx.utils.d dVar, JsonValue jsonValue, Class cls) {
            mm1 mm1Var;
            mm1 mm1Var2;
            String str = (String) dVar.l("file", String.class, jsonValue);
            float fFloatValue = ((Float) dVar.n("scaledSize", Float.TYPE, Float.valueOf(-1.0f), jsonValue)).floatValue();
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = (Boolean) dVar.n("flip", Boolean.class, bool, jsonValue);
            Boolean bool3 = (Boolean) dVar.n("markupEnabled", Boolean.class, bool, jsonValue);
            Boolean bool4 = (Boolean) dVar.n("useIntegerPositions", Boolean.class, Boolean.TRUE, jsonValue);
            rm7 rm7VarA = this.a.i().a(str);
            if (!rm7VarA.c()) {
                rm7VarA = ec8.e.a(str);
            }
            if (!rm7VarA.c()) {
                throw new SerializationException("Font file not found: " + rm7VarA);
            }
            String strH = rm7VarA.h();
            try {
                bn0<e9n> bn0VarS = this.b.s(strH);
                if (bn0VarS != null) {
                    mm1Var = new mm1(new mm1.a(rm7VarA, bool2.booleanValue()), bn0VarS, true);
                } else {
                    e9n e9nVar = (e9n) this.b.x(strH, e9n.class);
                    if (e9nVar != null) {
                        mm1Var2 = new mm1(rm7VarA, e9nVar, bool2.booleanValue());
                    } else {
                        rm7 rm7VarA2 = rm7VarA.i().a(strH + ".png");
                        if (rm7VarA2.c()) {
                            mm1Var2 = new mm1(rm7VarA, rm7VarA2, bool2.booleanValue());
                        } else {
                            mm1Var = new mm1(rm7VarA, bool2.booleanValue());
                        }
                    }
                    mm1Var = mm1Var2;
                }
                mm1Var.h().q = bool3.booleanValue();
                mm1Var.o(bool4.booleanValue());
                if (fFloatValue != -1.0f) {
                    mm1Var.h().h(fFloatValue / mm1Var.b());
                }
                return mm1Var;
            } catch (RuntimeException e) {
                throw new SerializationException("Error loading bitmap font: " + rm7VarA, e);
            }
        }
    }

    public class d extends d.b<ff3> {
        public d() {
        }

        @Override // com.badlogic.gdx.utils.d.InterfaceC0151d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ff3 a(com.badlogic.gdx.utils.d dVar, JsonValue jsonValue, Class cls) {
            if (jsonValue.E()) {
                return (ff3) wqi.this.n(jsonValue.l(), ff3.class);
            }
            String str = (String) dVar.n("hex", String.class, null, jsonValue);
            if (str != null) {
                return ff3.h(str);
            }
            Float fValueOf = Float.valueOf(0.0f);
            Class cls2 = Float.TYPE;
            return new ff3(((Float) dVar.n("r", cls2, fValueOf, jsonValue)).floatValue(), ((Float) dVar.n("g", cls2, Float.valueOf(0.0f), jsonValue)).floatValue(), ((Float) dVar.n("b", cls2, Float.valueOf(0.0f), jsonValue)).floatValue(), ((Float) dVar.n(CmcdData.OBJECT_TYPE_AUDIO_ONLY, cls2, Float.valueOf(1.0f), jsonValue)).floatValue());
        }
    }

    public class e extends d.b {
        public e() {
        }

        @Override // com.badlogic.gdx.utils.d.InterfaceC0151d
        public Object a(com.badlogic.gdx.utils.d dVar, JsonValue jsonValue, Class cls) {
            String str = (String) dVar.l("name", String.class, jsonValue);
            ff3 ff3Var = (ff3) dVar.l("color", ff3.class, jsonValue);
            if (ff3Var == null) {
                throw new SerializationException("TintedDrawable missing color: " + jsonValue);
            }
            tk6 tk6VarW = wqi.this.w(str, ff3Var);
            if (tk6VarW instanceof d71) {
                ((d71) tk6VarW).n(jsonValue.m + " (" + str + Consistents.SPLIT_DOS + ff3Var + ")");
            }
            return tk6VarW;
        }
    }

    public static class f {
    }

    public wqi() {
        Class[] clsArr = m;
        this.l = new com.badlogic.gdx.utils.i<>(clsArr.length);
        for (Class cls : clsArr) {
            this.l.j(cls.getSimpleName(), cls);
        }
    }

    public void b(String str, Object obj) {
        h(str, obj, obj.getClass());
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        v8n v8nVar = this.j;
        if (v8nVar != null) {
            v8nVar.dispose();
        }
        i.e<com.badlogic.gdx.utils.i<String, Object>> it = this.i.o().iterator();
        while (it.hasNext()) {
            i.e<Object> it2 = it.next().o().iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof dc6) {
                    ((dc6) next).dispose();
                }
            }
        }
    }

    public void h(String str, Object obj, Class cls) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        if (obj == null) {
            throw new IllegalArgumentException("resource cannot be null.");
        }
        com.badlogic.gdx.utils.i<String, Object> iVarD = this.i.d(cls);
        if (iVarD == null) {
            iVarD = new com.badlogic.gdx.utils.i<>((cls == e9n.class || cls == tk6.class || cls == z3l.class) ? 256 : 64);
            this.i.j(cls, iVarD);
        }
        iVarD.j(str, obj);
    }

    public void m(v8n v8nVar) {
        bn0<v8n.a> bn0VarM = v8nVar.m();
        int i = bn0VarM.j;
        for (int i2 = 0; i2 < i; i2++) {
            v8n.a aVar = bn0VarM.get(i2);
            String str = aVar.i;
            if (aVar.h != -1) {
                str = str + "_" + aVar.h;
            }
            h(str, aVar, e9n.class);
        }
    }

    public <T> T n(String str, Class<T> cls) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        if (cls == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        if (cls == tk6.class) {
            return (T) o(str);
        }
        if (cls == e9n.class) {
            return (T) r(str);
        }
        if (cls == htc.class) {
            return (T) q(str);
        }
        if (cls == z3l.class) {
            return (T) t(str);
        }
        com.badlogic.gdx.utils.i<String, Object> iVarD = this.i.d(cls);
        if (iVarD == null) {
            throw new GdxRuntimeException("No " + cls.getName() + " registered with name: " + str);
        }
        T t = (T) iVarD.d(str);
        if (t != null) {
            return t;
        }
        throw new GdxRuntimeException("No " + cls.getName() + " registered with name: " + str);
    }

    public tk6 o(String str) {
        tk6 b4lVar;
        tk6 b4lVar2;
        tk6 tk6Var = (tk6) x(str, tk6.class);
        if (tk6Var != null) {
            return tk6Var;
        }
        try {
            e9n e9nVarR = r(str);
            if (e9nVarR instanceof v8n.a) {
                v8n.a aVar = (v8n.a) e9nVarR;
                if (aVar.k("split") != null) {
                    b4lVar2 = new itc(q(str));
                } else if (aVar.p || aVar.l != aVar.n || aVar.m != aVar.o) {
                    b4lVar2 = new b4l(t(str));
                }
                tk6Var = b4lVar2;
            }
            if (tk6Var == null) {
                tk6 f9nVar = new f9n(e9nVarR);
                try {
                    if (this.k != 1.0f) {
                        y(f9nVar);
                    }
                } catch (GdxRuntimeException unused) {
                }
                tk6Var = f9nVar;
            }
        } catch (GdxRuntimeException unused2) {
        }
        if (tk6Var == null) {
            htc htcVar = (htc) x(str, htc.class);
            if (htcVar != null) {
                b4lVar = new itc(htcVar);
            } else {
                z3l z3lVar = (z3l) x(str, z3l.class);
                if (z3lVar == null) {
                    throw new GdxRuntimeException("No Drawable, NinePatch, TextureRegion, Texture, or Sprite registered with name: " + str);
                }
                b4lVar = new b4l(z3lVar);
            }
            tk6Var = b4lVar;
        }
        if (tk6Var instanceof d71) {
            ((d71) tk6Var).n(str);
        }
        h(str, tk6Var, tk6.class);
        return tk6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public com.badlogic.gdx.utils.d p(rm7 rm7Var) {
        a aVar = new a();
        aVar.p(null);
        aVar.q(false);
        aVar.o(wqi.class, new b(this));
        aVar.o(mm1.class, new c(rm7Var, this));
        aVar.o(ff3.class, new d());
        aVar.o(f.class, new e());
        i.a<String, Class> it = this.l.iterator();
        while (it.hasNext()) {
            i.b next = it.next();
            aVar.a((String) next.a, (Class) next.b);
        }
        return aVar;
    }

    public htc q(String str) {
        int[] iArrK;
        htc htcVar = (htc) x(str, htc.class);
        if (htcVar != null) {
            return htcVar;
        }
        try {
            e9n e9nVarR = r(str);
            if ((e9nVarR instanceof v8n.a) && (iArrK = ((v8n.a) e9nVarR).k("split")) != null) {
                htc htcVar2 = new htc(e9nVarR, iArrK[0], iArrK[1], iArrK[2], iArrK[3]);
                if (((v8n.a) e9nVarR).k("pad") != null) {
                    htcVar2.n(r4[0], r4[1], r4[2], r4[3]);
                }
                htcVar = htcVar2;
            }
            if (htcVar == null) {
                htcVar = new htc(e9nVarR);
            }
            float f2 = this.k;
            if (f2 != 1.0f) {
                htcVar.m(f2, f2);
            }
            h(str, htcVar, htc.class);
            return htcVar;
        } catch (GdxRuntimeException unused) {
            throw new GdxRuntimeException("No NinePatch, TextureRegion, or Texture registered with name: " + str);
        }
    }

    public e9n r(String str) {
        e9n e9nVar = (e9n) x(str, e9n.class);
        if (e9nVar != null) {
            return e9nVar;
        }
        Texture texture = (Texture) x(str, Texture.class);
        if (texture != null) {
            e9n e9nVar2 = new e9n(texture);
            h(str, e9nVar2, e9n.class);
            return e9nVar2;
        }
        throw new GdxRuntimeException("No TextureRegion or Texture registered with name: " + str);
    }

    public bn0<e9n> s(String str) {
        e9n e9nVar = (e9n) x(str + "_0", e9n.class);
        if (e9nVar == null) {
            return null;
        }
        bn0<e9n> bn0Var = new bn0<>();
        int i = 1;
        while (e9nVar != null) {
            bn0Var.a(e9nVar);
            e9nVar = (e9n) x(str + "_" + i, e9n.class);
            i++;
        }
        return bn0Var;
    }

    public z3l t(String str) {
        z3l z3lVar = (z3l) x(str, z3l.class);
        if (z3lVar != null) {
            return z3lVar;
        }
        try {
            e9n e9nVarR = r(str);
            if (e9nVarR instanceof v8n.a) {
                v8n.a aVar = (v8n.a) e9nVarR;
                if (aVar.p || aVar.l != aVar.n || aVar.m != aVar.o) {
                    z3lVar = new v8n.b(aVar);
                }
            }
            if (z3lVar == null) {
                z3lVar = new z3l(e9nVarR);
            }
            if (this.k != 1.0f) {
                z3lVar.E(z3lVar.p() * this.k, z3lVar.l() * this.k);
            }
            h(str, z3lVar, z3l.class);
            return z3lVar;
        } catch (GdxRuntimeException unused) {
            throw new GdxRuntimeException("No NinePatch, TextureRegion, or Texture registered with name: " + str);
        }
    }

    public void u(rm7 rm7Var) {
        try {
            p(rm7Var).d(wqi.class, rm7Var);
        } catch (SerializationException e2) {
            throw new SerializationException("Error reading file: " + rm7Var, e2);
        }
    }

    public tk6 v(tk6 tk6Var, ff3 ff3Var) {
        tk6 tk6VarP;
        if (tk6Var instanceof f9n) {
            tk6VarP = ((f9n) tk6Var).p(ff3Var);
        } else if (tk6Var instanceof itc) {
            tk6VarP = ((itc) tk6Var).q(ff3Var);
        } else {
            if (!(tk6Var instanceof b4l)) {
                throw new GdxRuntimeException("Unable to copy, unknown drawable type: " + tk6Var.getClass());
            }
            tk6VarP = ((b4l) tk6Var).p(ff3Var);
        }
        if (tk6VarP instanceof d71) {
            d71 d71Var = (d71) tk6VarP;
            if (tk6Var instanceof d71) {
                d71Var.n(((d71) tk6Var).m() + " (" + ff3Var + ")");
                return tk6VarP;
            }
            d71Var.n(" (" + ff3Var + ")");
        }
        return tk6VarP;
    }

    public tk6 w(String str, ff3 ff3Var) {
        return v(o(str), ff3Var);
    }

    public <T> T x(String str, Class<T> cls) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        if (cls == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        com.badlogic.gdx.utils.i<String, Object> iVarD = this.i.d(cls);
        if (iVarD == null) {
            return null;
        }
        return (T) iVarD.d(str);
    }

    public void y(tk6 tk6Var) {
        tk6Var.b(tk6Var.l() * this.k);
        tk6Var.c(tk6Var.g() * this.k);
        tk6Var.d(tk6Var.e() * this.k);
        tk6Var.f(tk6Var.i() * this.k);
        tk6Var.j(tk6Var.a() * this.k);
        tk6Var.h(tk6Var.k() * this.k);
    }

    public wqi(v8n v8nVar) {
        Class[] clsArr = m;
        this.l = new com.badlogic.gdx.utils.i<>(clsArr.length);
        for (Class cls : clsArr) {
            this.l.j(cls.getSimpleName(), cls);
        }
        this.j = v8nVar;
        m(v8nVar);
    }
}
