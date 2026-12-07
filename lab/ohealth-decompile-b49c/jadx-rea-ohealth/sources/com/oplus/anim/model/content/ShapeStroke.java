package com.oplus.anim.model.content;

import android.graphics.Paint;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.et6;
import com.oplus.aiunit.vision.fd0;
import com.oplus.aiunit.vision.hd0;
import com.oplus.aiunit.vision.hql;
import com.oplus.aiunit.vision.ld0;
import com.oplus.aiunit.vision.q64;
import com.oplus.aiunit.vision.r54;
import com.oplus.anim.EffectiveAnimationDrawable;
import java.util.List;

/* loaded from: classes7.dex */
public class ShapeStroke implements q64 {
    public final String a;

    @Nullable
    public final hd0 b;
    public final List<hd0> c;
    public final fd0 d;
    public final ld0 e;
    public final hd0 f;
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

    public ShapeStroke(String str, @Nullable hd0 hd0Var, List<hd0> list, fd0 fd0Var, ld0 ld0Var, hd0 hd0Var2, LineCapType lineCapType, LineJoinType lineJoinType, float f, boolean z) {
        this.a = str;
        this.b = hd0Var;
        this.c = list;
        this.d = fd0Var;
        this.e = ld0Var;
        this.f = hd0Var2;
        this.g = lineCapType;
        this.h = lineJoinType;
        this.i = f;
        this.j = z;
    }

    @Override // com.oplus.aiunit.vision.q64
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        return new hql(effectiveAnimationDrawable, aVar, this);
    }

    public LineCapType b() {
        return this.g;
    }

    public fd0 c() {
        return this.d;
    }

    public hd0 d() {
        return this.b;
    }

    public LineJoinType e() {
        return this.h;
    }

    public List<hd0> f() {
        return this.c;
    }

    public float g() {
        return this.i;
    }

    public String h() {
        return this.a;
    }

    public ld0 i() {
        return this.e;
    }

    public hd0 j() {
        return this.f;
    }

    public boolean k() {
        return this.j;
    }
}
