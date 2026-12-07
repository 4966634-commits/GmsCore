package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes2.dex */
public class r21 implements Handler.Callback {
    public ViewPager i;
    public Handler j = new Handler(Looper.getMainLooper(), this);
    public int k;
    public boolean l;

    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            r21.this.l = true;
            r21.this.d();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            r21.this.l = false;
            r21.this.c();
        }
    }

    public final void b() {
        this.i.addOnAttachStateChangeListener(new a());
    }

    public void c() {
        this.j.removeMessages(1);
    }

    public void d() {
        if (this.l) {
            f();
        }
    }

    public void e(ViewPager viewPager, int i) {
        this.k = i;
        if (this.i == viewPager) {
            return;
        }
        this.i = viewPager;
        b();
    }

    public void f() {
        if (this.k > 1) {
            g(4000L);
        } else {
            hnp.a("BannerRotateHelper", "[startRotate] mBannerCount <= 1 and not rotate.");
        }
    }

    public final void g(long j) {
        this.j.removeMessages(1);
        this.j.sendEmptyMessageDelayed(1, j);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) throws Resources.NotFoundException {
        ViewPager viewPager = this.i;
        if (viewPager != null) {
            this.i.setCurrentItem(viewPager.getCurrentItem() + 1);
            g(4000L);
        }
        return true;
    }
}
