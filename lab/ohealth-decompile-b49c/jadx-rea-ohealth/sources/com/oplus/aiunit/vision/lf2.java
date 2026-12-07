package com.oplus.aiunit.vision;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Interpolator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.ExoPlayer;
import java.util.Locale;

/* loaded from: classes9.dex */
public class lf2 {
    public static final int[] m = {R.attr.state_pressed};
    public static final int[] n = new int[0];
    public View a;
    public final float b;
    public float c;
    public final Rect d;
    public Drawable e;
    public final c f;
    public int g;
    public final e h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    public static class b {
        public final c a;
        public int b;
        public int c;
        public boolean d = true;
        public Drawable e;
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;

        public b(c cVar) {
            this.a = cVar;
            this.b = cVar.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_wight);
            this.c = cVar.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_min_height);
            this.h = cVar.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_margin_top);
            this.i = cVar.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_margin_bottom);
            this.j = cVar.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_drawable_default_inset);
            this.k = cVar.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_drawable_pressed_inset);
            Context context = cVar.getCOUIScrollableView().getContext();
            int i = com.support.scrollbar.R$color.coui_scrollbar_color;
            this.f = ContextCompat.getColor(context, i);
            this.g = ContextCompat.getColor(cVar.getCOUIScrollableView().getContext(), i);
        }

        public lf2 a() {
            if (this.e == null) {
                this.e = b();
            }
            return new lf2(this.a, this.b, this.c, this.e, this.d);
        }

        public final Drawable b() {
            StateListDrawable stateListDrawable = new StateListDrawable();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(this.g);
            float f = this.b / 2.0f;
            gradientDrawable.setCornerRadius(f);
            int[] iArr = lf2.m;
            int i = this.k;
            stateListDrawable.addState(iArr, new InsetDrawable((Drawable) gradientDrawable, i, this.h, i, this.i));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(this.f);
            gradientDrawable2.setCornerRadius(f);
            int[] iArr2 = lf2.n;
            int i2 = this.j;
            stateListDrawable.addState(iArr2, new InsetDrawable((Drawable) gradientDrawable2, i2, this.h, i2, this.i));
            return stateListDrawable;
        }

        public b c(int i) {
            this.i = i;
            return this;
        }

        public b d(int i) {
            this.h = i;
            return this;
        }
    }

    public interface c {
        View getCOUIScrollableView();

        int superComputeVerticalScrollExtent();

        int superComputeVerticalScrollOffset();

        int superComputeVerticalScrollRange();

        void superOnTouchEvent(MotionEvent motionEvent);
    }

    public interface d {
    }

    public static class e implements Runnable {
        public static final float[] q = {255.0f};
        public static final float[] r = {0.0f};
        public float[] l;
        public View m;
        public long o;
        public final int k = 50;
        public final Interpolator n = new Interpolator(1, 2);
        public int p = 0;
        public final int i = ViewConfiguration.getScrollDefaultDelay();
        public final int j = ViewConfiguration.getScrollBarFadeDuration();

        public e(ViewConfiguration viewConfiguration, View view) {
            this.m = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view;
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = this.o;
            if (jCurrentAnimationTimeMillis < j) {
                if (Math.abs(jCurrentAnimationTimeMillis - j) >= 50 || (view = this.m) == null) {
                    return;
                }
                view.post(this);
                return;
            }
            int i = (int) jCurrentAnimationTimeMillis;
            Interpolator interpolator = this.n;
            interpolator.setKeyFrame(0, i, q);
            interpolator.setKeyFrame(1, i + this.j, r);
            this.p = 2;
            this.m.invalidate();
        }
    }

    public boolean c() {
        return d(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    public boolean d(long j) {
        ViewCompat.postInvalidateOnAnimation(this.a);
        if (this.j) {
            return false;
        }
        if (this.h.p == 0) {
            j = Math.max(750L, j);
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() + j;
        e eVar = this.h;
        eVar.o = jCurrentAnimationTimeMillis;
        eVar.p = 1;
        this.a.removeCallbacks(eVar);
        this.a.postDelayed(this.h, jCurrentAnimationTimeMillis - AnimationUtils.currentAnimationTimeMillis());
        return false;
    }

    public void e(Canvas canvas) {
        i(canvas);
    }

    public final void f(StateListDrawable stateListDrawable, int i, int i2) {
        Drawable stateDrawable = stateListDrawable.getStateDrawable(i);
        if (stateDrawable instanceof InsetDrawable) {
            Drawable drawable = ((InsetDrawable) stateDrawable).getDrawable();
            if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setColor(i2);
            }
        }
    }

    public final boolean g() {
        return d(this.h.i * 4);
    }

    public void h() {
        if (this.l) {
            g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Canvas canvas) {
        boolean z;
        if (this.j) {
            this.e.setAlpha(255);
        } else {
            e eVar = this.h;
            int i = eVar.p;
            if (i == 0) {
                return;
            }
            if (i == 2) {
                z = true;
                if (eVar.l == null) {
                    eVar.l = new float[1];
                }
                float[] fArr = eVar.l;
                if (eVar.n.timeToValues(fArr) == Interpolator.Result.FREEZE_END) {
                    eVar.p = 0;
                } else {
                    this.e.setAlpha(Math.round(fArr[0]));
                }
                if (u(0)) {
                    int scrollY = this.a.getScrollY();
                    int scrollX = this.a.getScrollX();
                    Drawable drawable = this.e;
                    Rect rect = this.d;
                    drawable.setBounds(rect.left + scrollX, rect.top + scrollY, rect.right + scrollX, rect.bottom + scrollY);
                    this.e.draw(canvas);
                }
                if (z) {
                    return;
                }
                this.a.invalidate();
                return;
            }
            this.e.setAlpha(255);
        }
        z = false;
        if (u(0)) {
        }
        if (z) {
        }
    }

    public boolean j(MotionEvent motionEvent) {
        return k(motionEvent);
    }

    public final boolean k(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            return m(motionEvent);
        }
        return false;
    }

    public boolean l(MotionEvent motionEvent) {
        return m(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(MotionEvent motionEvent) {
        int iRound;
        int actionMasked = motionEvent.getActionMasked();
        float y = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                if (this.j) {
                    r(false);
                    this.j = false;
                    c();
                }
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                }
            } else if (this.j && (iRound = Math.round(y - this.c)) != 0) {
                u(iRound);
                this.c = y;
            }
        } else {
            if (this.h.p == 0) {
                this.j = false;
                return false;
            }
            if (!this.j) {
                u(0);
                float x = motionEvent.getX();
                Rect rect = this.d;
                if (y >= rect.top && y <= rect.bottom && x >= rect.left && x <= rect.right) {
                    this.j = true;
                    this.c = y;
                    this.f.superOnTouchEvent(motionEvent);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    this.f.superOnTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    r(true);
                    v(0, true);
                    this.a.removeCallbacks(this.h);
                }
            }
        }
        if (!this.j) {
            return false;
        }
        this.a.invalidate();
        this.a.getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    }

    public void n(View view, int i) {
        if (this.l && i == 0 && ViewCompat.isAttachedToWindow(this.a)) {
            g();
        }
    }

    public void o(int i) {
        if (this.l && i == 0) {
            g();
        }
    }

    public void p() {
        Drawable drawable = this.e;
        if (drawable instanceof StateListDrawable) {
            StateListDrawable stateListDrawable = (StateListDrawable) drawable;
            if (stateListDrawable.getStateCount() < 1) {
                return;
            }
            Context context = this.a.getContext();
            int i = com.support.scrollbar.R$color.coui_scrollbar_color;
            f(stateListDrawable, 0, ContextCompat.getColor(context, i));
            f(stateListDrawable, 1, ContextCompat.getColor(this.a.getContext(), i));
        }
    }

    public void q() {
        this.a = null;
    }

    public final void r(boolean z) {
        this.e.setState(z ? m : n);
        this.a.invalidate();
    }

    public void s(Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("setThumbDrawable must NOT be NULL");
        }
        this.e = drawable;
        u(0);
    }

    public void setOnCOUIScrollListener(d dVar) {
    }

    public void t(int i) {
        Rect rect = this.d;
        rect.left = rect.right - i;
        u(0);
    }

    public final boolean u(int i) {
        return v(i, false);
    }

    public final boolean v(int i, boolean z) {
        int iWidth = this.d.width();
        this.d.right = this.k ? iWidth : this.a.getWidth();
        Rect rect = this.d;
        rect.left = this.k ? 0 : rect.right - iWidth;
        int iSuperComputeVerticalScrollRange = this.f.superComputeVerticalScrollRange();
        if (iSuperComputeVerticalScrollRange <= 0) {
            return false;
        }
        int iSuperComputeVerticalScrollOffset = this.f.superComputeVerticalScrollOffset();
        int iSuperComputeVerticalScrollExtent = this.f.superComputeVerticalScrollExtent();
        int i2 = iSuperComputeVerticalScrollRange - iSuperComputeVerticalScrollExtent;
        if (i2 <= 0) {
            return false;
        }
        float f = i2;
        float f2 = (iSuperComputeVerticalScrollOffset * 1.0f) / f;
        float f3 = (iSuperComputeVerticalScrollExtent * 1.0f) / iSuperComputeVerticalScrollRange;
        int height = this.a.getHeight();
        int iMax = this.i ? Math.max(this.g, Math.round(f3 * height)) : this.g;
        Rect rect2 = this.d;
        rect2.bottom = rect2.top + iMax;
        int i3 = height - iMax;
        float f4 = i3;
        int iRound = Math.round(f2 * f4);
        Rect rect3 = this.d;
        rect3.offsetTo(rect3.left, iRound);
        if (i == 0) {
            return true;
        }
        int i4 = iRound + i;
        if (i4 <= i3) {
            i3 = i4 < 0 ? 0 : i4;
        }
        int iRound2 = Math.round(f * ((i3 * 1.0f) / f4)) - iSuperComputeVerticalScrollOffset;
        View view = this.a;
        if (view instanceof AbsListView) {
            ((AbsListView) view).smoothScrollBy(iRound2, 0);
            return true;
        }
        view.scrollBy(0, iRound2);
        return true;
    }

    public lf2(c cVar, int i, int i2, Drawable drawable, boolean z) {
        this.j = false;
        this.k = false;
        this.l = true;
        View cOUIScrollableView = cVar.getCOUIScrollableView();
        this.a = cOUIScrollableView;
        cOUIScrollableView.setVerticalScrollBarEnabled(false);
        cc2.c(this.a, false);
        Context context = this.a.getContext();
        this.k = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        this.b = context.getResources().getDisplayMetrics().density;
        this.g = this.a.getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_min_height);
        this.d = new Rect(0, 0, i, i2);
        this.e = drawable;
        this.f = cVar;
        this.h = new e(ViewConfiguration.get(context), this.a);
        this.i = z;
    }
}
