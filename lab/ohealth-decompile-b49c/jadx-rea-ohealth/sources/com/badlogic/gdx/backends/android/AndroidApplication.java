package com.badlogic.gdx.backends.android;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Handler;
import android.view.Window;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Net;
import com.badlogic.gdx.backends.android.AndroidApplication;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.ec0;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.ia0;
import com.oplus.aiunit.vision.in0;
import com.oplus.aiunit.vision.jr0;
import com.oplus.aiunit.vision.lb0;
import com.oplus.aiunit.vision.ma0;
import com.oplus.aiunit.vision.nb0;
import com.oplus.aiunit.vision.rb0;
import com.oplus.aiunit.vision.ul0;
import com.oplus.aiunit.vision.vl0;
import com.oplus.aiunit.vision.xhj;
import com.oplus.aiunit.vision.yb0;
import com.oplus.aiunit.vision.yta;

/* loaded from: classes9.dex */
public class AndroidApplication extends Activity implements ia0 {
    public rb0 i;
    public yb0 j;
    public ma0 k;
    public nb0 l;
    public ec0 m;
    public ul0 n;
    public Handler o;
    public vl0 v;
    public boolean p = true;
    public final bn0<Runnable> q = new bn0<>();
    public final bn0<Runnable> r = new bn0<>();
    public final xhj<yta> s = new xhj<>(new in0() { // from class: com.oplus.aiunit.vision.ha0
        @Override // com.oplus.aiunit.vision.in0
        public final Object get(int i) {
            return AndroidApplication.a(i);
        }
    });
    public final bn0<lb0> t = new bn0<>();
    public int u = 2;
    public boolean w = false;
    public int x = -1;
    public boolean y = false;
    public boolean z = false;

    public static /* synthetic */ yta[] a(int i) {
        return new yta[i];
    }

    @Override // com.oplus.aiunit.vision.ia0
    public xhj<yta> G() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.ia0
    public Window J() {
        return getWindow();
    }

    @Override // com.oplus.aiunit.vision.ia0
    public bn0<Runnable> P() {
        return this.q;
    }

    @Override // com.badlogic.gdx.Application
    public Graphics X() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ia0
    public void Z(boolean z) {
        if (z) {
            getWindow().getDecorView().setSystemUiVisibility(5894);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void b(String str, String str2, Throwable th) {
        if (this.u >= 2) {
            d().b(str, str2, th);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void c(String str, String str2) {
        if (this.u >= 2) {
            d().c(str, str2);
        }
    }

    public vl0 d() {
        return this.v;
    }

    @Override // com.badlogic.gdx.Application
    public void debug(String str, String str2) {
        if (this.u >= 3) {
            d().debug(str, str2);
        }
    }

    public jr0 e() {
        return this.k;
    }

    @Override // com.badlogic.gdx.Application
    public void error(String str, String str2) {
        if (this.u >= 1) {
            d().error(str, str2);
        }
    }

    public Files f() {
        return this.l;
    }

    public Net g() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.ia0
    public Context getContext() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.ia0
    public Handler getHandler() {
        return this.o;
    }

    @Override // com.oplus.aiunit.vision.ia0
    public yb0 getInput() {
        return this.j;
    }

    @Override // com.badlogic.gdx.Application
    public Application.ApplicationType getType() {
        return Application.ApplicationType.Android;
    }

    @Override // com.oplus.aiunit.vision.ia0
    public bn0<Runnable> h() {
        return this.r;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        synchronized (this.t) {
            int i3 = 0;
            while (true) {
                try {
                    bn0<lb0> bn0Var = this.t;
                    if (i3 < bn0Var.j) {
                        bn0Var.get(i3).d(i, i2, intent);
                        i3++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.j.A0(configuration.hardKeyboardHidden == 1);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        throw null;
    }

    @Override // android.app.Activity
    public void onPause() {
        boolean zC = this.i.c();
        boolean z = rb0.Z;
        rb0.Z = true;
        this.i.x(true);
        this.i.u();
        this.j.onPause();
        if (isFinishing()) {
            this.i.k();
            this.i.m();
        }
        rb0.Z = z;
        this.i.x(zC);
        this.i.s();
        super.onPause();
        throw null;
    }

    @Override // android.app.Activity
    public void onResume() {
        ec8.a = this;
        ec8.d = getInput();
        ec8.c = e();
        ec8.e = f();
        ec8.b = X();
        ec8.f = g();
        this.j.onResume();
        rb0 rb0Var = this.i;
        if (rb0Var != null) {
            rb0Var.t();
        }
        if (this.p) {
            this.p = false;
        } else {
            this.i.w();
        }
        this.y = true;
        int i = this.x;
        if (i == 1 || i == -1) {
            this.k.resume();
            this.y = false;
        }
        super.onResume();
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        Z(this.w);
        if (!z) {
            this.x = 0;
            return;
        }
        this.x = 1;
        if (this.y) {
            this.k.resume();
            this.y = false;
        }
    }

    @Override // com.badlogic.gdx.Application
    public ul0 q() {
        return this.n;
    }

    @Override // com.badlogic.gdx.Application
    public void error(String str, String str2, Throwable th) {
        if (this.u >= 1) {
            d().error(str, str2, th);
        }
    }
}
