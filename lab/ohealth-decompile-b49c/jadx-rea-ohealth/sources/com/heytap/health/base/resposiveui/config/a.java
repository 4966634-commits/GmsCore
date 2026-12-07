package com.heytap.health.base.resposiveui.config;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.annotation.UiThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.nqc;
import com.support.responsiveui.R$integer;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* loaded from: classes8.dex */
public class a {
    public static final boolean m = true;
    public static boolean n = false;
    public static HashMap<Integer, a> o = new LinkedHashMap();
    public int h;
    public Context i;
    public int a = -1;
    public String b = "";
    public MutableLiveData<NearUIConfig> c = new MutableLiveData<>();
    public MutableLiveData<NearUIConfig.Status> d = new MutableLiveData<>();
    public MutableLiveData<Integer> e = new MutableLiveData<>();
    public MutableLiveData<nqc> f = new MutableLiveData<>();
    public MutableLiveData<Integer> g = new MutableLiveData<>();
    public float j = -1.0f;
    public float k = 1.0f;
    public NearUIConfig.WindowType l = NearUIConfig.WindowType.SMALL;

    /* renamed from: com.heytap.health.base.resposiveui.config.a$a, reason: collision with other inner class name */
    public static class C0322a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostDestroyed(Activity activity) {
            int iHashCode = activity.hashCode();
            if (a.o.containsKey(Integer.valueOf(iHashCode))) {
                a.o.remove(Integer.valueOf(iHashCode));
                a.t("RUIC", "newInstance remove the kept instance " + iHashCode + ", size " + a.o.size());
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    public a(Context context) throws Resources.NotFoundException {
        q(context, "<init>");
    }

    @UiThread
    public static a m(Context context) {
        if (!n && (context.getApplicationContext() instanceof Application)) {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new C0322a());
            n = true;
        }
        int iHashCode = context.hashCode();
        if (o.containsKey(Integer.valueOf(iHashCode))) {
            t("RUIC", "newInstance return the kept instance " + iHashCode);
            return o.get(Integer.valueOf(iHashCode));
        }
        a aVar = new a(context);
        o.put(Integer.valueOf(iHashCode), aVar);
        t("RUIC", "newInstance return the new instance " + iHashCode + ", size " + o.size());
        return aVar;
    }

    public static void t(String str, String str2) {
        f2b.u(str, str2);
    }

    public final int c(int i) throws Resources.NotFoundException {
        int integer = this.i.getResources().getInteger(R$integer.inner_responsive_ui_column_4);
        int integer2 = this.i.getResources().getInteger(R$integer.inner_responsive_ui_column_8);
        int integer3 = this.i.getResources().getInteger(R$integer.inner_responsive_ui_column_12);
        int i2 = integer / 2;
        return i < integer2 - i2 ? integer : (i >= integer2 && i >= integer3 - i2) ? integer3 : integer2;
    }

    public final void d(Resources resources) {
        this.h = resources.getInteger(R$integer.inner_responsive_ui_column_4);
    }

    public final void e(Resources resources) throws Resources.NotFoundException {
        Integer value = this.g.getValue();
        int integer = resources.getInteger(R$integer.responsive_ui_column_count);
        float fC = this.f.getValue().c() / h();
        if (fC > 1.0f) {
            fC = 1.0f;
        }
        int iC = c((int) (integer * fC));
        if (value == null || value.intValue() != iC) {
            this.g.setValue(Integer.valueOf(iC));
        }
    }

    public final void f(Configuration configuration) {
        this.j = configuration.densityDpi / 160.0f;
    }

    public final NearUIConfig.Status g(int i, nqc nqcVar) {
        s("RUIC", "calculateStatus() called with: orientation = [" + i + "], screenSize = [" + nqcVar + "]");
        NearUIConfig.Status status = NearUIConfig.Status.UNKNOWN;
        int iC = nqcVar.c();
        int iA = nqcVar.a();
        if (iC < 600) {
            this.l = NearUIConfig.WindowType.SMALL;
        } else if (iC < 840) {
            this.l = NearUIConfig.WindowType.MEDIUM;
        } else {
            this.l = NearUIConfig.WindowType.LARGE;
        }
        if (i == 1) {
            return iC >= 600 ? NearUIConfig.Status.UNFOLD : NearUIConfig.Status.FOLD;
        }
        if (i == 2) {
            return iA >= 500 ? NearUIConfig.Status.UNFOLD : NearUIConfig.Status.FOLD;
        }
        s("RUIC", "undefined orientation Status unknown !!! ");
        return status;
    }

    public final int h() {
        return this.i.getResources().getConfiguration().screenWidthDp;
    }

    public int i() {
        return this.g.getValue().intValue() - k();
    }

    public int j() {
        return this.f.getValue().c() - l();
    }

