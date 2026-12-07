package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.j;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.v8n;
import java.io.BufferedReader;
import java.util.Comparator;

/* loaded from: classes9.dex */
public class v8n implements dc6 {
    public final com.badlogic.gdx.utils.j<Texture> i = new com.badlogic.gdx.utils.j<>(4);
    public final bn0<a> j = new bn0<>();

    public static class c {
        public final bn0<p> a = new bn0<>();
        public final bn0<q> b = new bn0<>();

        public class a implements o<q> {
            public final /* synthetic */ String[] a;

            public a(String[] strArr) {
                this.a = strArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                qVar.i = Integer.parseInt(this.a[1]);
                qVar.j = Integer.parseInt(this.a[2]);
            }
        }

        public class b implements o<q> {
            public final /* synthetic */ String[] a;

            public b(String[] strArr) {
                this.a = strArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                qVar.g = Integer.parseInt(this.a[1]);
                qVar.h = Integer.parseInt(this.a[2]);
                qVar.i = Integer.parseInt(this.a[3]);
                qVar.j = Integer.parseInt(this.a[4]);
            }
        }

        /* renamed from: com.oplus.aiunit.vision.v8n$c$c, reason: collision with other inner class name */
        public class C0575c implements o<q> {
            public final /* synthetic */ String[] a;

            public C0575c(String[] strArr) {
                this.a = strArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                String str = this.a[1];
                if (str.equals("true")) {
                    qVar.k = 90;
                } else if (!str.equals("false")) {
                    qVar.k = Integer.parseInt(str);
                }
                qVar.l = qVar.k == 90;
            }
        }

        public class d implements o<q> {
            public final /* synthetic */ String[] a;
            public final /* synthetic */ boolean[] b;

            public d(String[] strArr, boolean[] zArr) {
                this.a = strArr;
                this.b = zArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) throws NumberFormatException {
                int i = Integer.parseInt(this.a[1]);
                qVar.m = i;
                if (i != -1) {
                    this.b[0] = true;
                }
            }
        }

        public class e implements Comparator<q> {
            public e() {
            }

            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(q qVar, q qVar2) {
                int i = qVar.m;
                if (i == -1) {
                    i = Integer.MAX_VALUE;
                }
                int i2 = qVar2.m;
                return i - (i2 != -1 ? i2 : Integer.MAX_VALUE);
            }
        }

        public class f implements o<p> {
            public final /* synthetic */ String[] a;

            public f(String[] strArr) {
                this.a = strArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(p pVar) {
                pVar.d = Integer.parseInt(this.a[1]);
                pVar.e = Integer.parseInt(this.a[2]);
            }
        }

        public class g implements o<p> {
            public final /* synthetic */ String[] a;

            public g(String[] strArr) {
                this.a = strArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(p pVar) {
                pVar.g = Pixmap.Format.valueOf(this.a[1]);
            }
        }

        public class h implements o<p> {
            public final /* synthetic */ String[] a;

            public h(String[] strArr) {
                this.a = strArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(p pVar) {
                pVar.h = Texture.TextureFilter.valueOf(this.a[1]);
                pVar.i = Texture.TextureFilter.valueOf(this.a[2]);
                pVar.f = pVar.h.isMipMap();
            }
        }

        public class i implements o<p> {
            public final /* synthetic */ String[] a;

            public i(String[] strArr) {
                this.a = strArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(p pVar) {
                if (this.a[1].indexOf(120) != -1) {
                    pVar.j = Texture.TextureWrap.Repeat;
                }
                if (this.a[1].indexOf(121) != -1) {
                    pVar.k = Texture.TextureWrap.Repeat;
                }
            }
        }

        public class j implements o<p> {
            public final /* synthetic */ String[] a;

            public j(String[] strArr) {
                this.a = strArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(p pVar) {
                pVar.l = this.a[1].equals("true");
            }
        }

        public class k implements o<q> {
            public final /* synthetic */ String[] a;

