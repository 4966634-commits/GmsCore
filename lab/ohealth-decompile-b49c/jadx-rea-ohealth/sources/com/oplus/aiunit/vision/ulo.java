package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Deprecated
/* loaded from: classes9.dex */
public abstract class ulo<T extends View, Z> extends ff1<Z> {
    public static boolean o;
    public static int p = com.bumptech.glide.R$id.glide_custom_view_target_tag;
    public final T j;
    public final a k;

    @Nullable
    public View.OnAttachStateChangeListener l;
    public boolean m;
    public boolean n;

    @VisibleForTesting
    public static final class a {

        @Nullable
        @VisibleForTesting
        public static Integer e;
        public final View a;
        public final List<bqi> b = new ArrayList();
        public boolean c;

        @Nullable
        public ViewTreeObserverOnPreDrawListenerC0573a d;

        /* renamed from: com.oplus.aiunit.vision.ulo$a$a, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC0573a implements ViewTreeObserver.OnPreDrawListener {
            public final WeakReference<a> i;

            public ViewTreeObserverOnPreDrawListenerC0573a(@NonNull a aVar) {
                this.i = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.i.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        public a(@NonNull View view) {
            this.a = view;
        }

        public static int c(@NonNull Context context) {
            if (e == null) {
                Display defaultDisplay = ((WindowManager) pse.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return e.intValue();
        }

        public void a() {
            if (this.b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        public void b() {
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.d);
            }
            this.d = null;
            this.b.clear();
        }

        public void d(@NonNull bqi bqiVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                bqiVar.d(iG, iF);
                return;
            }
            if (!this.b.contains(bqiVar)) {
                this.b.add(bqiVar);
            }
            if (this.d == null) {
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0573a viewTreeObserverOnPreDrawListenerC0573a = new ViewTreeObserverOnPreDrawListenerC0573a(this);
                this.d = viewTreeObserverOnPreDrawListenerC0573a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0573a);
            }
        }

        public final int e(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.c && this.a.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.a.getContext());
        }

        public final int f() {
            int paddingTop = this.a.getPaddingTop() + this.a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return e(this.a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        public final int g() {
            int paddingLeft = this.a.getPaddingLeft() + this.a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return e(this.a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        public final boolean h(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        public final boolean i(int i, int i2) {
            return h(i) && h(i2);
        }

        public final void j(int i, int i2) {
            Iterator it = new ArrayList(this.b).iterator();
            while (it.hasNext()) {
                ((bqi) it.next()).d(i, i2);
            }
        }

        public void k(@NonNull bqi bqiVar) {
            this.b.remove(bqiVar);
        }
    }

    public ulo(@NonNull T t) {
        this.j = (T) pse.d(t);
        this.k = new a(t);
    }

    @Override // com.oplus.aiunit.vision.ff1, com.oplus.aiunit.vision.ikm
    public void a(@Nullable gxg gxgVar) {
        m(gxgVar);
    }

    @Override // com.oplus.aiunit.vision.ff1, com.oplus.aiunit.vision.ikm
    @CallSuper
    public void c(@Nullable Drawable drawable) {
        super.c(drawable);
        this.k.b();
        if (this.m) {
            return;
        }
        l();
    }

    @Override // com.oplus.aiunit.vision.ikm
    @CallSuper
    public void d(@NonNull bqi bqiVar) {
        this.k.k(bqiVar);
    }

    @Override // com.oplus.aiunit.vision.ff1, com.oplus.aiunit.vision.ikm
    @CallSuper
    public void g(@Nullable Drawable drawable) {
        super.g(drawable);
        k();
    }

    @Override // com.oplus.aiunit.vision.ff1, com.oplus.aiunit.vision.ikm
    @Nullable
    public gxg getRequest() {
        Object objJ = j();
        if (objJ == null) {
            return null;
        }
        if (objJ instanceof gxg) {
            return (gxg) objJ;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // com.oplus.aiunit.vision.ikm
    @CallSuper
    public void i(@NonNull bqi bqiVar) {
        this.k.d(bqiVar);
    }

    @Nullable
    public final Object j() {
        return this.j.getTag(p);
    }

    public final void k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.l;
        if (onAttachStateChangeListener == null || this.n) {
            return;
        }
        this.j.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.n = true;
    }

    public final void l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.l;
        if (onAttachStateChangeListener == null || !this.n) {
            return;
        }
        this.j.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.n = false;
    }

    public final void m(@Nullable Object obj) {
        o = true;
        this.j.setTag(p, obj);
    }

    public String toString() {
        return "Target for: " + this.j;
    }
}