    public int k() {
        return c((int) (this.g.getValue().intValue() * (l() / this.f.getValue().c())));
    }

    public int l() {
        return this.f.getValue().c() >= 840 ? this.i.getResources().getInteger(R$integer.inner_responsive_ui_extend_hierarchy_parent_width_360) : this.f.getValue().c() >= 600 ? this.i.getResources().getInteger(R$integer.inner_responsive_ui_extend_hierarchy_parent_width_300) : this.f.getValue().c();
    }

    public LiveData<NearUIConfig> n() {
        return this.c;
    }

    public LiveData<Integer> o() {
        return this.e;
    }

    public LiveData<NearUIConfig.Status> p() {
        return this.d;
    }

    public final void q(Context context, String str) throws Resources.NotFoundException {
        this.a = context.hashCode();
        this.b = context.getClass().getSimpleName();
        s("RUIC", "init() called with: activityContext = [" + context + "], from = [" + str + "]");
        this.i = context.getApplicationContext();
        f(context.getResources().getConfiguration());
        d(this.i.getResources());
        v(context.getResources().getConfiguration());
        e(context.getResources());
        s("RUIC", "init uiConfig " + this.c.getValue() + ", columns count " + this.g.getValue());
        s("RUIC", "init addContent [" + l() + ":" + j() + "] - [" + k() + ":" + i() + "]");
    }

    public final boolean r(NearUIConfig nearUIConfig, NearUIConfig nearUIConfig2) {
        if (nearUIConfig == null || nearUIConfig2 == null) {
            return true;
        }
        nqc nqcVarB = nearUIConfig.b();
        nqc nqcVarB2 = nearUIConfig2.b();
        if (nqcVarB == null || nqcVarB2 == null) {
            return true;
        }
        return nqcVarB.c() == nqcVarB2.c() && nqcVarB.a() != nqcVarB2.a();
    }

    public final void s(String str, String str2) {
        if (m) {
            f2b.o(str + "_" + this.a, this.b + "_" + str2);
            return;
        }
        f2b.c(str + "_" + this.a, this.b + "_" + str2);
    }

    public void u(Configuration configuration) {
        s("RUIC", "onActivityConfigChanged() called with: newConfig = [" + configuration + "]");
        if (v(configuration)) {
            e(this.i.getResources());
            s("RUIC", "onActivityConfigChanged uiConfig " + this.c.getValue() + ", columns count " + this.g.getValue());
            s("RUIC", "onActivityConfigChanged addContent [" + l() + ":" + j() + "] - [" + k() + ":" + i() + "]");
        }
    }

    public final boolean v(Configuration configuration) {
        s("RUIC", "processConfig() called with: config = [" + configuration + "]");
        int i = configuration.orientation;
        nqc nqcVar = new nqc(configuration.screenWidthDp, configuration.screenHeightDp, configuration.smallestScreenWidthDp);
        NearUIConfig nearUIConfig = new NearUIConfig(g(i, nqcVar), nqcVar, i, this.l);
        NearUIConfig value = this.c.getValue();
        s("RUIC", "processConfig() called with: oldUIConfig = [" + value + "]");
        s("RUIC", "processConfig() called with: newUIConfig = [" + nearUIConfig + "]");
        boolean z = false;
        if (nearUIConfig.equals(value)) {
            s("RUIC", "processConfig() called with: newUIConfig.equals(oldUIConfig)  return!!!");
            return false;
        }
        if (value != null) {
            s("RUIC", "processConfig() called with: oldUIConfig.getStatus() = [" + value.c() + "]");
        }
        s("RUIC", "processConfig() called with: newUIConfig.getStatus() = [" + nearUIConfig.c() + "]");
        if (value == null || nearUIConfig.c() != value.c() || r(value, nearUIConfig)) {
            this.d.setValue(nearUIConfig.c());
        }
        if (value == null || nearUIConfig.a() != value.a()) {
            this.e.setValue(Integer.valueOf(nearUIConfig.a()));
            z = true;
        }
        if (value == null || !nearUIConfig.b().equals(value.b())) {
            int iC = nearUIConfig.b().c();
            int iH = h();
            if (Math.abs(iC - iH) < 50) {
                this.f.setValue(nearUIConfig.b());
            } else {
                s("RUIC", "update ScreenSize few case newWidth " + iC + " appWidth " + iH);
                nqc value2 = this.f.getValue();
                if (value2 != null) {
                    iC = z ? value2.a() : value2.c();
                }
                nqc nqcVar2 = new nqc(iC, nearUIConfig.b().a(), nearUIConfig.b().b());
                this.f.setValue(nqcVar2);
                nearUIConfig.e(g(this.e.getValue().intValue(), nqcVar2));
                nearUIConfig.f(this.l);
            }
            nearUIConfig.d(this.f.getValue());
        }
        this.c.setValue(nearUIConfig);
        return true;
    }
}
