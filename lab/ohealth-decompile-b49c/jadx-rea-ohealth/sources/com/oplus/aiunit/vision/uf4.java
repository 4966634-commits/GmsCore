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
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class uf4<T extends View, Z> implements ikm<Z> {

    @IdRes
    public static final int n = com.bumptech.glide.R$id.glide_custom_view_target_tag;
    public final a i;
    public final T j;

    @Nullable
    public View.OnAttachStateChangeListener k;
    public boolean l;
    public boolean m;

    @VisibleForTesting
    public static final class a {

        @Nullable
        @VisibleForTesting
        public static Integer e;
        public final View a;
        public final List<bqi> b = new ArrayList();
        public boolean c;

        @Nullable
        public ViewTreeObserverOnPreDrawListenerC0571a d;

        /* renamed from: com.oplus.aiunit.vision.uf4$a$a, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC0571a implements ViewTreeObserver.OnPreDrawListener {
            public final WeakReference<a> i;

            public ViewTreeObserverOnPreDrawListenerC0571a(@NonNull a aVar) {
                this.i = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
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
                ViewTreeObserverOnPreDrawListenerC0571a viewTreeObserverOnPreDrawListenerC0571a = new ViewTreeObserverOnPreDrawListenerC0571a(this);
                this.d = viewTreeObserverOnPreDrawListenerC0571a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0571a);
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
            if (Log.isLoggable("CustomViewTarget", 4)) {
                Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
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

    public uf4(@NonNull T t) {
        this.j = (T) pse.d(t);
        this.i = new a(t);
    }

    @Nullable
    private Object b() {
        return this.j.getTag(n);
    }

    private void e() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.k;
        if (onAttachStateChangeListener == null || this.m) {
            return;
        }
        this.j.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.m = true;
    }

    private void j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.k;
        if (onAttachStateChangeListener == null || !this.m) {
            return;
        }
        this.j.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.m = false;
    }

    private void m(@Nullable Object obj) {
        this.j.setTag(n, obj);
    }

    @Override // com.oplus.aiunit.vision.ikm
    public final void a(@Nullable gxg gxgVar) {
        m(gxgVar);
    }

    @Override // com.oplus.aiunit.vision.ikm
    public final void c(@Nullable Drawable drawable) {
        this.i.b();
        k(drawable);
        if (this.l) {
            return;
        }
        j();
    }

    @Override // com.oplus.aiunit.vision.ikm
    public final void d(@NonNull bqi bqiVar) {
        this.i.k(bqiVar);
    }

    @Override // com.oplus.aiunit.vision.ikm
    public final void g(@Nullable Drawable drawable) {
        e();
        l(drawable);
    }

    @Override // com.oplus.aiunit.vision.ikm
    @Nullable
    public final gxg getRequest() {
        Object objB = b();
        if (objB == null) {
            return null;
        }
        if (objB instanceof gxg) {
            return (gxg) objB;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // com.oplus.aiunit.vision.ikm
    public final void i(@NonNull bqi bqiVar) {
        this.i.d(bqiVar);
    }

    public abstract void k(@Nullable Drawable drawable);

    public void l(@Nullable Drawable drawable) {
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onDestroy() {
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onStart() {
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onStop() {
    }

    public String toString() {
        return "Target for: " + this.j;
    }
}
