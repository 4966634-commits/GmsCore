package com.oplus.aiunit.vision;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.oplus.aiunit.vision.ib1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class q8i implements mae, ib1.b, bla {
    public final String b;
    public final boolean c;
    public final LottieDrawable d;
    public final e9i e;
    public boolean f;
    public final Path a = new Path();
    public final oq3 g = new oq3();

    public q8i(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, l9i l9iVar) {
        this.b = l9iVar.b();
        this.c = l9iVar.d();
        this.d = lottieDrawable;
        e9i e9iVarA = l9iVar.c().a();
        this.e = e9iVarA;
        aVar.i(e9iVarA);
        e9iVarA.a(this);
    }

    private void b() {
        this.f = false;
        this.d.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // com.oplus.aiunit.vision.s54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(List<s54> list, List<s54> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            s54 s54Var = list.get(i);
            if (s54Var instanceof awn) {
                awn awnVar = (awn) s54Var;
                if (awnVar.j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.g.a(awnVar);
                    awnVar.b(this);
                } else if (s54Var instanceof j9i) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((j9i) s54Var);
                }
            }
        }
        this.e.r(arrayList);
    }

    @Override // com.oplus.aiunit.vision.zka
    public void f(xka xkaVar, int i, List<xka> list, xka xkaVar2) {
        fac.k(xkaVar, i, list, xkaVar2, this);
    }

    @Override // com.oplus.aiunit.vision.s54
    public String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.mae
    public Path getPath() {
        if (this.f && !this.e.k()) {
            return this.a;
        }
        this.a.reset();
        if (this.c) {
            this.f = true;
            return this.a;
        }
        Path pathH = this.e.h();
        if (pathH == null) {
            return this.a;
        }
        this.a.set(pathH);
        this.a.setFillType(Path.FillType.EVEN_ODD);
        this.g.b(this.a);
        this.f = true;
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        if (t == p5b.P) {
            this.e.o(y5bVar);
        }
    }
}
