package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.RestrictTo;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes9.dex */
public class run implements jun {
    public static volatile sun e;
    public final aa3 a;
    public final aa3 b;
    public final gqh c;
    public final y3o d;

    public run(aa3 aa3Var, aa3 aa3Var2, gqh gqhVar, y3o y3oVar, zup zupVar) {
        this.a = aa3Var;
        this.b = aa3Var2;
        this.c = gqhVar;
        this.d = y3oVar;
        zupVar.c();
    }

    public static run c() {
        sun sunVar = e;
        if (sunVar != null) {
            return sunVar.v();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static Set<hx6> d(jo5 jo5Var) {
        return jo5Var instanceof jw6 ? Collections.unmodifiableSet(((jw6) jo5Var).a()) : Collections.singleton(hx6.b("proto"));
    }

    public static void f(Context context) {
        if (e == null) {
            synchronized (run.class) {
                try {
                    if (e == null) {
                        e = tq4.B().a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jun
    public void a(h0i h0iVar, uun uunVar) {
        this.c.a(h0iVar.f().f(h0iVar.c().c()), b(h0iVar), uunVar);
    }

    public final i07 b(h0i h0iVar) {
        return i07.a().i(this.a.getTime()).k(this.b.getTime()).j(h0iVar.g()).h(new kw6(h0iVar.b(), h0iVar.d())).g(h0iVar.c().a()).d();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public y3o e() {
        return this.d;
    }

    public fun g(jo5 jo5Var) {
        return new gun(d(jo5Var), eun.a().b(jo5Var.getName()).c(jo5Var.getExtras()).a(), this);
    }
}
