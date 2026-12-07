package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jb1;
import com.oplus.anim.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class zvn implements r54, jb1.b {
    public final String a;
    public final boolean b;
    public final List<jb1.b> c = new ArrayList();
    public final ShapeTrimPath.Type d;
    public final jb1<?, Float> e;
    public final jb1<?, Float> f;
    public final jb1<?, Float> g;

    public zvn(com.oplus.anim.model.layer.a aVar, ShapeTrimPath shapeTrimPath) {
        this.a = shapeTrimPath.c();
        this.b = shapeTrimPath.g();
        this.d = shapeTrimPath.f();
        jb1<Float, Float> jb1VarA = shapeTrimPath.e().a();
        this.e = jb1VarA;
        jb1<Float, Float> jb1VarA2 = shapeTrimPath.b().a();
        this.f = jb1VarA2;
        jb1<Float, Float> jb1VarA3 = shapeTrimPath.d().a();
        this.g = jb1VarA3;
        aVar.i(jb1VarA);
        aVar.i(jb1VarA2);
        aVar.i(jb1VarA3);
        jb1VarA.a(this);
        jb1VarA2.a(this);
        jb1VarA3.a(this);
    }

    public void b(jb1.b bVar) {
        this.c.add(bVar);
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        for (int i = 0; i < this.c.size(); i++) {
            this.c.get(i).d();
        }
    }

    @Override // com.oplus.aiunit.vision.r54
    public void e(List<r54> list, List<r54> list2) {
    }

    public jb1<?, Float> g() {
        return this.f;
    }

    public jb1<?, Float> h() {
        return this.g;
    }

    public jb1<?, Float> i() {
        return this.e;
    }

    public ShapeTrimPath.Type j() {
        return this.d;
    }

    public boolean k() {
        return this.b;
    }
}