            public k(String[] strArr) {
                this.a = strArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                qVar.c = Integer.parseInt(this.a[1]);
                qVar.d = Integer.parseInt(this.a[2]);
            }
        }

        public class l implements o<q> {
            public final /* synthetic */ String[] a;

            public l(String[] strArr) {
                this.a = strArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                qVar.e = Integer.parseInt(this.a[1]);
                qVar.f = Integer.parseInt(this.a[2]);
            }
        }

        public class m implements o<q> {
            public final /* synthetic */ String[] a;

            public m(String[] strArr) {
                this.a = strArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                qVar.c = Integer.parseInt(this.a[1]);
                qVar.d = Integer.parseInt(this.a[2]);
                qVar.e = Integer.parseInt(this.a[3]);
                qVar.f = Integer.parseInt(this.a[4]);
            }
        }

        public class n implements o<q> {
            public final /* synthetic */ String[] a;

            public n(String[] strArr) {
                this.a = strArr;
            }

            @Override // com.oplus.aiunit.vision.v8n.c.o
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(q qVar) {
                qVar.g = Integer.parseInt(this.a[1]);
                qVar.h = Integer.parseInt(this.a[2]);
            }
        }

        public interface o<T> {
            void a(T t);
        }

        public static class p {
            public String a;
            public rm7 b;
            public Texture c;
            public float d;
            public float e;
            public boolean f;
            public Pixmap.Format g = Pixmap.Format.RGBA8888;
            public Texture.TextureFilter h;
            public Texture.TextureFilter i;
            public Texture.TextureWrap j;
            public Texture.TextureWrap k;
            public boolean l;

            public p() {
                Texture.TextureFilter textureFilter = Texture.TextureFilter.Nearest;
                this.h = textureFilter;
                this.i = textureFilter;
                Texture.TextureWrap textureWrap = Texture.TextureWrap.ClampToEdge;
                this.j = textureWrap;
                this.k = textureWrap;
            }
        }

        public static class q {
            public p a;
            public String b;
            public int c;
            public int d;
            public int e;
            public int f;
            public float g;
            public float h;
            public int i;
            public int j;
            public int k;
            public boolean l;
            public int m = -1;
            public String[] n;
            public int[][] o;
            public boolean p;
        }

        public c(rm7 rm7Var, rm7 rm7Var2, boolean z) {
            d(rm7Var, rm7Var2, z);
        }

        public static /* synthetic */ int[][] a(int i2) {
            return new int[i2][];
        }

        public static /* synthetic */ String[] b(int i2) {
            return new String[i2];
        }

        public static int e(String[] strArr, String str) {
            int iIndexOf;
            if (str == null) {
                return 0;
            }
            String strTrim = str.trim();
            if (strTrim.length() == 0 || (iIndexOf = strTrim.indexOf(58)) == -1) {
                return 0;
            }
            strArr[0] = strTrim.substring(0, iIndexOf).trim();
            int i2 = 1;
            int i3 = iIndexOf + 1;
            while (true) {
                int iIndexOf2 = strTrim.indexOf(44, i3);
                if (iIndexOf2 == -1) {
                    strArr[i2] = strTrim.substring(i3).trim();
                    return i2;
                }
                strArr[i2] = strTrim.substring(i3, iIndexOf2).trim();
                i3 = iIndexOf2 + 1;
                if (i2 == 4) {
                    return 4;
                }
                i2++;
            }
        }

        public bn0<p> c() {
            return this.a;
        }

