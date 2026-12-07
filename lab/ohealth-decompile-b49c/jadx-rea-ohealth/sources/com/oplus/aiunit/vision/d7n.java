package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.DocumentData;
import com.oplus.anim.model.layer.Layer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class d7n extends com.oplus.anim.model.layer.a {
    public final StringBuilder D;
    public final RectF E;
    public final Matrix F;
    public final Paint G;
    public final Paint H;
    public final Map<u38, List<t54>> I;
    public final LongSparseArray<String> J;
    public final List<d> K;
    public final a7n L;
    public final EffectiveAnimationDrawable M;
    public final et6 N;

    @Nullable
    public jb1<Integer, Integer> O;

    @Nullable
    public jb1<Integer, Integer> P;

    @Nullable
    public jb1<Integer, Integer> Q;

    @Nullable
    public jb1<Integer, Integer> R;

    @Nullable
    public jb1<Float, Float> S;

    @Nullable
    public jb1<Float, Float> T;

    @Nullable
    public jb1<Float, Float> U;

    @Nullable
    public jb1<Float, Float> V;

    @Nullable
    public jb1<Float, Float> W;

    @Nullable
    public jb1<Typeface, Typeface> X;

    public class a extends Paint {
        public a(int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    public class b extends Paint {
        public b(int i) {
            super(i);
            setStyle(Paint.Style.STROKE);
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            a = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public d7n(EffectiveAnimationDrawable effectiveAnimationDrawable, Layer layer) {
        hd0 hd0Var;
        hd0 hd0Var2;
        fd0 fd0Var;
        fd0 fd0Var2;
        super(effectiveAnimationDrawable, layer);
        this.D = new StringBuilder(2);
        this.E = new RectF();
        this.F = new Matrix();
        this.G = new a(1);
        this.H = new b(1);
        this.I = new HashMap();
        this.J = new LongSparseArray<>();
        this.K = new ArrayList();
        this.M = effectiveAnimationDrawable;
        this.N = layer.b();
        a7n a7nVarA = layer.s().a();
        this.L = a7nVarA;
        a7nVarA.a(this);
        i(a7nVarA);
        be0 be0VarT = layer.t();
        if (be0VarT != null && (fd0Var2 = be0VarT.a) != null) {
            jb1<Integer, Integer> jb1VarA = fd0Var2.a();
            this.O = jb1VarA;
            jb1VarA.a(this);
            i(this.O);
        }
        if (be0VarT != null && (fd0Var = be0VarT.b) != null) {
            jb1<Integer, Integer> jb1VarA2 = fd0Var.a();
            this.Q = jb1VarA2;
            jb1VarA2.a(this);
            i(this.Q);
        }
        if (be0VarT != null && (hd0Var2 = be0VarT.c) != null) {
            jb1<Float, Float> jb1VarA3 = hd0Var2.a();
            this.S = jb1VarA3;
            jb1VarA3.a(this);
            i(this.S);
        }
        if (be0VarT == null || (hd0Var = be0VarT.d) == null) {
            return;
        }
        jb1<Float, Float> jb1VarA4 = hd0Var.a();
        this.U = jb1VarA4;
        jb1VarA4.a(this);
        i(this.U);
    }

    public final String N(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!b0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.J.containsKey(j)) {
            return this.J.get(j);
        }
        this.D.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.D.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.D.toString();
        this.J.put(j, string);
        return string;
    }

    public final void O(DocumentData documentData, Matrix matrix) {
        jb1<Integer, Integer> jb1Var = this.P;
        if (jb1Var != null) {
            this.G.setColor(jb1Var.h().intValue());
        } else {
            jb1<Integer, Integer> jb1Var2 = this.O;
            if (jb1Var2 != null) {
                this.G.setColor(jb1Var2.h().intValue());
            } else {
                this.G.setColor(documentData.h);
            }
        }
        jb1<Integer, Integer> jb1Var3 = this.R;
        if (jb1Var3 != null) {
            this.H.setColor(jb1Var3.h().intValue());
        } else {
            jb1<Integer, Integer> jb1Var4 = this.Q;
            if (jb1Var4 != null) {
                this.H.setColor(jb1Var4.h().intValue());
            } else {
                this.H.setColor(documentData.i);
            }
        }
        int iIntValue = ((this.x.h() == null ? 100 : this.x.h().h().intValue()) * 255) / 100;
        this.G.setAlpha(iIntValue);
        this.H.setAlpha(iIntValue);
        jb1<Float, Float> jb1Var5 = this.T;
        if (jb1Var5 != null) {
            this.H.setStrokeWidth(jb1Var5.h().floatValue());
            return;
        }
        jb1<Float, Float> jb1Var6 = this.S;
        if (jb1Var6 != null) {
            this.H.setStrokeWidth(jb1Var6.h().floatValue());
        } else {
            this.H.setStrokeWidth(documentData.j * fao.e());
        }
    }

    public final void P(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public final void Q(u38 u38Var, float f, DocumentData documentData, Canvas canvas) {
        List<t54> listY = Y(u38Var);
        for (int i = 0; i < listY.size(); i++) {
            Path path = listY.get(i).getPath();
            path.computeBounds(this.E, false);
            this.F.reset();
            this.F.preTranslate(0.0f, (-documentData.g) * fao.e());
            this.F.preScale(f, f);
            path.transform(this.F);
            if (documentData.k) {
                T(path, this.G, canvas);
                T(path, this.H, canvas);
            } else {
                T(path, this.H, canvas);
                T(path, this.G, canvas);
            }
        }
    }

    public final void R(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.k) {
            P(str, this.G, canvas);
            P(str, this.H, canvas);
        } else {
            P(str, this.H, canvas);
            P(str, this.G, canvas);
        }
    }

    public final void S(String str, DocumentData documentData, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strN = N(str, length);
            length += strN.length();
            R(strN, documentData, canvas);
            canvas.translate(this.G.measureText(strN) + f, 0.0f);
        }
    }

    public final void T(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    public final void U(String str, DocumentData documentData, o38 o38Var, Canvas canvas, float f, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            u38 u38Var = this.N.c().get(u38.c(str.charAt(i), o38Var.a(), o38Var.c()));
            if (u38Var != null) {
                Q(u38Var, f2, documentData, canvas);
                canvas.translate((((float) u38Var.b()) * f2 * fao.e()) + f3, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(DocumentData documentData, o38 o38Var, Canvas canvas) {
        float fFloatValue;
        int size;
        int i;
        Typeface typefaceA0 = a0(o38Var);
        if (typefaceA0 == null) {
            return;
        }
        String str = documentData.a;
        this.M.V();
        this.G.setTypeface(typefaceA0);
        jb1<Float, Float> jb1Var = this.W;
        float fFloatValue2 = jb1Var != null ? jb1Var.h().floatValue() : documentData.c;
        this.G.setTextSize(fao.e() * fFloatValue2);
        this.H.setTypeface(this.G.getTypeface());
        this.H.setTextSize(this.G.getTextSize());
        float f = documentData.e / 10.0f;
        jb1<Float, Float> jb1Var2 = this.V;
        if (jb1Var2 == null) {
            jb1<Float, Float> jb1Var3 = this.U;
            if (jb1Var3 != null) {
                fFloatValue = jb1Var3.h().floatValue();
            }
            float fE = ((f * fao.e()) * fFloatValue2) / 100.0f;
            List<String> listZ = Z(str);
            size = listZ.size();
            i = 0;
            int i2 = -1;
            while (i < size) {
                String str2 = listZ.get(i);
                PointF pointF = documentData.m;
                float f2 = pointF == null ? 0.0f : pointF.x;
                d7n d7nVar = this;
                o38 o38Var2 = o38Var;
                List<d> listD0 = d7nVar.d0(str2, f2, o38Var2, 0.0f, fE, false);
                for (int i3 = 0; i3 < listD0.size(); i3++) {
                    d dVar = listD0.get(i3);
                    i2++;
                    canvas.save();
                    d7nVar.c0(canvas, documentData, i2, dVar.b);
                    d7nVar.S(dVar.a, documentData, canvas, fE);
                    canvas.restore();
                }
                i++;
                this = d7nVar;
                o38Var = o38Var2;
            }
        }
        fFloatValue = jb1Var2.h().floatValue();
        f += fFloatValue;
        float fE2 = ((f * fao.e()) * fFloatValue2) / 100.0f;
        List<String> listZ2 = Z(str);
        size = listZ2.size();
        i = 0;
        int i22 = -1;
        while (i < size) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(DocumentData documentData, Matrix matrix, o38 o38Var, Canvas canvas) {
        float fFloatValue;
        int i;
        d7n d7nVar = this;
        DocumentData documentData2 = documentData;
        jb1<Float, Float> jb1Var = d7nVar.W;
        float fFloatValue2 = (jb1Var != null ? jb1Var.h().floatValue() : documentData2.c) / 100.0f;
        float fH = fao.h(matrix);
        List<String> listZ = d7nVar.Z(documentData2.a);
        int size = listZ.size();
        float f = documentData2.e / 10.0f;
        jb1<Float, Float> jb1Var2 = d7nVar.V;
        if (jb1Var2 == null) {
            jb1<Float, Float> jb1Var3 = d7nVar.U;
            if (jb1Var3 != null) {
                fFloatValue = jb1Var3.h().floatValue();
            }
            float f2 = f;
            int i2 = -1;
            i = 0;
            while (i < size) {
                String str = listZ.get(i);
                PointF pointF = documentData2.m;
                List<d> listD0 = d7nVar.d0(str, pointF == null ? 0.0f : pointF.x, o38Var, fFloatValue2, f2, true);
                int i3 = 0;
                while (i3 < listD0.size()) {
                    d dVar = listD0.get(i3);
                    i2++;
                    canvas.save();
                    d7nVar.c0(canvas, documentData2, i2, dVar.b);
                    float f3 = fFloatValue2;
                    DocumentData documentData3 = documentData2;
                    float f4 = f2;
                    d7nVar.U(dVar.a, documentData3, o38Var, canvas, fH, f3, f4);
                    fFloatValue2 = f3;
                    canvas.restore();
                    i3++;
                    d7nVar = this;
                    f2 = f4;
                    documentData2 = documentData;
                }
                i++;
                d7nVar = this;
                f2 = f2;
                documentData2 = documentData;
            }
        }
        fFloatValue = jb1Var2.h().floatValue();
        f += fFloatValue;
        float f22 = f;
        int i22 = -1;
        i = 0;
        while (i < size) {
        }
    }

    public final d X(int i) {
        for (int size = this.K.size(); size < i; size++) {
            this.K.add(new d(null));
        }
        return this.K.get(i - 1);
    }

    public final List<t54> Y(u38 u38Var) {
        if (this.I.containsKey(u38Var)) {
            return this.I.get(u38Var);
        }
        List<z8i> listA = u38Var.a();
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new t54(this.M, this, listA.get(i), this.N));
        }
        this.I.put(u38Var, arrayList);
        return arrayList;
    }

    public final List<String> Z(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.hl6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.N.b().width(), this.N.b().height());
    }

    @Nullable
    public final Typeface a0(o38 o38Var) {
        Typeface typefaceH;
        jb1<Typeface, Typeface> jb1Var = this.X;
        if (jb1Var != null && (typefaceH = jb1Var.h()) != null) {
            return typefaceH;
        }
        Typeface typefaceW = this.M.W(o38Var);
        return typefaceW != null ? typefaceW : o38Var.d();
    }

    public final boolean b0(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 8 || Character.getType(i) == 19;
    }

    public final void c0(Canvas canvas, DocumentData documentData, int i, float f) {
        PointF pointF = documentData.l;
        PointF pointF2 = documentData.m;
        float fE = fao.e();
        float f2 = (i * documentData.f * fE) + (pointF == null ? 0.0f : (documentData.f * fE) + pointF.y);
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = c.a[documentData.d.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else {
            if (i2 != 3) {
                return;
            }
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
    }

    public final List<d> d0(String str, float f, o38 o38Var, float f2, float f3, boolean z) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                u38 u38Var = this.N.c().get(u38.c(cCharAt, o38Var.a(), o38Var.c()));
                if (u38Var != null) {
                    fMeasureText = ((float) u38Var.b()) * f2 * fao.e();
                }
            } else {
                fMeasureText = this.G.measureText(str.substring(i4, i4 + 1));
            }
            float f7 = fMeasureText + f3;
            if (cCharAt == ' ') {
                z2 = true;
                f6 = f7;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = f7;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                d dVarX = X(i);
                if (i3 == i2) {
                    dVarX.c(str.substring(i2, i4).trim(), (f4 - f7) - ((r9.length() - r7.length()) * f6));
                    i2 = i4;
                    i3 = i2;
                    f4 = f7;
                    f5 = f4;
                } else {
                    dVarX.c(str.substring(i2, i3 - 1).trim(), ((f4 - f5) - ((r7.length() - r13.length()) * f6)) - f6);
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            X(i).c(str.substring(i2), f4);
        }
        return this.K.subList(0, i);
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.yka
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        super.g(t, uu6Var);
        if (t == tt6.a) {
            jb1<Integer, Integer> jb1Var = this.P;
            if (jb1Var != null) {
                F(jb1Var);
            }
            if (uu6Var == null) {
                this.P = null;
                return;
            }
            rao raoVar = new rao(uu6Var);
            this.P = raoVar;
            raoVar.a(this);
            i(this.P);
            return;
        }
        if (t == tt6.b) {
            jb1<Integer, Integer> jb1Var2 = this.R;
            if (jb1Var2 != null) {
                F(jb1Var2);
            }
            if (uu6Var == null) {
                this.R = null;
                return;
            }
            rao raoVar2 = new rao(uu6Var);
            this.R = raoVar2;
            raoVar2.a(this);
            i(this.R);
            return;
        }
        if (t == tt6.s) {
            jb1<Float, Float> jb1Var3 = this.T;
            if (jb1Var3 != null) {
                F(jb1Var3);
            }
            if (uu6Var == null) {
                this.T = null;
                return;
            }
            rao raoVar3 = new rao(uu6Var);
            this.T = raoVar3;
            raoVar3.a(this);
            i(this.T);
            return;
        }
        if (t == tt6.t) {
            jb1<Float, Float> jb1Var4 = this.V;
            if (jb1Var4 != null) {
                F(jb1Var4);
            }
            if (uu6Var == null) {
                this.V = null;
                return;
            }
            rao raoVar4 = new rao(uu6Var);
            this.V = raoVar4;
            raoVar4.a(this);
            i(this.V);
            return;
        }
        if (t == tt6.F) {
            jb1<Float, Float> jb1Var5 = this.W;
            if (jb1Var5 != null) {
                F(jb1Var5);
            }
            if (uu6Var == null) {
                this.W = null;
                return;
            }
            rao raoVar5 = new rao(uu6Var);
            this.W = raoVar5;
            raoVar5.a(this);
            i(this.W);
            return;
        }
        if (t != tt6.M) {
            if (t == tt6.O) {
                this.L.q(uu6Var);
                return;
            }
            return;
        }
        jb1<Typeface, Typeface> jb1Var6 = this.X;
        if (jb1Var6 != null) {
            F(jb1Var6);
        }
        if (uu6Var == null) {
            this.X = null;
            return;
        }
        rao raoVar6 = new rao(uu6Var);
        this.X = raoVar6;
        raoVar6.a(this);
        i(this.X);
    }

    @Override // com.oplus.anim.model.layer.a
    public void t(Canvas canvas, Matrix matrix, int i) {
        DocumentData documentDataH = this.L.h();
        o38 o38Var = this.N.g().get(documentDataH.b);
        if (o38Var == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        O(documentDataH, matrix);
        if (this.M.L0()) {
            W(documentDataH, matrix, o38Var, canvas);
        } else {
            V(documentDataH, o38Var, canvas);
        }
        canvas.restore();
    }

    public static class d {
        public String a;
        public float b;

        public d() {
            this.a = "";
            this.b = 0.0f;
        }

        public void c(String str, float f) {
            this.a = str;
            this.b = f;
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }
}
