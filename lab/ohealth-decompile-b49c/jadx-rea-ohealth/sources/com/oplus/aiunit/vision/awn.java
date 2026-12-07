package com.oplus.aiunit.vision;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.oplus.aiunit.vision.ib1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class awn implements s54, ib1.b {
    public final String a;
    public final boolean b;
    public final List<ib1.b> c = new ArrayList();
    public final ShapeTrimPath.Type d;
    public final ib1<?, Float> e;
    public final ib1<?, Float> f;
    public final ib1<?, Float> g;

    public awn(com.airbnb.lottie.model.layer.a aVar, ShapeTrimPath shapeTrimPath) {
        this.a = shapeTrimPath.c();
        this.b = shapeTrimPath.g();
        this.d = shapeTrimPath.f();
        sy7 sy7VarA = shapeTrimPath.e().a();
        this.e = sy7VarA;
        sy7 sy7VarA2 = shapeTrimPath.b().a();
        this.f = sy7VarA2;
        sy7 sy7VarA3 = shapeTrimPath.d().a();
        this.g = sy7VarA3;
        aVar.i(sy7VarA);
        aVar.i(sy7VarA2);
        aVar.i(sy7VarA3);
        sy7VarA.a(this);
        sy7VarA2.a(this);
        sy7VarA3.a(this);
    }

    public void b(ib1.b bVar) {
        this.c.add(bVar);
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        for (int i = 0; i < this.c.size(); i++) {
            this.c.get(i).d();
        }
    }

    @Override // com.oplus.aiunit.vision.s54
    public void e(List<s54> list, List<s54> list2) {
    }

    public ib1<?, Float> f() {
        return this.f;
    }

    public ib1<?, Float> h() {
        return this.g;
    }

    public ib1<?, Float> i() {
        return this.e;
    }

    public ShapeTrimPath.Type j() {
        return this.d;
    }

    public boolean k() {
        return this.b;
    }
}