        public void d(rm7 rm7Var, rm7 rm7Var2, boolean z) {
            String str;
            String str2;
            boolean z2;
            String[] strArr = new String[5];
            com.badlogic.gdx.utils.i iVar = new com.badlogic.gdx.utils.i(15, 0.99f);
            iVar.j("size", new f(strArr));
            iVar.j("format", new g(strArr));
            iVar.j("filter", new h(strArr));
            iVar.j("repeat", new i(strArr));
            iVar.j("pma", new j(strArr));
            int i2 = 0;
            boolean z3 = true;
            boolean[] zArr = {false};
            com.badlogic.gdx.utils.i iVar2 = new com.badlogic.gdx.utils.i(127, 0.99f);
            iVar2.j("xy", new k(strArr));
            iVar2.j("size", new l(strArr));
            iVar2.j("bounds", new m(strArr));
            iVar2.j(TypedValues.CycleType.S_WAVE_OFFSET, new n(strArr));
            iVar2.j("orig", new a(strArr));
            iVar2.j("offsets", new b(strArr));
            iVar2.j("rotate", new C0575c(strArr));
            iVar2.j("index", new d(strArr, zArr));
            BufferedReader bufferedReaderQ = rm7Var.q(1024);
            try {
                try {
                    String line = bufferedReaderQ.readLine();
                    while (line != null) {
                        try {
                            if (line.trim().length() != 0) {
                                break;
                            } else {
                                line = bufferedReaderQ.readLine();
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str = line;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Error reading texture atlas file: ");
                            sb.append(rm7Var);
                            if (str == null) {
                                str2 = "";
                            } else {
                                str2 = "\nLine: " + str;
                            }
                            sb.append(str2);
                            throw new GdxRuntimeException(sb.toString(), e);
                        }
                    }
                    while (line != null && line.trim().length() != 0 && e(strArr, line) != 0) {
                        line = bufferedReaderQ.readLine();
                    }
                    p pVar = null;
                    bn0 bn0Var = null;
                    bn0 bn0Var2 = null;
                    while (line != null) {
                        if (line.trim().length() == 0) {
                            line = bufferedReaderQ.readLine();
                            pVar = null;
                        } else if (pVar == null) {
                            pVar = new p();
                            pVar.a = line;
                            pVar.b = rm7Var2.a(line);
                            while (true) {
                                line = bufferedReaderQ.readLine();
                                if (e(strArr, line) == 0) {
                                    break;
                                }
                                o oVar = (o) iVar.d(strArr[i2]);
                                if (oVar != null) {
                                    oVar.a(pVar);
                                }
                            }
                            this.a.a(pVar);
                        } else {
                            q qVar = new q();
                            qVar.a = pVar;
                            int i3 = i2;
                            qVar.b = line.trim();
                            if (z) {
                                qVar.p = z3;
                            }
                            while (true) {
                                line = bufferedReaderQ.readLine();
                                int iE = e(strArr, line);
                                if (iE == 0) {
                                    break;
                                }
                                o oVar2 = (o) iVar2.d(strArr[i3]);
                                if (oVar2 != null) {
                                    oVar2.a(qVar);
                                    z2 = z3;
                                } else {
                                    if (bn0Var == null) {
                                        bn0Var = new bn0(8);
                                        bn0Var2 = new bn0(8);
                                    }
                                    bn0Var.a(strArr[i3]);
                                    int[] iArr = new int[iE];
                                    z2 = z3;
                                    int i4 = i3;
                                    while (i4 < iE) {
                                        int i5 = i4 + 1;
                                        try {
                                            iArr[i4] = Integer.parseInt(strArr[i5]);
                                        } catch (NumberFormatException unused) {
                                        }
                                        i4 = i5;
                                    }
                                    bn0Var2.a(iArr);
                                }
                                z3 = z2;
                            }
                            if (qVar.i == 0 && qVar.j == 0) {
                                qVar.i = qVar.e;
                                qVar.j = qVar.f;
                            }
                            if (bn0Var != null && bn0Var.j > 0) {
                                qVar.n = (String[]) bn0Var.n(new in0() { // from class: com.oplus.aiunit.vision.w8n
                                    @Override // com.oplus.aiunit.vision.in0
                                    public final Object get(int i6) {
                                        return v8n.c.b(i6);
                                    }
                                });
                                qVar.o = (int[][]) bn0Var2.n(new in0() { // from class: com.oplus.aiunit.vision.x8n
                                    @Override // com.oplus.aiunit.vision.in0
                                    public final Object get(int i6) {
                                        return v8n.c.a(i6);
                                    }
                                });
                                bn0Var.clear();
                                bn0Var2.clear();
                            }
                            this.b.a(qVar);
                            i2 = i3;
                        }
                    }
                    ygl.a(bufferedReaderQ);
                    if (zArr[i2]) {
                        this.b.sort(new e());
                    }
                } catch (Exception e3) {
                    e = e3;
                    str = null;
                }
            } catch (Throwable th) {
                ygl.a(bufferedReaderQ);
                throw th;
            }
        }
    }

