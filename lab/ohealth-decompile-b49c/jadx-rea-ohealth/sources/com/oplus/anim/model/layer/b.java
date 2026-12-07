package com.oplus.anim.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.collection.LongSparseArray;
import com.oplus.aiunit.vision.et6;
import com.oplus.aiunit.vision.fao;
import com.oplus.aiunit.vision.hd0;
import com.oplus.aiunit.vision.ima;
import com.oplus.aiunit.vision.jb1;
import com.oplus.aiunit.vision.rao;
import com.oplus.aiunit.vision.tt6;
import com.oplus.aiunit.vision.uu6;
import com.oplus.aiunit.vision.wka;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.layer.Layer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class b extends com.oplus.anim.model.layer.a {

    @Nullable
    public jb1<Float, Float> D;
    public final List<com.oplus.anim.model.layer.a> E;
    public final RectF F;
    public final RectF G;
    public final Paint H;
    public boolean I;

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

    public b(EffectiveAnimationDrawable effectiveAnimationDrawable, Layer layer, List<Layer> list, et6 et6Var) {
        int i;
        com.oplus.anim.model.layer.a aVar;
        super(effectiveAnimationDrawable, layer);
        this.E = new ArrayList();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new Paint();
        this.I = true;
        hd0 hd0VarU = layer.u();
        if (hd0VarU != null) {
            jb1<Float, Float> jb1VarA = hd0VarU.a();
            this.D = jb1VarA;
            i(jb1VarA);
            this.D.a(this);
        } else {
            this.D = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(et6Var.k().size());
        int size = list.size() - 1;
        com.oplus.anim.model.layer.a aVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = list.get(size);
            com.oplus.anim.model.layer.a aVarU = com.oplus.anim.model.layer.a.u(this, layer2, effectiveAnimationDrawable, et6Var);
            if (aVarU != null) {
                longSparseArray.put(aVarU.y().d(), aVarU);
                if (aVar2 != null) {
                    aVar2.H(aVarU);
                    aVar2 = null;
                } else {
                    this.E.add(0, aVarU);
                    int i2 = a.a[layer2.h().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        aVar2 = aVarU;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            com.oplus.anim.model.layer.a aVar3 = (com.oplus.anim.model.layer.a) longSparseArray.get(longSparseArray.keyAt(i));
            if (aVar3 != null && (aVar = (com.oplus.anim.model.layer.a) longSparseArray.get(aVar3.y().j())) != null) {
                aVar3.J(aVar);
            }
        }
    }

    @Override // com.oplus.anim.model.layer.a
    public void G(wka wkaVar, int i, List<wka> list, wka wkaVar2) {
        for (int i2 = 0; i2 < this.E.size(); i2++) {
            this.E.get(i2).h(wkaVar, i, list, wkaVar2);
        }
    }

    @Override // com.oplus.anim.model.layer.a
    public void I(boolean z) {
        super.I(z);
        Iterator<com.oplus.anim.model.layer.a> it = this.E.iterator();
        while (it.hasNext()) {
            it.next().I(z);
        }
    }

    @Override // com.oplus.anim.model.layer.a
    public void K(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        super.K(f);
        if (this.D != null) {
            f = ((this.D.h().floatValue() * this.q.b().i()) - this.q.b().p()) / (this.p.F().e() + 0.01f);
        }
        if (this.D == null) {
            f -= this.q.r();
        }
        if (this.q.v() != 0.0f && !"__container".equals(this.q.i())) {
            f /= this.q.v();
        }
        for (int size = this.E.size() - 1; size >= 0; size--) {
            this.E.get(size).K(f);
        }
    }

    public void N(boolean z) {
        this.I = z;
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.hl6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        for (int size = this.E.size() - 1; size >= 0; size--) {
            this.F.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.E.get(size).a(this.F, this.o, true);
            rectF.union(this.F);
        }
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.yka
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        super.g(t, uu6Var);
        if (t == tt6.E) {
            if (uu6Var == null) {
                jb1<Float, Float> jb1Var = this.D;
                if (jb1Var != null) {
                    jb1Var.n(null);
                    return;
                }
                return;
            }
            rao raoVar = new rao(uu6Var);
            this.D = raoVar;
            raoVar.a(this);
            i(this.D);
        }
    }

    @Override // com.oplus.anim.model.layer.a
    public void t(Canvas canvas, Matrix matrix, int i) {
        ima.a("CompositionLayer#draw");
        this.G.set(0.0f, 0.0f, this.q.l(), this.q.k());
        matrix.mapRect(this.G);
        boolean z = this.p.a0() && this.E.size() > 1 && i != 255;
        if (z) {
            this.H.setAlpha(i);
            fao.o(canvas, this.G, this.H);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.E.size() - 1; size >= 0; size--) {
            if (((this.I || !"__container".equals(this.q.i())) && !this.G.isEmpty()) ? canvas.clipRect(this.G) : true) {
                this.E.get(size).c(canvas, matrix, i);
            }
        }
        canvas.restore();
        ima.b("CompositionLayer#draw");
    }
}
