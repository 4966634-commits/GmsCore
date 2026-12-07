package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.Layer;
import com.oplus.aiunit.vision.ib1;
import com.oplus.aiunit.vision.id0;
import com.oplus.aiunit.vision.p5b;
import com.oplus.aiunit.vision.sao;
import com.oplus.aiunit.vision.sy7;
import com.oplus.aiunit.vision.t9o;
import com.oplus.aiunit.vision.vma;
import com.oplus.aiunit.vision.x3b;
import com.oplus.aiunit.vision.xka;
import com.oplus.aiunit.vision.y5b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class b extends com.airbnb.lottie.model.layer.a {

    @Nullable
    public ib1<Float, Float> E;
    public final List<com.airbnb.lottie.model.layer.a> F;
    public final RectF G;
    public final RectF H;
    public final Paint I;
    public float J;
    public boolean K;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            a = iArr;
            try {
                iArr[Layer.MatteType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Layer.MatteType.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(LottieDrawable lottieDrawable, Layer layer, List<Layer> list, x3b x3bVar) {
        int i;
        com.airbnb.lottie.model.layer.a aVar;
        super(lottieDrawable, layer);
        this.F = new ArrayList();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new Paint();
        this.K = true;
        id0 id0VarV = layer.v();
        if (id0VarV != null) {
            sy7 sy7VarA = id0VarV.a();
            this.E = sy7VarA;
            i(sy7VarA);
            this.E.a(this);
        } else {
            this.E = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(x3bVar.k().size());
        int size = list.size() - 1;
        com.airbnb.lottie.model.layer.a aVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = list.get(size);
            com.airbnb.lottie.model.layer.a aVarU = com.airbnb.lottie.model.layer.a.u(this, layer2, lottieDrawable, x3bVar);
            if (aVarU != null) {
                longSparseArray.put(aVarU.z().e(), aVarU);
                if (aVar2 != null) {
                    aVar2.I(aVarU);
                    aVar2 = null;
                } else {
                    this.F.add(0, aVarU);
                    int i2 = a.a[layer2.i().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        aVar2 = aVarU;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            com.airbnb.lottie.model.layer.a aVar3 = (com.airbnb.lottie.model.layer.a) longSparseArray.get(longSparseArray.keyAt(i));
            if (aVar3 != null && (aVar = (com.airbnb.lottie.model.layer.a) longSparseArray.get(aVar3.z().k())) != null) {
                aVar3.K(aVar);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void H(xka xkaVar, int i, List<xka> list, xka xkaVar2) {
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            this.F.get(i2).f(xkaVar, i, list, xkaVar2);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void J(boolean z) {
        super.J(z);
        Iterator<com.airbnb.lottie.model.layer.a> it = this.F.iterator();
        while (it.hasNext()) {
            it.next().J(z);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void L(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        if (vma.g()) {
            vma.b("CompositionLayer#setProgress");
        }
        this.J = f;
        super.L(f);
        if (this.E != null) {
            f = ((this.E.h().floatValue() * this.q.c().i()) - this.q.c().p()) / (this.p.M().e() + 0.01f);
        }
        if (this.E == null) {
            f -= this.q.s();
        }
        if (this.q.w() != 0.0f && !"__container".equals(this.q.j())) {
            f /= this.q.w();
        }
        for (int size = this.F.size() - 1; size >= 0; size--) {
            this.F.get(size).L(f);
        }
        if (vma.g()) {
            vma.c("CompositionLayer#setProgress");
        }
    }

    public float O() {
        return this.J;
    }

    public void P(boolean z) {
        this.K = z;
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.il6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        for (int size = this.F.size() - 1; size >= 0; size--) {
            this.G.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.F.get(size).a(this.G, this.o, true);
            rectF.union(this.G);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        super.h(t, y5bVar);
        if (t == p5b.E) {
            if (y5bVar == null) {
                ib1<Float, Float> ib1Var = this.E;
                if (ib1Var != null) {
                    ib1Var.o(null);
                    return;
                }
                return;
            }
            sao saoVar = new sao(y5bVar);
            this.E = saoVar;
            saoVar.a(this);
            i(this.E);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(Canvas canvas, Matrix matrix, int i) {
        if (vma.g()) {
            vma.b("CompositionLayer#draw");
        }
        this.H.set(0.0f, 0.0f, this.q.m(), this.q.l());
        matrix.mapRect(this.H);
        boolean z = this.p.i0() && this.F.size() > 1 && i != 255;
        if (z) {
            this.I.setAlpha(i);
            t9o.n(canvas, this.H, this.I);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.F.size() - 1; size >= 0; size--) {
            if (((this.K || !"__container".equals(this.q.j())) && !this.H.isEmpty()) ? canvas.clipRect(this.H) : true) {
                this.F.get(size).c(canvas, matrix, i);
            }
        }
        canvas.restore();
        if (vma.g()) {
            vma.c("CompositionLayer#draw");
        }
    }
}