    public v8n() {
    }

    public z3l b(String str) {
        int i = this.j.j;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.j.get(i2).i.equals(str)) {
                return o(this.j.get(i2));
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        j.a<Texture> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        this.i.b(0);
    }

    public a h(String str) {
        int i = this.j.j;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.j.get(i2).i.equals(str)) {
                return this.j.get(i2);
            }
        }
        return null;
    }

    public bn0<a> m() {
        return this.j;
    }

    public void n(c cVar) {
        this.i.c(cVar.a.j);
        bn0.b<c.p> it = cVar.a.iterator();
        while (it.hasNext()) {
            c.p next = it.next();
            if (next.c == null) {
                next.c = new Texture(next.b, next.g, next.f);
            }
            next.c.r(next.h, next.i);
            next.c.s(next.j, next.k);
            this.i.add(next.c);
        }
        this.j.e(cVar.b.j);
        bn0.b<c.q> it2 = cVar.b.iterator();
        while (it2.hasNext()) {
            c.q next2 = it2.next();
            Texture texture = next2.a.c;
            int i = next2.c;
            int i2 = next2.d;
            boolean z = next2.l;
            a aVar = new a(texture, i, i2, z ? next2.f : next2.e, z ? next2.e : next2.f);
            aVar.h = next2.m;
            aVar.i = next2.b;
            aVar.j = next2.g;
            aVar.k = next2.h;
            aVar.o = next2.j;
            aVar.n = next2.i;
            aVar.p = next2.l;
            aVar.q = next2.k;
            aVar.r = next2.n;
            aVar.s = next2.o;
            if (next2.p) {
                aVar.a(false, true);
            }
            this.j.a(aVar);
        }
    }

    public final z3l o(a aVar) {
        if (aVar.l != aVar.n || aVar.m != aVar.o) {
            return new b(aVar);
        }
        if (!aVar.p) {
            return new z3l(aVar);
        }
        z3l z3lVar = new z3l(aVar);
        z3lVar.v(0.0f, 0.0f, aVar.b(), aVar.c());
        z3lVar.s(true);
        return z3lVar;
    }

    public v8n(c cVar) {
        n(cVar);
    }

    public static class a extends e9n {
        public int h;
        public String i;
        public float j;
        public float k;
        public int l;
        public int m;
        public int n;
        public int o;
        public boolean p;
        public int q;
        public String[] r;
        public int[][] s;

        public a(Texture texture, int i, int i2, int i3, int i4) {
            super(texture, i, i2, i3, i4);
            this.h = -1;
            this.n = i3;
            this.o = i4;
            this.l = i3;
            this.m = i4;
        }

        @Override // com.oplus.aiunit.vision.e9n
        public void a(boolean z, boolean z2) {
            super.a(z, z2);
            if (z) {
                this.j = (this.n - this.j) - m();
            }
            if (z2) {
                this.k = (this.o - this.k) - l();
            }
        }

        public int[] k(String str) {
            String[] strArr = this.r;
            if (strArr == null) {
                return null;
            }
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                if (str.equals(this.r[i])) {
                    return this.s[i];
                }
            }
            return null;
        }

        public float l() {
            return this.p ? this.l : this.m;
        }

        public float m() {
            return this.p ? this.m : this.l;
        }

        public String toString() {
            return this.i;
        }

        public a(a aVar) {
            this.h = -1;
            i(aVar);
            this.h = aVar.h;
            this.i = aVar.i;
            this.j = aVar.j;
            this.k = aVar.k;
            this.l = aVar.l;
            this.m = aVar.m;
            this.n = aVar.n;
            this.o = aVar.o;
            this.p = aVar.p;
            this.q = aVar.q;
            this.r = aVar.r;
            this.s = aVar.s;
        }
    }

