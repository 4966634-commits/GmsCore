package com.oplus.aiunit.vision;

import android.graphics.Path;
import com.oplus.aiunit.vision.jb1;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class p8i implements lae, jb1.b {
    public final String b;
    public final boolean c;
    public final EffectiveAnimationDrawable d;
    public final d9i e;
    public boolean f;
    public final Path a = new Path();
    public final nq3 g = new nq3();

    public p8i(EffectiveAnimationDrawable effectiveAnimationDrawable, com.oplus.anim.model.layer.a aVar, k9i k9iVar) {
        this.b = k9iVar.b();
        this.c = k9iVar.d();
        this.d = effectiveAnimationDrawable;
        d9i d9iVarA = k9iVar.c().a();
        this.e = d9iVarA;
        aVar.i(d9iVarA);
        d9iVarA.a(this);
    }

    private void b() {
        this.f = false;
        this.d.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // com.oplus.aiunit.vision.r54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(List<r54> list, List<r54> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            r54 r54Var = list.get(i);
            if (r54Var instanceof zvn) {
                zvn zvnVar = (zvn) r54Var;
                if (zvnVar.j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.g.a(zvnVar);
                    zvnVar.b(this);
                } else if (r54Var instanceof i9i) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((i9i) r54Var);
                }
            }
        }
        this.e.q(arrayList);
    }

    @Override // com.oplus.aiunit.vision.lae
    public Path getPath() {
        if (this.f) {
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
}
