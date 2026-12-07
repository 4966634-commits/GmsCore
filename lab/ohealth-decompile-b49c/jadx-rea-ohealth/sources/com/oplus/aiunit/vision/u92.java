package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.ContentObserver;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.coui.appcompat.uiutil.AnimLevel;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.view.ViewRootManager;
import java.util.function.Consumer;

@Deprecated
/* loaded from: classes9.dex */
public class u92 {
    public View b;
    public View c;
    public boolean d;
    public Context e;
    public ViewRootManager f;
    public WindowManager g;
    public Consumer<Boolean> h;
    public float i;
    public float j;
    public float k;
    public float l;
    public int m;
    public float n;
    public boolean s;
    public final ContentObserver a = new a(new Handler(Looper.getMainLooper()));
    public float[] o = null;
    public float[] p = null;
    public float[] q = null;
    public float[] r = null;
    public boolean t = false;
    public boolean u = false;
    public boolean v = false;

    public class a extends ContentObserver {
        public a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            boolean zH = u92.this.h();
            if (u92.this.t != zH) {
                u92.this.t = zH;
                u92.this.m("BlurSettingObserver");
            }
        }
    }

    public u92(Context context) {
        this.e = context;
        g();
    }

    public static /* synthetic */ void a(u92 u92Var, Boolean bool) {
        if (u92Var.u != bool.booleanValue()) {
            u92Var.u = bool.booleanValue();
            u92Var.m("CrossWindowBlurEnabledListener");
        }
    }

    public void e() {
        if (x()) {
            if (this.v) {
                w();
                m("updateBlurState");
                return;
            }
            sd2.d("BackgroundBlurBuilder", "applyBlurBackground");
            this.t = h();
            this.e.getContentResolver().registerContentObserver(Settings.System.getUriFor("system_material_blur_enable"), false, this.a);
            this.g = (WindowManager) this.e.getSystemService("window");
            if (this.c == null) {
                throw new IllegalStateException("Must setTargetView before applyBlurBackground");
            }
            if (this.f == null) {
                if (this.b != null) {
                    this.f = new ViewRootManager(this.b);
                } else {
                    this.f = new ViewRootManager(this.c);
                }
            }
            Drawable backgroundBlurDrawable = this.f.getBackgroundBlurDrawable();
            if (this.h == null) {
                this.h = new Consumer() { // from class: com.oplus.aiunit.vision.t92
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        u92.a(this.i, (Boolean) obj);
                    }
                };
            }
            if (Build.VERSION.SDK_INT >= 31) {
                this.g.addCrossWindowBlurEnabledListener(this.h);
                this.u = this.g.isCrossWindowBlurEnabled();
            }
            w();
            if (backgroundBlurDrawable != null) {
                backgroundBlurDrawable.setAlpha((int) (this.c.getAlpha() * 255.0f));
                this.c.setBackground(backgroundBlurDrawable);
            }
            m("ApplyBlurBackground");
            this.v = true;
        }
    }

    public final OplusBlurParam f() {
        float[] fArr;
        float[] fArr2;
        OplusBlurParam oplusBlurParam = new OplusBlurParam();
        oplusBlurParam.setBlurType(2);
        boolean z = this.s;
        int i = z ? 2 : 3;
        if (z) {
            fArr = this.p;
            fArr2 = this.r;
        } else {
            fArr = this.o;
            fArr2 = this.q;
        }
        oplusBlurParam.setMaterialParams(i, fArr, fArr2);
        if (d6h.e()) {
            oplusBlurParam.setSmoothCornerWeight(this.n);
            sd2.d("BackgroundBlurBuilder", "Current version supports roundCorner when using blur");
        }
        return oplusBlurParam;
    }

    public final void g() {
        this.s = zb2.j(this.e) || cc2.a(this.e);
        this.m = this.e.getResources().getDimensionPixelSize(com.support.appcompat.R$dimen.coui_list_dialog_background_blur_radius);
    }

    public boolean h() {
        return Settings.System.getInt(this.e.getContentResolver(), "system_material_blur_enable", 0) == 1;
    }

    public void i() {
        this.f.setCornerRadius(this.i, this.j, this.k, this.l);
    }

    public void j() {
        Consumer<Boolean> consumer;
        WindowManager windowManager;
        if (Build.VERSION.SDK_INT >= 31 && (consumer = this.h) != null && (windowManager = this.g) != null) {
            windowManager.removeCrossWindowBlurEnabledListener(consumer);
        }
        this.e.getContentResolver().unregisterContentObserver(this.a);
        View view = this.c;
        if (view != null && this.f != null && view.getBackground() == this.f.getBackgroundBlurDrawable()) {
            this.c.setBackground(null);
        }
        this.f = null;
        this.v = false;
        sd2.d("BackgroundBlurBuilder", "release");
    }

    public void k(float[] fArr) {
        this.p = fArr;
    }

    public void l(float[] fArr) {
        this.o = fArr;
    }

    public final void m(String str) {
        int iH = zb2.h(this.e, com.support.appcompat.R$color.coui_list_dialog_background_color_above_blur);
        int iH2 = this.s ? zb2.h(this.e, com.support.appcompat.R$color.coui_list_dialog_background_color_no_blur_night) : zb2.h(this.e, com.support.appcompat.R$color.coui_list_dialog_background_color_no_blur_light);
        ViewRootManager viewRootManager = this.f;
        if (!this.t || !this.u) {
            iH = iH2;
        }
        viewRootManager.setColor(iH);
        this.c.invalidate();
        sd2.d("BackgroundBlurBuilder", "setBlurEnable mLastBlurState = " + this.t + ",mWindowBlurEnable = " + this.u + ",tag:" + str);
    }

    public u92 n(float f) {
        this.i = f;
        this.j = f;
        this.k = f;
        this.l = f;
        return this;
    }

    public u92 o(float f, float f2, float f3, float f4) {
        this.i = f;
        this.j = f2;
        this.k = f3;
        this.l = f4;
        return this;
    }

    public void p(float[] fArr) {
        this.r = fArr;
    }

    public void q(float[] fArr) {
        this.q = fArr;
    }

    public u92 r(View view) {
        this.b = view;
        return this;
    }

    public u92 s(float f) {
        this.n = f;
        return this;
    }

    public u92 t(View view) {
        this.c = view;
        return this;
    }

    public u92 u(boolean z, AnimLevel animLevel) {
        return v(z, animLevel, this.e.getResources().getBoolean(com.support.appcompat.R$bool.coui_blur_enable));
    }

    public u92 v(boolean z, AnimLevel animLevel, boolean z2) {
        if (o8i.a() && uxn.b(animLevel) && z2) {
            this.d = z;
            return this;
        }
        Log.e("BackgroundBlurBuilder", "Machines below V do not support setting blurred backgrounds or current animLevel is too low or is in third party theme");
        this.d = false;
        return this;
    }

    public final void w() {
        if (this.f == null) {
            return;
        }
        this.f.setBlurParams(f());
        this.f.setBlurRadius(this.m);
        i();
    }

    public boolean x() {
        return this.d;
    }
}
