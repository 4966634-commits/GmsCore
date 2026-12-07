package com.badlogic.gdx.graphics;

import androidx.media3.common.C;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.bo7;
import com.oplus.aiunit.vision.c9n;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.qoe;
import com.oplus.aiunit.vision.rm7;
import com.oplus.aiunit.vision.ro0;
import com.oplus.aiunit.vision.to0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public class Texture extends com.badlogic.gdx.graphics.a {
    public static to0 r;
    public static final Map<Application, bn0<Texture>> s = new HashMap();
    public TextureData q;

    public enum TextureFilter {
        Nearest(9728),
        Linear(C.TEXTURE_MIN_FILTER_LINEAR),
        MipMap(C.TEXTURE_MIN_FILTER_LINEAR_MIPMAP_LINEAR),
        MipMapNearestNearest(9984),
        MipMapLinearNearest(9985),
        MipMapNearestLinear(9986),
        MipMapLinearLinear(C.TEXTURE_MIN_FILTER_LINEAR_MIPMAP_LINEAR);

        final int glEnum;

        TextureFilter(int i) {
            this.glEnum = i;
        }

        public int getGLEnum() {
            return this.glEnum;
        }

        public boolean isMipMap() {
            int i = this.glEnum;
            return (i == 9728 || i == 9729) ? false : true;
        }
    }

    public enum TextureWrap {
        MirroredRepeat(33648),
        ClampToEdge(33071),
        Repeat(10497);

        final int glEnum;

        TextureWrap(int i) {
            this.glEnum = i;
        }

        public int getGLEnum() {
            return this.glEnum;
        }
    }

    public class a implements ro0.a {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // com.oplus.aiunit.vision.ro0.a
        public void a(to0 to0Var, String str, Class cls) {
            to0Var.H(str, this.a);
        }
    }

    public Texture() {
        super(0, 0);
    }

    public static String B() {
        StringBuilder sb = new StringBuilder();
        sb.append("Managed textures/app: { ");
        Iterator<Application> it = s.keySet().iterator();
        while (it.hasNext()) {
            sb.append(s.get(it.next()).j);
            sb.append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public static void E(Application application) {
        bn0<Texture> bn0Var = s.get(application);
        if (bn0Var == null) {
            return;
        }
        to0 to0Var = r;
        if (to0Var == null) {
            for (int i = 0; i < bn0Var.j; i++) {
                bn0Var.get(i).H();
            }
            return;
        }
        to0Var.n();
        bn0<? extends Texture> bn0Var2 = new bn0<>(bn0Var);
        bn0.b<? extends Texture> it = bn0Var2.iterator();
        while (it.hasNext()) {
            Texture next = it.next();
            String strS = r.s(next);
            if (strS == null) {
                next.H();
            } else {
                int iW = r.w(strS);
                r.H(strS, 0);
                next.j = 0;
                c9n.b bVar = new c9n.b();
                bVar.e = next.C();
                bVar.f = next.n();
                bVar.g = next.h();
                bVar.h = next.p();
                bVar.i = next.q();
                bVar.c = next.q.f();
                bVar.d = next;
                bVar.a = new a(iW);
                r.J(strS);
                next.j = ec8.g.b();
                r.D(strS, Texture.class, bVar);
            }
        }
        bn0Var.clear();
        bn0Var.b(bn0Var2);
    }

    public static void y(Application application, Texture texture) {
        Map<Application, bn0<Texture>> map = s;
        bn0<Texture> bn0Var = map.get(application);
        if (bn0Var == null) {
            bn0Var = new bn0<>();
        }
        bn0Var.a(texture);
        map.put(application, bn0Var);
    }

    public static void z(Application application) {
        s.remove(application);
    }

    public int A() {
        return this.q.getHeight();
    }

    public TextureData C() {
        return this.q;
    }

    public int D() {
        return this.q.getWidth();
    }

    public boolean F() {
        return this.q.b();
    }

    public void G(TextureData textureData) {
        if (this.q != null && textureData.b() != this.q.b()) {
            throw new GdxRuntimeException("New data must have the same managed status as the old data");
        }
        this.q = textureData;
        if (!textureData.a()) {
            textureData.prepare();
        }
        bind();
        com.badlogic.gdx.graphics.a.w(3553, textureData);
        u(this.k, this.l, true);
        v(this.m, this.n, true);
        t(this.o, true);
        ec8.g.Y(this.i, 0);
    }

    public void H() {
        if (!F()) {
            throw new GdxRuntimeException("Tried to reload unmanaged Texture");
        }
        this.j = ec8.g.b();
        G(this.q);
    }

    @Override // com.badlogic.gdx.graphics.a, com.oplus.aiunit.vision.dc6
    public void dispose() {
        if (this.j == 0) {
            return;
        }
        b();
        if (this.q.b()) {
            Map<Application, bn0<Texture>> map = s;
            if (map.get(ec8.a) != null) {
                map.get(ec8.a).j(this, true);
            }
        }
    }

    public String toString() {
        TextureData textureData = this.q;
        return textureData instanceof bo7 ? textureData.toString() : super.toString();
    }

    public Texture(rm7 rm7Var, boolean z) {
        this(rm7Var, (Pixmap.Format) null, z);
    }

    public Texture(rm7 rm7Var, Pixmap.Format format, boolean z) {
        this(TextureData.a.a(rm7Var, format, z));
    }

    public Texture(Pixmap pixmap) {
        this(new qoe(pixmap, null, false, false));
    }

    public Texture(TextureData textureData) {
        this(3553, ec8.g.b(), textureData);
    }

    public Texture(int i, int i2, TextureData textureData) {
        super(i, i2);
        G(textureData);
        if (textureData.b()) {
            y(ec8.a, this);
        }
    }
}
