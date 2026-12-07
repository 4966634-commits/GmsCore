package com.badlogic.gdx.backends.android;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.service.dreams.DreamService;
import android.view.Window;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Net;
import com.badlogic.gdx.backends.android.AndroidDaydream;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.ec0;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.ia0;
import com.oplus.aiunit.vision.in0;
import com.oplus.aiunit.vision.jr0;
import com.oplus.aiunit.vision.ma0;
import com.oplus.aiunit.vision.nb0;
import com.oplus.aiunit.vision.rb0;
import com.oplus.aiunit.vision.ul0;
import com.oplus.aiunit.vision.vl0;
import com.oplus.aiunit.vision.xhj;
import com.oplus.aiunit.vision.yb0;
import com.oplus.aiunit.vision.yta;

/* loaded from: classes9.dex */
public class AndroidDaydream extends DreamService implements ia0 {
    public rb0 i;
    public yb0 j;
    public ma0 k;
    public nb0 l;
    public ec0 m;
    public ul0 n;
    public Handler o;
    public boolean p = true;
    public final bn0<Runnable> q = new bn0<>();
    public final bn0<Runnable> r = new bn0<>();
    public final xhj<yta> s = new xhj<>(new in0() { // from class: com.oplus.aiunit.vision.kb0
        @Override // com.oplus.aiunit.vision.in0
        public final Object get(int i) {
            return AndroidDaydream.a(i);
        }
    });
    public int t = 2;
    public vl0 u;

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
        throw new UnsupportedOperationException();
    }

    @Override // com.badlogic.gdx.Application
    public void b(String str, String str2, Throwable th) {
        if (this.t >= 2) {
            d().b(str, str2, th);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void c(String str, String str2) {
        if (this.t >= 2) {
            d().c(str, str2);
        }
    }

    public vl0 d() {
        return this.u;
    }

    @Override // com.badlogic.gdx.Application
    public void debug(String str, String str2) {
        if (this.t >= 3) {
            d().debug(str, str2);
        }
    }

    public jr0 e() {
        return this.k;
    }

    @Override // com.badlogic.gdx.Application
    public void error(String str, String str2) {
        if (this.t >= 1) {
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

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.j.A0(configuration.hardKeyboardHidden == 1);
    }

    @Override // android.service.dreams.DreamService, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.service.dreams.DreamService
    public void onDreamingStarted() {
        ec8.a = this;
        ec8.d = getInput();
        ec8.c = e();
        ec8.e = f();
        ec8.b = X();
        ec8.f = g();
        this.j.B6();
        rb0 rb0Var = this.i;
        if (rb0Var != null) {
            rb0Var.t();
        }
        if (this.p) {
            this.p = false;
        } else {
            this.i.w();
        }
        super.onDreamingStarted();
    }

    @Override // android.service.dreams.DreamService
    public void onDreamingStopped() {
        boolean zC = this.i.c();
        this.i.x(true);
        this.i.u();
        this.j.U2();
        this.i.k();
        this.i.m();
        this.i.x(zC);
        this.i.s();
        super.onDreamingStopped();
    }

    @Override // com.badlogic.gdx.Application
    public ul0 q() {
        return this.n;
    }

    @Override // com.badlogic.gdx.Application
    public void error(String str, String str2, Throwable th) {
        if (this.t >= 1) {
            d().error(str, str2, th);
        }
    }
}
