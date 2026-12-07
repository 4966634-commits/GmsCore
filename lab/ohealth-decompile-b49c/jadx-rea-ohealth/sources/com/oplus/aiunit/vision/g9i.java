package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.layer.Layer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class g9i extends com.oplus.anim.model.layer.a {
    public final t54 D;
    public final com.oplus.anim.model.layer.b E;

    public g9i(EffectiveAnimationDrawable effectiveAnimationDrawable, Layer layer, com.oplus.anim.model.layer.b bVar, et6 et6Var) {
        super(effectiveAnimationDrawable, layer);
        this.E = bVar;
        t54 t54Var = new t54(effectiveAnimationDrawable, this, new z8i("__container", layer.n(), false), et6Var);
        this.D = t54Var;
        List<r54> list = Collections.EMPTY_LIST;
        t54Var.e(list, list);
    }

    @Override // com.oplus.anim.model.layer.a
    public void G(wka wkaVar, int i, List<wka> list, wka wkaVar2) {
        this.D.h(wkaVar, i, list, wkaVar2);
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.hl6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        this.D.a(rectF, this.o, z);
    }

    @Override // com.oplus.anim.model.layer.a
    public void t(@NonNull Canvas canvas, Matrix matrix, int i) {
        this.D.c(canvas, matrix, i);
    }

    @Override // com.oplus.anim.model.layer.a
    @Nullable
    public by1 v() {
        by1 by1VarV = super.v();
        return by1VarV != null ? by1VarV : this.E.v();
    }

    @Override // com.oplus.anim.model.layer.a
    @Nullable
    public ql6 x() {
        ql6 ql6VarX = super.x();
        return ql6VarX != null ? ql6VarX : this.E.x();
    }
}
