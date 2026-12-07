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
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.model.layer.Layer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class c7n extends com.airbnb.lottie.model.layer.a {
    public final StringBuilder E;
    public final RectF F;
    public final Matrix G;
    public final Paint H;
    public final Paint I;
    public final Map<v38, List<u54>> J;
    public final LongSparseArray<String> K;
    public final List<d> L;
    public final b7n M;
    public final LottieDrawable N;
    public final x3b O;
    public TextRangeUnits P;

    @Nullable
    public ib1<Integer, Integer> Q;

    @Nullable
    public ib1<Integer, Integer> R;

    @Nullable
    public ib1<Integer, Integer> S;

    @Nullable
    public ib1<Integer, Integer> T;

    @Nullable
    public ib1<Float, Float> U;

    @Nullable
    public ib1<Float, Float> V;

    @Nullable
    public ib1<Float, Float> W;

    @Nullable
    public ib1<Float, Float> X;

    @Nullable
    public ib1<Integer, Integer> Y;

    @Nullable
    public ib1<Float, Float> Z;

    @Nullable
    public ib1<Typeface, Typeface> a0;

    @Nullable
    public ib1<Integer, Integer> b0;

    @Nullable
    public ib1<Integer, Integer> c0;

    @Nullable
    public ib1<Integer, Integer> d0;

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

    public c7n(LottieDrawable lottieDrawable, Layer layer) {
        fe0 fe0Var;
        fe0 fe0Var2;
        md0 md0Var;
        fe0 fe0Var3;
        md0 md0Var2;
        fe0 fe0Var4;
        md0 md0Var3;
        ge0 ge0Var;
        md0 md0Var4;
        ge0 ge0Var2;
        id0 id0Var;
        ge0 ge0Var3;
        id0 id0Var2;
        ge0 ge0Var4;
        gd0 gd0Var;
        ge0 ge0Var5;
        gd0 gd0Var2;
        super(lottieDrawable, layer);
        this.E = new StringBuilder(2);
        this.F = new RectF();
        this.G = new Matrix();
        this.H = new a(1);
        this.I = new b(1);
        this.J = new HashMap();
        this.K = new LongSparseArray<>();
        this.L = new ArrayList();
        this.P = TextRangeUnits.INDEX;
        this.N = lottieDrawable;
        this.O = layer.c();
        b7n b7nVarA = layer.t().a();
        this.M = b7nVarA;
        b7nVarA.a(this);
        i(b7nVarA);
        ce0 ce0VarU = layer.u();
        if (ce0VarU != null && (ge0Var5 = ce0VarU.a) != null && (gd0Var2 = ge0Var5.a) != null) {
            ib1<Integer, Integer> ib1VarA = gd0Var2.a();
            this.Q = ib1VarA;
            ib1VarA.a(this);
            i(this.Q);
        }
        if (ce0VarU != null && (ge0Var4 = ce0VarU.a) != null && (gd0Var = ge0Var4.b) != null) {
            ib1<Integer, Integer> ib1VarA2 = gd0Var.a();
            this.S = ib1VarA2;
            ib1VarA2.a(this);
            i(this.S);
        }
        if (ce0VarU != null && (ge0Var3 = ce0VarU.a) != null && (id0Var2 = ge0Var3.c) != null) {
            sy7 sy7VarA = id0Var2.a();
            this.U = sy7VarA;
            sy7VarA.a(this);
            i(this.U);
        }
        if (ce0VarU != null && (ge0Var2 = ce0VarU.a) != null && (id0Var = ge0Var2.d) != null) {
            sy7 sy7VarA2 = id0Var.a();
            this.W = sy7VarA2;
            sy7VarA2.a(this);
            i(this.W);
        }
        if (ce0VarU != null && (ge0Var = ce0VarU.a) != null && (md0Var4 = ge0Var.e) != null) {
            ib1<Integer, Integer> ib1VarA3 = md0Var4.a();
            this.Y = ib1VarA3;
            ib1VarA3.a(this);
            i(this.Y);
        }
        if (ce0VarU != null && (fe0Var4 = ce0VarU.b) != null && (md0Var3 = fe0Var4.a) != null) {
            ib1<Integer, Integer> ib1VarA4 = md0Var3.a();
            this.b0 = ib1VarA4;
            ib1VarA4.a(this);
            i(this.b0);
        }
        if (ce0VarU != null && (fe0Var3 = ce0VarU.b) != null && (md0Var2 = fe0Var3.b) != null) {
            ib1<Integer, Integer> ib1VarA5 = md0Var2.a();
            this.c0 = ib1VarA5;
            ib1VarA5.a(this);
            i(this.c0);
        }
        if (ce0VarU != null && (fe0Var2 = ce0VarU.b) != null && (md0Var = fe0Var2.c) != null) {
            ib1<Integer, Integer> ib1VarA6 = md0Var.a();
            this.d0 = ib1VarA6;
            ib1VarA6.a(this);
            i(this.d0);
        }
        if (ce0VarU == null || (fe0Var = ce0VarU.b) == null) {
            return;
        }
        this.P = fe0Var.d;
    }

    public final String O(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!d0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.K.containsKey(j)) {
            return this.K.get(j);
        }
        this.E.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.E.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.E.toString();
        this.K.put(j, string);
        return string;
    }

    public final void P(DocumentData documentData, int i, int i2) {
        ib1<Integer, Integer> ib1Var = this.R;
        if (ib1Var != null) {
            this.H.setColor(ib1Var.h().intValue());
        } else if (this.Q == null || !c0(i2)) {
            this.H.setColor(documentData.h);
        } else {
            this.H.setColor(this.Q.h().intValue());
        }
        ib1<Integer, Integer> ib1Var2 = this.T;
        if (ib1Var2 != null) {
            this.I.setColor(ib1Var2.h().intValue());
        } else if (this.S == null || !c0(i2)) {
            this.I.setColor(documentData.i);
        } else {
            this.I.setColor(this.S.h().intValue());
        }
        int iIntValue = 100;
        int iIntValue2 = this.x.h() == null ? 100 : this.x.h().h().intValue();
        if (this.Y != null && c0(i2)) {
            iIntValue = this.Y.h().intValue();
        }
        int iRound = Math.round(((((iIntValue2 * 255.0f) / 100.0f) * (iIntValue / 100.0f)) * i) / 255.0f);
        this.H.setAlpha(iRound);
        this.I.setAlpha(iRound);
        ib1<Float, Float> ib1Var3 = this.V;
        if (ib1Var3 != null) {
            this.I.setStrokeWidth(ib1Var3.h().floatValue());
        } else if (this.U == null || !c0(i2)) {
            this.I.setStrokeWidth(documentData.j * t9o.e());
        } else {
            this.I.setStrokeWidth(this.U.h().floatValue());
        }
    }

    public final void Q(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public final void R(v38 v38Var, float f, DocumentData documentData, Canvas canvas, int i, int i2) {
        P(documentData, i2, i);
        List<u54> listZ = Z(v38Var);
        for (int i3 = 0; i3 < listZ.size(); i3++) {
            Path path = listZ.get(i3).getPath();
            path.computeBounds(this.F, false);
            this.G.reset();
            this.G.preTranslate(0.0f, (-documentData.g) * t9o.e());
            this.G.preScale(f, f);
            path.transform(this.G);
            if (documentData.k) {
                U(path, this.H, canvas);
                U(path, this.I, canvas);
            } else {
                U(path, this.I, canvas);
                U(path, this.H, canvas);
            }
        }
    }

    public final void S(String str, DocumentData documentData, Canvas canvas, int i, int i2) {
        P(documentData, i2, i);
        if (documentData.k) {
            Q(str, this.H, canvas);
            Q(str, this.I, canvas);
        } else {
            Q(str, this.I, canvas);
            Q(str, this.H, canvas);
        }
    }

    public final void T(String str, DocumentData documentData, Canvas canvas, float f, int i, int i2) {
        int length = 0;
        while (length < str.length()) {
            String strO = this.O(str, length);
            c7n c7nVar = this;
            DocumentData documentData2 = documentData;
            c7nVar.S(strO, documentData2, canvas, i + length, i2);
            canvas.translate(c7nVar.H.measureText(strO) + f, 0.0f);
            length += strO.length();
            this = c7nVar;
            documentData = documentData2;
        }
    }

    public final void U(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    public final void V(String str, DocumentData documentData, p38 p38Var, Canvas canvas, float f, float f2, float f3, int i) {
        c7n c7nVar;
        DocumentData documentData2;
        Canvas canvas2;
        float f4;
        int i2;
        int i3 = 0;
        while (i3 < str.length()) {
            v38 v38Var = this.O.c().get(v38.c(str.charAt(i3), p38Var.a(), p38Var.c()));
            if (v38Var == null) {
                c7nVar = this;
                documentData2 = documentData;
                canvas2 = canvas;
                f4 = f2;
                i2 = i;
            } else {
                c7nVar = this;
                documentData2 = documentData;
                canvas2 = canvas;
                f4 = f2;
                i2 = i;
                c7nVar.R(v38Var, f4, documentData2, canvas2, i3, i2);
                canvas2.translate((((float) v38Var.b()) * f4 * t9o.e()) + f3, 0.0f);
            }
            i3++;
            this = c7nVar;
            f2 = f4;
            documentData = documentData2;
            canvas = canvas2;
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(DocumentData documentData, p38 p38Var, Canvas canvas, int i) {
        float fFloatValue;
        int size;
        int i2;
        float f;
        int i3;
        c7n c7nVar = this;
        DocumentData documentData2 = documentData;
        p38 p38Var2 = p38Var;
        Typeface typefaceB0 = c7nVar.b0(p38Var2);
        if (typefaceB0 == null) {
            return;
        }
        String str = documentData2.a;
        c7nVar.N.d0();
        c7nVar.H.setTypeface(typefaceB0);
        ib1<Float, Float> ib1Var = c7nVar.Z;
        float fFloatValue2 = ib1Var != null ? ib1Var.h().floatValue() : documentData2.c;
        c7nVar.H.setTextSize(t9o.e() * fFloatValue2);
        c7nVar.I.setTypeface(c7nVar.H.getTypeface());
        c7nVar.I.setTextSize(c7nVar.H.getTextSize());
        float f2 = documentData2.e / 10.0f;
        ib1<Float, Float> ib1Var2 = c7nVar.X;
        if (ib1Var2 == null) {
            ib1<Float, Float> ib1Var3 = c7nVar.W;
            if (ib1Var3 != null) {
                fFloatValue = ib1Var3.h().floatValue();
            }
            float fE = ((f2 * t9o.e()) * fFloatValue2) / 100.0f;
            List<String> listA0 = c7nVar.a0(str);
            size = listA0.size();
            int i4 = -1;
            i2 = 0;
            int length = 0;
            while (i2 < size) {
                String str2 = listA0.get(i2);
                PointF pointF = documentData2.m;
                float f3 = fE;
                List<d> listF0 = c7nVar.f0(str2, pointF == null ? 0.0f : pointF.x, p38Var2, 0.0f, f3, false);
                int i5 = 0;
                while (i5 < listF0.size()) {
                    d dVar = listF0.get(i5);
                    i4++;
                    canvas.save();
                    if (c7nVar.e0(canvas, documentData2, i4, dVar.b)) {
                        f = f3;
                        i3 = length;
                        c7nVar.T(dVar.a, documentData2, canvas, f, i3, i);
                    } else {
                        f = f3;
                        i3 = length;
                    }
                    length = i3 + dVar.a.length();
                    canvas.restore();
                    i5++;
                    c7nVar = this;
                    documentData2 = documentData;
                    f3 = f;
                }
                fE = f3;
                i2++;
                c7nVar = this;
                documentData2 = documentData;
                p38Var2 = p38Var;
            }
        }
        fFloatValue = ib1Var2.h().floatValue();
        f2 += fFloatValue;
        float fE2 = ((f2 * t9o.e()) * fFloatValue2) / 100.0f;
        List<String> listA02 = c7nVar.a0(str);
        size = listA02.size();
        int i42 = -1;
        i2 = 0;
        int length2 = 0;
        while (i2 < size) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(DocumentData documentData, Matrix matrix, p38 p38Var, Canvas canvas, int i) {
        float fFloatValue;
        int i2;
        float f;
        float f2;
        c7n c7nVar = this;
        DocumentData documentData2 = documentData;
        ib1<Float, Float> ib1Var = c7nVar.Z;
        float fFloatValue2 = (ib1Var != null ? ib1Var.h().floatValue() : documentData2.c) / 100.0f;
        float fG = t9o.g(matrix);
        List<String> listA0 = c7nVar.a0(documentData2.a);
        int size = listA0.size();
        float f3 = documentData2.e / 10.0f;
        ib1<Float, Float> ib1Var2 = c7nVar.X;
        if (ib1Var2 == null) {
            ib1<Float, Float> ib1Var3 = c7nVar.W;
            if (ib1Var3 != null) {
                fFloatValue = ib1Var3.h().floatValue();
            }
            float f4 = f3;
            int i3 = -1;
            i2 = 0;
            while (i2 < size) {
                String str = listA0.get(i2);
                PointF pointF = documentData2.m;
                List<d> listF0 = c7nVar.f0(str, pointF == null ? 0.0f : pointF.x, p38Var, fFloatValue2, f4, true);
                int i4 = 0;
                while (i4 < listF0.size()) {
                    d dVar = listF0.get(i4);
                    i3++;
                    canvas.save();
                    if (c7nVar.e0(canvas, documentData2, i3, dVar.b)) {
                        float f5 = fFloatValue2;
                        DocumentData documentData3 = documentData2;
                        f = f4;
                        f2 = fG;
                        c7nVar.V(dVar.a, documentData3, p38Var, canvas, f2, f5, f, i);
                        fFloatValue2 = f5;
                    } else {
                        f = f4;
                        f2 = fG;
                    }
                    canvas.restore();
                    i4++;
                    c7nVar = this;
                    fG = f2;
                    f4 = f;
                    documentData2 = documentData;
                }
                i2++;
                c7nVar = this;
                f4 = f4;
                documentData2 = documentData;
            }
        }
        fFloatValue = ib1Var2.h().floatValue();
        f3 += fFloatValue;
        float f42 = f3;
        int i32 = -1;
        i2 = 0;
        while (i2 < size) {
        }
    }

    public final d Y(int i) {
        for (int size = this.L.size(); size < i; size++) {
            this.L.add(new d(null));
        }
        return this.L.get(i - 1);
    }

    public final List<u54> Z(v38 v38Var) {
        if (this.J.containsKey(v38Var)) {
            return this.J.get(v38Var);
        }
        List<a9i> listA = v38Var.a();
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new u54(this.N, this, listA.get(i), this.O));
        }
        this.J.put(v38Var, arrayList);
        return arrayList;
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.il6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.O.b().width(), this.O.b().height());
    }

    public final List<String> a0(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    @Nullable
    public final Typeface b0(p38 p38Var) {
        Typeface typefaceH;
        ib1<Typeface, Typeface> ib1Var = this.a0;
        if (ib1Var != null && (typefaceH = ib1Var.h()) != null) {
            return typefaceH;
        }
        Typeface typefaceE0 = this.N.e0(p38Var);
        return typefaceE0 != null ? typefaceE0 : p38Var.d();
    }

    public final boolean c0(int i) {
        int length = this.M.h().a.length();
        ib1<Integer, Integer> ib1Var = this.b0;
        if (ib1Var == null || this.c0 == null) {
            return true;
        }
        int iMin = Math.min(ib1Var.h().intValue(), this.c0.h().intValue());
        int iMax = Math.max(this.b0.h().intValue(), this.c0.h().intValue());
        ib1<Integer, Integer> ib1Var2 = this.d0;
        if (ib1Var2 != null) {
            int iIntValue = ib1Var2.h().intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.P == TextRangeUnits.INDEX) {
            return i >= iMin && i < iMax;
        }
        float f = (i / length) * 100.0f;
        return f >= ((float) iMin) && f < ((float) iMax);
    }

    public final boolean d0(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 8 || Character.getType(i) == 19;
    }

    public final boolean e0(Canvas canvas, DocumentData documentData, int i, float f) {
        PointF pointF = documentData.l;
        PointF pointF2 = documentData.m;
        float fE = t9o.e();
        float f2 = (i * documentData.f * fE) + (pointF == null ? 0.0f : (documentData.f * fE) + pointF.y);
        if (this.N.K() && pointF2 != null && pointF != null && f2 >= pointF.y + pointF2.y + documentData.c) {
            return false;
        }
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = c.a[documentData.d.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else if (i2 == 3) {
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
        return true;
    }

    public final List<d> f0(String str, float f, p38 p38Var, float f2, float f3, boolean z) {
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
                v38 v38Var = this.O.c().get(v38.c(cCharAt, p38Var.a(), p38Var.c()));
                if (v38Var != null) {
                    fMeasureText = ((float) v38Var.b()) * f2 * t9o.e();
                }
            } else {
                fMeasureText = this.H.measureText(str.substring(i4, i4 + 1));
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
                d dVarY = Y(i);
                if (i3 == i2) {
                    dVarY.c(str.substring(i2, i4).trim(), (f4 - f7) - ((r9.length() - r7.length()) * f6));
                    i2 = i4;
                    i3 = i2;
                    f4 = f7;
                    f5 = f4;
                } else {
                    dVarY.c(str.substring(i2, i3 - 1).trim(), ((f4 - f5) - ((r7.length() - r13.length()) * f6)) - f6);
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            Y(i).c(str.substring(i2), f4);
        }
        return this.L.subList(0, i);
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        super.h(t, y5bVar);
        if (t == p5b.a) {
            ib1<Integer, Integer> ib1Var = this.R;
            if (ib1Var != null) {
                G(ib1Var);
            }
            if (y5bVar == null) {
                this.R = null;
                return;
            }
            sao saoVar = new sao(y5bVar);
            this.R = saoVar;
            saoVar.a(this);
            i(this.R);
            return;
        }
        if (t == p5b.b) {
            ib1<Integer, Integer> ib1Var2 = this.T;
            if (ib1Var2 != null) {
                G(ib1Var2);
            }
            if (y5bVar == null) {
                this.T = null;
                return;
            }
            sao saoVar2 = new sao(y5bVar);
            this.T = saoVar2;
            saoVar2.a(this);
            i(this.T);
            return;
        }
        if (t == p5b.s) {
            ib1<Float, Float> ib1Var3 = this.V;
            if (ib1Var3 != null) {
                G(ib1Var3);
            }
            if (y5bVar == null) {
                this.V = null;
                return;
            }
            sao saoVar3 = new sao(y5bVar);
            this.V = saoVar3;
            saoVar3.a(this);
            i(this.V);
            return;
        }
        if (t == p5b.t) {
            ib1<Float, Float> ib1Var4 = this.X;
            if (ib1Var4 != null) {
                G(ib1Var4);
            }
            if (y5bVar == null) {
                this.X = null;
                return;
            }
            sao saoVar4 = new sao(y5bVar);
            this.X = saoVar4;
            saoVar4.a(this);
            i(this.X);
            return;
        }
        if (t == p5b.F) {
            ib1<Float, Float> ib1Var5 = this.Z;
            if (ib1Var5 != null) {
                G(ib1Var5);
            }
            if (y5bVar == null) {
                this.Z = null;
                return;
            }
            sao saoVar5 = new sao(y5bVar);
            this.Z = saoVar5;
            saoVar5.a(this);
            i(this.Z);
            return;
        }
        if (t != p5b.M) {
            if (t == p5b.O) {
                this.M.r(y5bVar);
                return;
            }
            return;
        }
        ib1<Typeface, Typeface> ib1Var6 = this.a0;
        if (ib1Var6 != null) {
            G(ib1Var6);
        }
        if (y5bVar == null) {
            this.a0 = null;
            return;
        }
        sao saoVar6 = new sao(y5bVar);
        this.a0 = saoVar6;
        saoVar6.a(this);
        i(this.a0);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(Canvas canvas, Matrix matrix, int i) {
        Canvas canvas2;
        DocumentData documentDataH = this.M.h();
        p38 p38Var = this.O.g().get(documentDataH.b);
        if (p38Var == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        P(documentDataH, i, 0);
        if (this.N.Z0()) {
            canvas2 = canvas;
            X(documentDataH, matrix, p38Var, canvas2, i);
        } else {
            canvas2 = canvas;
            W(documentDataH, p38Var, canvas2, i);
        }
        canvas2.restore();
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
