package com.badlogic.gdx.graphics.g2d;

import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.z3l;
import java.io.BufferedReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class ParticleEmitter {
    public int A;
    public boolean[] B;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public bn0<z3l> t;
    public c[] v;
    public int w;
    public String y;
    public bn0<String> z;
    public e a = new e();
    public b b = new b();
    public e c = new e();
    public b d = new b();
    public f e = new f();
    public f f = new f();
    public f g = new f();
    public f h = new f();
    public f i = new f();
    public f j = new f();
    public f k = new f();
    public f l = new f();
    public f m = new f();
    public a n = new a();
    public e o = new f();
    public e p = new f();
    public f q = new f();
    public f r = new f();
    public g s = new g();
    public SpriteMode u = SpriteMode.single;
    public int x = 4;
    public float C = 1.0f;
    public boolean H = true;
    public boolean I = false;
    public boolean J = true;

    public enum SpawnEllipseSide {
        both,
        top,
        bottom
    }

    public enum SpawnShape {
        point,
        line,
        square,
        ellipse
    }

    public enum SpriteMode {
        single,
        random,
        animated
    }

    public static class a extends d {
        public static float[] e = new float[4];
        public float[] c = {1.0f, 1.0f, 1.0f};
        public float[] d = {0.0f};

        public a() {
            this.b = true;
        }

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.d
        public void a(BufferedReader bufferedReader) throws IOException {
            super.a(bufferedReader);
            if (!this.a) {
                return;
            }
            this.c = new float[ParticleEmitter.h(bufferedReader, "colorsCount")];
            int i = 0;
            int i2 = 0;
            while (true) {
                float[] fArr = this.c;
                if (i2 >= fArr.length) {
                    break;
                }
                fArr[i2] = ParticleEmitter.g(bufferedReader, "colors" + i2);
                i2++;
            }
            this.d = new float[ParticleEmitter.h(bufferedReader, "timelineCount")];
            while (true) {
                float[] fArr2 = this.d;
                if (i >= fArr2.length) {
                    return;
                }
                fArr2[i] = ParticleEmitter.g(bufferedReader, "timeline" + i);
                i++;
            }
        }
    }

    public static class b extends f {
        public boolean j;

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.f, com.badlogic.gdx.graphics.g2d.ParticleEmitter.e, com.badlogic.gdx.graphics.g2d.ParticleEmitter.d
        public void a(BufferedReader bufferedReader) throws IOException {
            super.a(bufferedReader);
            if (bufferedReader.markSupported()) {
                bufferedReader.mark(100);
            }
            String line = bufferedReader.readLine();
            if (line == null) {
                throw new IOException("Missing value: independent");
            }
            if (line.contains("independent")) {
                this.j = Boolean.parseBoolean(ParticleEmitter.j(line));
            } else if (bufferedReader.markSupported()) {
                bufferedReader.reset();
            } else {
                ec8.a.error("ParticleEmitter", "The loaded particle effect descriptor file uses an old invalid format. Please download the latest version of the Particle Editor tool and recreate the file by loading and saving it again.");
                throw new IOException("The loaded particle effect descriptor file uses an old invalid format. Please download the latest version of the Particle Editor tool and recreate the file by loading and saving it again.");
            }
        }
    }

    public static class c extends z3l {
    }

    public static class d {
        public boolean a;
        public boolean b;

        public void a(BufferedReader bufferedReader) throws IOException {
            if (this.b) {
                this.a = true;
            } else {
                this.a = ParticleEmitter.e(bufferedReader, "active");
            }
        }

        public void b(boolean z) {
            this.a = z;
        }

        public void c(boolean z) {
            this.b = z;
        }
    }

    public static class e extends d {
        public float c;
        public float d;

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.d
        public void a(BufferedReader bufferedReader) throws IOException {
            super.a(bufferedReader);
            if (this.a) {
                this.c = ParticleEmitter.g(bufferedReader, "lowMin");
                this.d = ParticleEmitter.g(bufferedReader, "lowMax");
            }
        }
    }

    public static class f extends e {
        public float[] e = {1.0f};
        public float[] f = {0.0f};
        public float g;
        public float h;
        public boolean i;

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.e, com.badlogic.gdx.graphics.g2d.ParticleEmitter.d
        public void a(BufferedReader bufferedReader) throws IOException {
            super.a(bufferedReader);
            if (!this.a) {
                return;
            }
            this.g = ParticleEmitter.g(bufferedReader, "highMin");
            this.h = ParticleEmitter.g(bufferedReader, "highMax");
            this.i = ParticleEmitter.e(bufferedReader, "relative");
            this.e = new float[ParticleEmitter.h(bufferedReader, "scalingCount")];
            int i = 0;
            int i2 = 0;
            while (true) {
                float[] fArr = this.e;
                if (i2 >= fArr.length) {
                    break;
                }
                fArr[i2] = ParticleEmitter.g(bufferedReader, "scaling" + i2);
                i2++;
            }
            this.f = new float[ParticleEmitter.h(bufferedReader, "timelineCount")];
            while (true) {
                float[] fArr2 = this.f;
                if (i >= fArr2.length) {
                    return;
                }
                fArr2[i] = ParticleEmitter.g(bufferedReader, "timeline" + i);
                i++;
            }
        }
    }

    public static class g extends d {
        public boolean d;
        public SpawnShape c = SpawnShape.point;
        public SpawnEllipseSide e = SpawnEllipseSide.both;

        @Override // com.badlogic.gdx.graphics.g2d.ParticleEmitter.d
        public void a(BufferedReader bufferedReader) throws IOException {
            super.a(bufferedReader);
            if (this.a) {
                SpawnShape spawnShapeValueOf = SpawnShape.valueOf(ParticleEmitter.i(bufferedReader, "shape"));
                this.c = spawnShapeValueOf;
                if (spawnShapeValueOf == SpawnShape.ellipse) {
                    this.d = ParticleEmitter.e(bufferedReader, "edges");
                    this.e = SpawnEllipseSide.valueOf(ParticleEmitter.i(bufferedReader, "side"));
                }
            }
        }
    }

    public ParticleEmitter() {
        c();
    }

    public static boolean e(BufferedReader bufferedReader, String str) throws IOException {
        return Boolean.parseBoolean(i(bufferedReader, str));
    }

    public static boolean f(String str) throws IOException {
        return Boolean.parseBoolean(j(str));
    }

    public static float g(BufferedReader bufferedReader, String str) throws IOException {
        return Float.parseFloat(i(bufferedReader, str));
    }

    public static int h(BufferedReader bufferedReader, String str) throws IOException {
        return Integer.parseInt(i(bufferedReader, str));
    }

    public static String i(BufferedReader bufferedReader, String str) throws IOException {
        String line = bufferedReader.readLine();
        if (line != null) {
            return j(line);
        }
        throw new IOException("Missing value: " + str);
    }

    public static String j(String str) throws IOException {
        return str.substring(str.indexOf(":") + 1).trim();
    }

    public bn0<String> a() {
        return this.z;
    }

    public bn0<z3l> b() {
        return this.t;
    }

    public final void c() {
        this.t = new bn0<>();
        this.z = new bn0<>();
        this.c.c(true);
        this.e.c(true);
        this.d.c(true);
        this.f.c(true);
        this.m.c(true);
        this.s.c(true);
        this.q.c(true);
        this.r.c(true);
    }

    public void d(BufferedReader bufferedReader) throws IOException {
        try {
            this.y = i(bufferedReader, "name");
            bufferedReader.readLine();
            this.a.a(bufferedReader);
            bufferedReader.readLine();
            this.c.a(bufferedReader);
            bufferedReader.readLine();
            m(h(bufferedReader, "minParticleCount"));
            l(h(bufferedReader, "maxParticleCount"));
            bufferedReader.readLine();
            this.e.a(bufferedReader);
            bufferedReader.readLine();
            this.d.a(bufferedReader);
            bufferedReader.readLine();
            this.b.a(bufferedReader);
            bufferedReader.readLine();
            this.o.a(bufferedReader);
            bufferedReader.readLine();
            this.p.a(bufferedReader);
            bufferedReader.readLine();
            this.s.a(bufferedReader);
            bufferedReader.readLine();
            this.q.a(bufferedReader);
            bufferedReader.readLine();
            this.r.a(bufferedReader);
            if (bufferedReader.readLine().trim().equals("- Scale -")) {
                this.f.a(bufferedReader);
                this.g.b(false);
            } else {
                this.f.a(bufferedReader);
                bufferedReader.readLine();
                this.g.a(bufferedReader);
            }
            bufferedReader.readLine();
            this.i.a(bufferedReader);
            bufferedReader.readLine();
            this.j.a(bufferedReader);
            bufferedReader.readLine();
            this.h.a(bufferedReader);
            bufferedReader.readLine();
            this.k.a(bufferedReader);
            bufferedReader.readLine();
            this.l.a(bufferedReader);
            bufferedReader.readLine();
            this.n.a(bufferedReader);
            bufferedReader.readLine();
            this.m.a(bufferedReader);
            bufferedReader.readLine();
            this.D = e(bufferedReader, "attached");
            this.E = e(bufferedReader, "continuous");
            this.F = e(bufferedReader, "aligned");
            this.H = e(bufferedReader, "additive");
            this.G = e(bufferedReader, "behind");
            String line = bufferedReader.readLine();
            if (line.startsWith("premultipliedAlpha")) {
                this.I = f(line);
                line = bufferedReader.readLine();
            }
            if (line.startsWith("spriteMode")) {
                this.u = SpriteMode.valueOf(j(line));
                bufferedReader.readLine();
            }
            bn0<String> bn0Var = new bn0<>();
            while (true) {
                String line2 = bufferedReader.readLine();
                if (line2 == null || line2.isEmpty()) {
                    break;
                } else {
                    bn0Var.a(line2);
                }
            }
            k(bn0Var);
        } catch (RuntimeException e2) {
            if (this.y == null) {
                throw e2;
            }
            throw new RuntimeException("Error parsing emitter: " + this.y, e2);
        }
    }

    public void k(bn0<String> bn0Var) {
        this.z = bn0Var;
    }

    public void l(int i) {
        this.x = i;
        this.B = new boolean[i];
        this.A = 0;
        this.v = new c[i];
    }

    public void m(int i) {
        this.w = i;
    }

    public void n(bn0<z3l> bn0Var) {
        this.t = bn0Var;
        if (bn0Var.j == 0) {
            return;
        }
        c[] cVarArr = this.v;
        if (cVarArr.length > 0) {
            c cVar = cVarArr[0];
        }
    }

    public ParticleEmitter(BufferedReader bufferedReader) throws IOException {
        c();
        d(bufferedReader);
    }
}
