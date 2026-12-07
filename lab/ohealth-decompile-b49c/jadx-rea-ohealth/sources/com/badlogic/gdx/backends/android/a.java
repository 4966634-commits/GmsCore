package com.badlogic.gdx.backends.android;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Graphics;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.ec0;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.ff3;
import com.oplus.aiunit.vision.ia0;
import com.oplus.aiunit.vision.in0;
import com.oplus.aiunit.vision.ma0;
import com.oplus.aiunit.vision.nb0;
import com.oplus.aiunit.vision.ul0;
import com.oplus.aiunit.vision.vl0;
import com.oplus.aiunit.vision.xhj;
import com.oplus.aiunit.vision.yb0;
import com.oplus.aiunit.vision.yta;

/* loaded from: classes9.dex */
public class a implements ia0 {
    public AndroidLiveWallpaperService i;
    public yb0 j;
    public ma0 k;
    public nb0 l;
    public ec0 m;
    public ul0 n;
    public vl0 t;
    public boolean o = true;
    public final bn0<Runnable> p = new bn0<>();
    public final bn0<Runnable> q = new bn0<>();
    public final xhj<yta> r = new xhj<>(new in0() { // from class: com.oplus.aiunit.vision.bc0
        @Override // com.oplus.aiunit.vision.in0
        public final Object get(int i) {
            return com.badlogic.gdx.backends.android.a.a(i);
        }
    });
    public int s = 2;
    public volatile ff3[] u = null;

    public a(AndroidLiveWallpaperService androidLiveWallpaperService) {
        this.i = androidLiveWallpaperService;
    }

    public static /* synthetic */ yta[] a(int i) {
        return new yta[i];
    }

    @Override // com.oplus.aiunit.vision.ia0
    public xhj<yta> G() {
        return this.r;
    }

    @Override // com.oplus.aiunit.vision.ia0
    public Window J() {
        throw new UnsupportedOperationException();
    }

    @Override // com.oplus.aiunit.vision.ia0
    public bn0<Runnable> P() {
        return this.p;
    }

    @Override // com.badlogic.gdx.Application
    public Graphics X() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.ia0
    public void Z(boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // com.badlogic.gdx.Application
    public void b(String str, String str2, Throwable th) {
        if (this.s >= 2) {
            d().b(str, str2, th);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void c(String str, String str2) {
        if (this.s >= 2) {
            d().c(str, str2);
        }
    }

    public vl0 d() {
        return this.t;
    }

    @Override // com.badlogic.gdx.Application
    public void debug(String str, String str2) {
        if (this.s >= 3) {
            d().debug(str, str2);
        }
    }

    public void e() {
        ma0 ma0Var = this.k;
        if (ma0Var != null) {
            ma0Var.dispose();
        }
    }

    @Override // com.badlogic.gdx.Application
    public void error(String str, String str2) {
        if (this.s >= 1) {
            d().error(str, str2);
        }
    }

    public void f() {
        if (AndroidLiveWallpaperService.t) {
            Log.d("WallpaperService", " > AndroidLiveWallpaper - onPause()");
        }
        this.k.pause();
        this.j.onPause();
        if (AndroidLiveWallpaperService.t) {
            Log.d("WallpaperService", " > AndroidLiveWallpaper - onPause() done!");
        }
    }

    public void g() {
        ec8.a = this;
        yb0 yb0Var = this.j;
        ec8.d = yb0Var;
        ec8.c = this.k;
        ec8.e = this.l;
        ec8.b = null;
        ec8.f = this.m;
        yb0Var.onResume();
        if (this.o) {
            this.o = false;
        } else {
            this.k.resume();
            throw null;
        }
    }

    @Override // com.oplus.aiunit.vision.ia0
    public Context getContext() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ia0
    public Handler getHandler() {
        throw new UnsupportedOperationException();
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
    public WindowManager getWindowManager() {
        return this.i.a();
    }

    @Override // com.oplus.aiunit.vision.ia0
    public bn0<Runnable> h() {
        return this.q;
    }

    public void i(Runnable runnable) {
        synchronized (this.p) {
            this.p.a(runnable);
        }
    }

    @Override // com.badlogic.gdx.Application
    public ul0 q() {
        return this.n;
    }

    @Override // com.badlogic.gdx.Application
    public void error(String str, String str2, Throwable th) {
        if (this.s >= 1) {
            d().error(str, str2, th);
        }
    }
}
