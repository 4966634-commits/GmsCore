package com.coui.responsiveui.config;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.Log;
import androidx.annotation.UiThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.coui.responsiveui.config.UIConfig;
import com.oplus.aiunit.vision.sxn;
import com.support.responsiveui.R$integer;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* loaded from: classes9.dex */
public class a {
    public static a j;
    public static HashMap<Integer, a> k = new LinkedHashMap();
    public int g;
    public Context h;
    public int a = -1;
    public MutableLiveData<UIConfig> b = new MutableLiveData<>();
    public MutableLiveData<UIConfig.Status> c = new MutableLiveData<>();
    public MutableLiveData<Integer> d = new MutableLiveData<>();
    public MutableLiveData<sxn> e = new MutableLiveData<>();
    public MutableLiveData<Integer> f = new MutableLiveData<>();
    public UIConfig.WindowType i = UIConfig.WindowType.SMALL;

    public a(Context context) throws Resources.NotFoundException {
        m(context);
    }

    @UiThread
    public static a f(Context context) throws Resources.NotFoundException {
        if (j == null) {
            j = new a(context);
        }
        int iHashCode = context.hashCode();
        if (iHashCode != j.a) {
            Log.d("ResponsiveUIConfig", "getDefault context hash change from " + j.a + " to " + iHashCode);
            j.m(context);
        }
        return j;
    }

    public final int a(int i) throws Resources.NotFoundException {
        int integer = this.h.getResources().getInteger(R$integer.inner_responsive_ui_column_4);
        int integer2 = this.h.getResources().getInteger(R$integer.inner_responsive_ui_column_8);
        int integer3 = this.h.getResources().getInteger(R$integer.inner_responsive_ui_column_12);
        int i2 = integer / 2;
        return i < integer2 - i2 ? integer : (i >= integer2 && i >= integer3 - i2) ? integer3 : integer2;
    }

    public final void b(Resources resources) {
        this.g = resources.getInteger(R$integer.inner_responsive_ui_column_4);
    }

    public final void c(Resources resources) throws Resources.NotFoundException {
        Integer value = this.f.getValue();
        int integer = resources.getInteger(R$integer.responsive_ui_column_count);
        float fC = this.e.getValue().c() / e();
        if (fC > 1.0f) {
            fC = 1.0f;
        }
        int iA = a((int) (integer * fC));
        if (value == null || value.intValue() != iA) {
            this.f.setValue(Integer.valueOf(iA));
        }
    }

    public final UIConfig.Status d(int i, sxn sxnVar) {
        UIConfig.Status status = UIConfig.Status.UNKNOWN;
        int iC = sxnVar.c();
        int iA = sxnVar.a();
        if (iC < 600) {
            this.i = UIConfig.WindowType.SMALL;
        } else if (iC < 840) {
            this.i = UIConfig.WindowType.MEDIUM;
        } else {
            this.i = UIConfig.WindowType.LARGE;
        }
        if (i == 1) {
            return iC >= 600 ? UIConfig.Status.UNFOLD : UIConfig.Status.FOLD;
        }
        if (i == 2) {
            return iA >= 500 ? UIConfig.Status.UNFOLD : UIConfig.Status.FOLD;
        }
        Log.d("ResponsiveUIConfig", "undefined orientation Status unknown !!! ");
        return status;
    }

    public final int e() {
        return this.h.getResources().getConfiguration().screenWidthDp;
    }

    public int g() {
        return this.f.getValue().intValue() - i();
    }

    public int h() {
        return this.e.getValue().c() - j();
    }

    public int i() {
        return a((int) (this.f.getValue().intValue() * (j() / this.e.getValue().c())));
    }

    public int j() {
        return this.e.getValue().c() >= 840 ? this.h.getResources().getInteger(R$integer.inner_responsive_ui_extend_hierarchy_parent_width_360) : this.e.getValue().c() >= 600 ? this.h.getResources().getInteger(R$integer.inner_responsive_ui_extend_hierarchy_parent_width_300) : this.e.getValue().c();
    }

    public UIConfig.WindowType k() {
        return this.b.getValue().d();
    }

    public LiveData<UIConfig> l() {
        return this.b;
    }

    public final void m(Context context) throws Resources.NotFoundException {
        this.a = context.hashCode();
        Context applicationContext = context.getApplicationContext();
        this.h = applicationContext;
        b(applicationContext.getResources());
        n(context.getResources().getConfiguration());
        c(context.getResources());
        Log.d("ResponsiveUIConfig", "init uiConfig " + this.b.getValue() + ", columns count " + this.f.getValue());
        Log.d("ResponsiveUIConfig", "init addContent [" + j() + ":" + h() + "] - [" + i() + ":" + g() + "]");
    }

    public final boolean n(Configuration configuration) {
        int i = configuration.orientation;
        sxn sxnVar = new sxn(configuration.screenWidthDp, configuration.screenHeightDp, configuration.smallestScreenWidthDp);
        UIConfig uIConfig = new UIConfig(d(i, sxnVar), sxnVar, i, this.i);
        UIConfig value = this.b.getValue();
        boolean z = false;
        if (uIConfig.equals(value)) {
            return false;
        }
        if (value == null || uIConfig.c() != value.c()) {
            this.c.setValue(uIConfig.c());
        }
        if (value == null || uIConfig.a() != value.a()) {
            this.d.setValue(Integer.valueOf(uIConfig.a()));
            z = true;
        }
        if (value == null || !uIConfig.b().equals(value.b())) {
            int iC = uIConfig.b().c();
            int iE = e();
            if (Math.abs(iC - iE) < 50) {
                this.e.setValue(uIConfig.b());
            } else {
                Log.d("ResponsiveUIConfig", "update ScreenSize few case newWidth " + iC + " appWidth " + iE);
                sxn value2 = this.e.getValue();
                if (value2 != null) {
                    iC = z ? value2.a() : value2.c();
                }
                sxn sxnVar2 = new sxn(iC, uIConfig.b().a(), uIConfig.b().b());
                this.e.setValue(sxnVar2);
                uIConfig.f(d(this.d.getValue().intValue(), sxnVar2));
                uIConfig.g(this.i);
            }
            uIConfig.e(this.e.getValue());
        }
        this.b.setValue(uIConfig);
        return true;
    }
}
