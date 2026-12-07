package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.ParticleEmitter;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.bn0;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class r9e implements dc6 {
    public boolean j;
    public float k = 1.0f;
    public float l = 1.0f;
    public float m = 1.0f;
    public final bn0<ParticleEmitter> i = new bn0<>(8);

    public void b(rm7 rm7Var, rm7 rm7Var2) throws Throwable {
        o(rm7Var);
        m(rm7Var2);
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        if (this.j) {
            int i = this.i.j;
            for (int i2 = 0; i2 < i; i2++) {
                bn0.b<z3l> it = this.i.get(i2).b().iterator();
                while (it.hasNext()) {
                    it.next().f().dispose();
                }
            }
        }
    }

    public void h(rm7 rm7Var, v8n v8nVar, String str) throws Throwable {
        o(rm7Var);
        n(v8nVar, str);
    }

    public void m(rm7 rm7Var) {
        this.j = true;
        com.badlogic.gdx.utils.i iVar = new com.badlogic.gdx.utils.i(this.i.j);
        int i = this.i.j;
        for (int i2 = 0; i2 < i; i2++) {
            ParticleEmitter particleEmitter = this.i.get(i2);
            if (particleEmitter.a().j != 0) {
                bn0<z3l> bn0Var = new bn0<>();
                bn0.b<String> it = particleEmitter.a().iterator();
                while (it.hasNext()) {
                    String name = new File(it.next().replace(AbstractJsonLexerKt.STRING_ESC, '/')).getName();
                    z3l z3lVar = (z3l) iVar.d(name);
                    if (z3lVar == null) {
                        z3lVar = new z3l(p(rm7Var.a(name)));
                        iVar.j(name, z3lVar);
                    }
                    bn0Var.a(z3lVar);
                }
                particleEmitter.n(bn0Var);
            }
        }
    }

    public void n(v8n v8nVar, String str) {
        int i = this.i.j;
        for (int i2 = 0; i2 < i; i2++) {
            ParticleEmitter particleEmitter = this.i.get(i2);
            if (particleEmitter.a().j != 0) {
                bn0<z3l> bn0Var = new bn0<>();
                bn0.b<String> it = particleEmitter.a().iterator();
                while (it.hasNext()) {
                    String name = new File(it.next().replace(AbstractJsonLexerKt.STRING_ESC, '/')).getName();
                    int iLastIndexOf = name.lastIndexOf(46);
                    if (iLastIndexOf != -1) {
                        name = name.substring(0, iLastIndexOf);
                    }
                    if (str != null) {
                        name = str + name;
                    }
                    z3l z3lVarB = v8nVar.b(name);
                    if (z3lVarB == null) {
                        throw new IllegalArgumentException("Atlas is missing region: " + name);
                    }
                    bn0Var.a(z3lVarB);
                }
                particleEmitter.n(bn0Var);
            }
        }
    }

    public void o(rm7 rm7Var) throws Throwable {
        InputStream inputStreamM = rm7Var.m();
        this.i.clear();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamM), 512);
                do {
                    try {
                        this.i.a(q(bufferedReader2));
                    } catch (IOException e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        throw new GdxRuntimeException("Error loading effect: " + rm7Var, e);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        ygl.a(bufferedReader);
                        throw th;
                    }
                } while (bufferedReader2.readLine() != null);
                ygl.a(bufferedReader2);
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Texture p(rm7 rm7Var) {
        return new Texture(rm7Var, false);
    }

    public ParticleEmitter q(BufferedReader bufferedReader) throws IOException {
        return new ParticleEmitter(bufferedReader);
    }
}