    public static class b extends z3l {
        public final a u;
        public float v;
        public float w;

        public b(a aVar) {
            this.u = new a(aVar);
            this.v = aVar.j;
            this.w = aVar.k;
            i(aVar);
            A(aVar.n / 2.0f, aVar.o / 2.0f);
            int iC = aVar.c();
            int iB = aVar.b();
            if (aVar.p) {
                super.s(true);
                super.v(aVar.j, aVar.k, iB, iC);
            } else {
                super.v(aVar.j, aVar.k, iC, iB);
            }
            y(1.0f, 1.0f, 1.0f, 1.0f);
        }

        @Override // com.oplus.aiunit.vision.z3l
        public void A(float f, float f2) {
            a aVar = this.u;
            super.A(f - aVar.j, f2 - aVar.k);
        }

        @Override // com.oplus.aiunit.vision.z3l
        public void B() {
            float f = this.m / 2.0f;
            a aVar = this.u;
            super.A(f - aVar.j, (this.n / 2.0f) - aVar.k);
        }

        @Override // com.oplus.aiunit.vision.z3l
        public void C(float f, float f2) {
            a aVar = this.u;
            super.C(f + aVar.j, f2 + aVar.k);
        }

        @Override // com.oplus.aiunit.vision.z3l
        public void E(float f, float f2) {
            v(q(), r(), f, f2);
        }

        @Override // com.oplus.aiunit.vision.z3l
        public void F(float f) {
            super.F(f + this.u.j);
        }

        @Override // com.oplus.aiunit.vision.z3l
        public void G(float f) {
            super.G(f + this.u.k);
        }

        public float I() {
            return super.l() / this.u.l();
        }

        public float J() {
            return super.p() / this.u.m();
        }

        @Override // com.oplus.aiunit.vision.z3l
        public float l() {
            return (super.l() / this.u.l()) * this.u.o;
        }

        @Override // com.oplus.aiunit.vision.z3l
        public float m() {
            return super.m() + this.u.j;
        }

        @Override // com.oplus.aiunit.vision.z3l
        public float n() {
            return super.n() + this.u.k;
        }

        @Override // com.oplus.aiunit.vision.z3l
        public float p() {
            return (super.p() / this.u.m()) * this.u.n;
        }

        @Override // com.oplus.aiunit.vision.z3l
        public float q() {
            return super.q() - this.u.j;
        }

        @Override // com.oplus.aiunit.vision.z3l
        public float r() {
            return super.r() - this.u.k;
        }

        @Override // com.oplus.aiunit.vision.z3l
        public void s(boolean z) {
            super.s(z);
            float fM = m();
            float fN = n();
            a aVar = this.u;
            float f = aVar.j;
            float f2 = aVar.k;
            float fJ = J();
            float fI = I();
            if (z) {
                a aVar2 = this.u;
                aVar2.j = f2;
                aVar2.k = ((aVar2.o * fI) - f) - (aVar2.l * fJ);
            } else {
                a aVar3 = this.u;
                aVar3.j = ((aVar3.n * fJ) - f2) - (aVar3.m * fI);
                aVar3.k = f;
            }
            a aVar4 = this.u;
            H(aVar4.j - f, aVar4.k - f2);
            A(fM, fN);
        }

        public String toString() {
            return this.u.toString();
        }

        @Override // com.oplus.aiunit.vision.z3l
        public void v(float f, float f2, float f3, float f4) {
            a aVar = this.u;
            float f5 = f3 / aVar.n;
            float f6 = f4 / aVar.o;
            float f7 = this.v * f5;
            aVar.j = f7;
            float f8 = this.w * f6;
            aVar.k = f8;
            boolean z = aVar.p;
            super.v(f + f7, f2 + f8, (z ? aVar.m : aVar.l) * f5, (z ? aVar.l : aVar.m) * f6);
        }

        public b(b bVar) {
            this.u = bVar.u;
            this.v = bVar.v;
            this.w = bVar.w;
            t(bVar);
        }
    }
}
