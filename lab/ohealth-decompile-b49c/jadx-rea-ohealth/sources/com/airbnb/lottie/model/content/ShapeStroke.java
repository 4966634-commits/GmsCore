package com.airbnb.lottie.model.content;

import android.graphics.Paint;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.oplus.aiunit.vision.gd0;
import com.oplus.aiunit.vision.id0;
import com.oplus.aiunit.vision.iql;
import com.oplus.aiunit.vision.md0;
import com.oplus.aiunit.vision.r64;
import com.oplus.aiunit.vision.s54;
import com.oplus.aiunit.vision.x3b;
import java.util.List;

/* loaded from: classes9.dex */
public class ShapeStroke implements r64 {
    public final String a;

    @Nullable
    public final id0 b;
    public final List<id0> c;
    public final gd0 d;
    public final md0 e;
    public final id0 f;
    public final LineCapType g;
    public final LineJoinType h;
    public final float i;
    public final boolean j;

    public enum LineCapType {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int i = a.a[ordinal()];
            return i != 1 ? i != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public enum LineJoinType {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int i = a.b[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[LineJoinType.values().length];
            b = iArr;
            try {
                iArr[LineJoinType.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[LineJoinType.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[LineJoinType.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[LineCapType.values().length];
            a = iArr2;
            try {
                iArr2[LineCapType.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[LineCapType.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[LineCapType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ShapeStroke(String str, @Nullable id0 id0Var, List<id0> list, gd0 gd0Var, md0 md0Var, id0 id0Var2, LineCapType lineCapType, LineJoinType lineJoinType, float f, boolean z) {
        this.a = str;
        this.b = id0Var;
        this.c = list;
        this.d = gd0Var;
        this.e = md0Var;
        this.f = id0Var2;
        this.g = lineCapType;
        this.h = lineJoinType;
        this.i = f;
        this.j = z;
    }

    @Override // com.oplus.aiunit.vision.r64
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        return new iql(lottieDrawable, aVar, this);
    }

    public LineCapType b() {
        return this.g;
    }

    public gd0 c() {
        return this.d;
    }

    public id0 d() {
        return this.b;
    }

    public LineJoinType e() {
        return this.h;
    }

    public List<id0> f() {
        return this.c;
    }

    public float g() {
        return this.i;
    }

    public String h() {
        return this.a;
    }

    public md0 i() {
        return this.e;
    }

    public id0 j() {
        return this.f;
    }

    public boolean k() {
        return this.j;
    }
}
