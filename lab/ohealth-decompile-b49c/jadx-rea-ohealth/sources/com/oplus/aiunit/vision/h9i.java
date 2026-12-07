package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.Layer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public class h9i extends com.airbnb.lottie.model.layer.a {
    public final u54 E;
    public final com.airbnb.lottie.model.layer.b F;

    public h9i(LottieDrawable lottieDrawable, Layer layer, com.airbnb.lottie.model.layer.b bVar, x3b x3bVar) {
        super(lottieDrawable, layer);
        this.F = bVar;
        u54 u54Var = new u54(lottieDrawable, this, new a9i("__container", layer.o(), false), x3bVar);
        this.E = u54Var;
        List<s54> list = Collections.EMPTY_LIST;
        u54Var.e(list, list);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void H(xka xkaVar, int i, List<xka> list, xka xkaVar2) {
        this.E.f(xkaVar, i, list, xkaVar2);
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.il6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        this.E.a(rectF, this.o, z);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(@NonNull Canvas canvas, Matrix matrix, int i) {
        this.E.c(canvas, matrix, i);
    }

    @Override // com.airbnb.lottie.model.layer.a
    @Nullable
    public cy1 w() {
        cy1 cy1VarW = super.w();
        return cy1VarW != null ? cy1VarW : this.F.w();
    }

    @Override // com.airbnb.lottie.model.layer.a
    @Nullable
    public rl6 y() {
        rl6 rl6VarY = super.y();
        return rl6VarY != null ? rl6VarY : this.F.y();
    }
}
