package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.Priority;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public class hxg<TranscodeType> extends qd1<hxg<TranscodeType>> implements Cloneable {
    public static final xyg i0 = new xyg().f(ta6.c).f0(Priority.LOW).o0(true);
    public final Context I;
    public final tyg L;
    public final Class<TranscodeType> M;
    public final com.bumptech.glide.a Q;
    public final com.bumptech.glide.c R;

    @NonNull
    public wtn<?, ? super TranscodeType> W;

    @Nullable
    public Object X;

    @Nullable
    public List<syg<TranscodeType>> Y;

    @Nullable
    public hxg<TranscodeType> Z;

    @Nullable
    public hxg<TranscodeType> d0;

    @Nullable
    public Float e0;
    public boolean f0 = true;
    public boolean g0;
    public boolean h0;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Priority.values().length];
            b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public hxg(@NonNull com.bumptech.glide.a aVar, tyg tygVar, Class<TranscodeType> cls, Context context) {
        this.Q = aVar;
        this.L = tygVar;
        this.M = cls;
        this.I = context;
        this.W = tygVar.r(cls);
        this.R = aVar.i();
        E0(tygVar.p());
        a(tygVar.q());
    }

    public final gxg A0(Object obj, ikm<TranscodeType> ikmVar, @Nullable syg<TranscodeType> sygVar, @Nullable RequestCoordinator requestCoordinator, wtn<?, ? super TranscodeType> wtnVar, Priority priority, int i, int i2, qd1<?> qd1Var, Executor executor) {
        com.bumptech.glide.request.a aVar;
        if (this.d0 != null) {
            aVar = new com.bumptech.glide.request.a(obj, requestCoordinator);
            requestCoordinator = aVar;
        } else {
            aVar = null;
        }
        gxg gxgVarB0 = B0(obj, ikmVar, sygVar, requestCoordinator, wtnVar, priority, i, i2, qd1Var, executor);
        if (aVar == null) {
            return gxgVarB0;
        }
        int iU = this.d0.u();
        int iT = this.d0.t();
        if (e9o.v(i, i2) && !this.d0.Q()) {
            iU = qd1Var.u();
            iT = qd1Var.t();
        }
        int i3 = iT;
        hxg<TranscodeType> hxgVar = this.d0;
        com.bumptech.glide.request.a aVar2 = aVar;
        aVar2.o(gxgVarB0, hxgVar.A0(obj, ikmVar, sygVar, aVar2, hxgVar.W, hxgVar.x(), iU, i3, this.d0, executor));
        return aVar2;
    }

    public final gxg B0(Object obj, ikm<TranscodeType> ikmVar, syg<TranscodeType> sygVar, @Nullable RequestCoordinator requestCoordinator, wtn<?, ? super TranscodeType> wtnVar, Priority priority, int i, int i2, qd1<?> qd1Var, Executor executor) {
        hxg<TranscodeType> hxgVar = this.Z;
        if (hxgVar == null) {
            if (this.e0 == null) {
                return T0(obj, ikmVar, sygVar, qd1Var, requestCoordinator, wtnVar, priority, i, i2, executor);
            }
            com.bumptech.glide.request.b bVar = new com.bumptech.glide.request.b(obj, requestCoordinator);
            bVar.n(T0(obj, ikmVar, sygVar, qd1Var, bVar, wtnVar, priority, i, i2, executor), T0(obj, ikmVar, sygVar, qd1Var.clone().n0(this.e0.floatValue()), bVar, wtnVar, D0(priority), i, i2, executor));
            return bVar;
        }
        if (this.h0) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        wtn<?, ? super TranscodeType> wtnVar2 = hxgVar.f0 ? wtnVar : hxgVar.W;
        Priority priorityX = hxgVar.J() ? this.Z.x() : D0(priority);
        int iU = this.Z.u();
        int iT = this.Z.t();
        if (e9o.v(i, i2) && !this.Z.Q()) {
            iU = qd1Var.u();
            iT = qd1Var.t();
        }
        com.bumptech.glide.request.b bVar2 = new com.bumptech.glide.request.b(obj, requestCoordinator);
        gxg gxgVarT0 = T0(obj, ikmVar, sygVar, qd1Var, bVar2, wtnVar, priority, i, i2, executor);
        this.h0 = true;
        hxg<TranscodeType> hxgVar2 = this.Z;
        gxg gxgVarA0 = hxgVar2.A0(obj, ikmVar, sygVar, bVar2, wtnVar2, priorityX, iU, iT, hxgVar2, executor);
        this.h0 = false;
        bVar2.n(gxgVarT0, gxgVarA0);
        return bVar2;
    }

    @Override // com.oplus.aiunit.vision.qd1
    @CheckResult
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public hxg<TranscodeType> clone() {
        hxg<TranscodeType> hxgVar = (hxg) super.clone();
        hxgVar.W = hxgVar.W.clone();
        if (hxgVar.Y != null) {
            hxgVar.Y = new ArrayList(hxgVar.Y);
        }
        hxg<TranscodeType> hxgVar2 = hxgVar.Z;
        if (hxgVar2 != null) {
            hxgVar.Z = hxgVar2.clone();
        }
        hxg<TranscodeType> hxgVar3 = hxgVar.d0;
        if (hxgVar3 != null) {
            hxgVar.d0 = hxgVar3.clone();
        }
        return hxgVar;
    }

    @NonNull
    public final Priority D0(@NonNull Priority priority) {
        int i = a.b[priority.ordinal()];
        if (i == 1) {
            return Priority.NORMAL;
        }
        if (i == 2) {
            return Priority.HIGH;
        }
        if (i == 3 || i == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + x());
    }

    @SuppressLint({"CheckResult"})
    public final void E0(List<syg<Object>> list) {
        Iterator<syg<Object>> it = list.iterator();
        while (it.hasNext()) {
            w0((syg) it.next());
        }
    }

    @NonNull
    public <Y extends ikm<TranscodeType>> Y F0(@NonNull Y y) {
        return (Y) H0(y, null, q27.b());
    }

    public final <Y extends ikm<TranscodeType>> Y G0(@NonNull Y y, @Nullable syg<TranscodeType> sygVar, qd1<?> qd1Var, Executor executor) {
        pse.d(y);
        if (!this.g0) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        gxg gxgVarZ0 = z0(y, sygVar, qd1Var, executor);
        gxg request = y.getRequest();
        if (gxgVarZ0.g(request) && !J0(qd1Var, request)) {
            if (!((gxg) pse.d(request)).isRunning()) {
                request.j();
            }
            return y;
        }
        this.L.m(y);
        y.a(gxgVarZ0);
        this.L.D(y, gxgVarZ0);
        return y;
    }

    @NonNull
    public <Y extends ikm<TranscodeType>> Y H0(@NonNull Y y, @Nullable syg<TranscodeType> sygVar, Executor executor) {
        return (Y) G0(y, sygVar, this, executor);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ulo<ImageView, TranscodeType> I0(@NonNull ImageView imageView) {
        hxg<TranscodeType> hxgVarU;
        e9o.b();
        pse.d(imageView);
        if (!P() && N() && imageView.getScaleType() != null) {
            switch (a.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    hxgVarU = clone().U();
                    break;
                case 2:
                    hxgVarU = clone().V();
                    break;
                case 3:
                case 4:
                case 5:
                    hxgVarU = clone().X();
                    break;
                case 6:
                    hxgVarU = clone().V();
                    break;
            }
        } else {
            hxgVarU = this;
        }
        return (ulo) G0(this.R.a(imageView, this.M), null, hxgVarU, q27.b());
    }

    public final boolean J0(qd1<?> qd1Var, gxg gxgVar) {
        return !qd1Var.I() && gxgVar.f();
    }

    @NonNull
    @CheckResult
    public hxg<TranscodeType> K0(@Nullable syg<TranscodeType> sygVar) {
        if (G()) {
            return clone().K0(sygVar);
        }
        this.Y = null;
        return w0(sygVar);
    }

    @NonNull
    @CheckResult
    public hxg<TranscodeType> L0(@Nullable Drawable drawable) {
        return R0(drawable).a(xyg.y0(ta6.b));
    }

    @NonNull
    @CheckResult
    public hxg<TranscodeType> M0(@Nullable Uri uri) {
        return S0(uri, R0(uri));
    }

    @NonNull
    @CheckResult
    public hxg<TranscodeType> N0(@Nullable File file) {
        return R0(file);
    }

    @NonNull
    @CheckResult
    public hxg<TranscodeType> O0(@Nullable @DrawableRes @RawRes Integer num) {
        return y0(R0(num));
    }

    @NonNull
    @CheckResult
    public hxg<TranscodeType> P0(@Nullable Object obj) {
        return R0(obj);
    }

    @NonNull
    @CheckResult
    public hxg<TranscodeType> Q0(@Nullable String str) {
        return R0(str);
    }

    @NonNull
    public final hxg<TranscodeType> R0(@Nullable Object obj) {
        if (G()) {
            return clone().R0(obj);
        }
        this.X = obj;
        this.g0 = true;
        return k0();
    }

    public final hxg<TranscodeType> S0(@Nullable Uri uri, hxg<TranscodeType> hxgVar) {
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? hxgVar : y0(hxgVar);
    }

    public final gxg T0(Object obj, ikm<TranscodeType> ikmVar, syg<TranscodeType> sygVar, qd1<?> qd1Var, RequestCoordinator requestCoordinator, wtn<?, ? super TranscodeType> wtnVar, Priority priority, int i, int i2, Executor executor) {
        Context context = this.I;
        com.bumptech.glide.c cVar = this.R;
        return SingleRequest.y(context, cVar, obj, this.X, this.M, qd1Var, i, i2, priority, ikmVar, sygVar, this.Y, requestCoordinator, cVar.f(), wtnVar.b(), executor);
    }

    @NonNull
    public ikm<TranscodeType> U0() {
        return V0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    public ikm<TranscodeType> V0(int i, int i2) {
        return F0(xve.e(this.L, i, i2));
    }

    @NonNull
    public ha8<TranscodeType> W0() {
        return X0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    public ha8<TranscodeType> X0(int i, int i2) {
        qyg qygVar = new qyg(i, i2);
        return (ha8) H0(qygVar, qygVar, q27.a());
    }

    @NonNull
    @CheckResult
    public hxg<TranscodeType> Y0(@NonNull wtn<?, ? super TranscodeType> wtnVar) {
        if (G()) {
            return clone().Y0(wtnVar);
        }
        this.W = (wtn) pse.d(wtnVar);
        this.f0 = false;
        return k0();
    }

    @Override // com.oplus.aiunit.vision.qd1
    public boolean equals(Object obj) {
        if (obj instanceof hxg) {
            hxg hxgVar = (hxg) obj;
            if (super.equals(hxgVar) && Objects.equals(this.M, hxgVar.M) && this.W.equals(hxgVar.W) && Objects.equals(this.X, hxgVar.X) && Objects.equals(this.Y, hxgVar.Y) && Objects.equals(this.Z, hxgVar.Z) && Objects.equals(this.d0, hxgVar.d0) && Objects.equals(this.e0, hxgVar.e0) && this.f0 == hxgVar.f0 && this.g0 == hxgVar.g0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.qd1
    public int hashCode() {
        return e9o.r(this.g0, e9o.r(this.f0, e9o.q(this.e0, e9o.q(this.d0, e9o.q(this.Z, e9o.q(this.Y, e9o.q(this.X, e9o.q(this.W, e9o.q(this.M, super.hashCode())))))))));
    }

    @NonNull
    @CheckResult
    public hxg<TranscodeType> w0(@Nullable syg<TranscodeType> sygVar) {
        if (G()) {
            return clone().w0(sygVar);
        }
        if (sygVar != null) {
            if (this.Y == null) {
                this.Y = new ArrayList();
            }
            this.Y.add(sygVar);
        }
        return k0();
    }

    @Override // com.oplus.aiunit.vision.qd1
    @NonNull
    @CheckResult
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public hxg<TranscodeType> a(@NonNull qd1<?> qd1Var) {
        pse.d(qd1Var);
        return (hxg) super.a(qd1Var);
    }

    public final hxg<TranscodeType> y0(hxg<TranscodeType> hxgVar) {
        return hxgVar.p0(this.I.getTheme()).m0(kc0.c(this.I));
    }

    public final gxg z0(ikm<TranscodeType> ikmVar, @Nullable syg<TranscodeType> sygVar, qd1<?> qd1Var, Executor executor) {
        return A0(new Object(), ikmVar, sygVar, null, this.W, qd1Var.x(), qd1Var.u(), qd1Var.t(), qd1Var, executor);
    }
}
