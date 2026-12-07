package com.badlogic.gdx.backends.android;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Net;
import com.badlogic.gdx.backends.android.AndroidFragmentApplication;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.ec0;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.fa6;
import com.oplus.aiunit.vision.hc8;
import com.oplus.aiunit.vision.ia0;
import com.oplus.aiunit.vision.in0;
import com.oplus.aiunit.vision.ja0;
import com.oplus.aiunit.vision.jr0;
import com.oplus.aiunit.vision.la0;
import com.oplus.aiunit.vision.lb0;
import com.oplus.aiunit.vision.ma0;
import com.oplus.aiunit.vision.nb0;
import com.oplus.aiunit.vision.pa0;
import com.oplus.aiunit.vision.rb0;
import com.oplus.aiunit.vision.ul0;
import com.oplus.aiunit.vision.vl0;
import com.oplus.aiunit.vision.xhj;
import com.oplus.aiunit.vision.yb0;
import com.oplus.aiunit.vision.yb5;
import com.oplus.aiunit.vision.yc0;
import com.oplus.aiunit.vision.yta;
import com.oplus.aiunit.vision.zb5;
import r0.v;

/* loaded from: classes9.dex */
public class AndroidFragmentApplication extends Fragment implements ia0 {
    public rb0 i;
    public yb0 j;
    public ma0 k;
    public nb0 l;
    public ec0 m;
    public pa0 n;
    public ul0 o;
    public Handler p;
    public boolean q = true;
    public final bn0<Runnable> r = new bn0<>();
    public final bn0<Runnable> s = new bn0<>();
    public final xhj<yta> t = new xhj<>(new in0() { // from class: com.oplus.aiunit.vision.ob0
        @Override // com.oplus.aiunit.vision.in0
        public final Object get(int i) {
            return AndroidFragmentApplication.g0(i);
        }
    });
    public final bn0<lb0> u = new bn0<>();
    public int v = 2;
    public vl0 w;
    public b x;

    public class a implements yta {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yta
        public void dispose() {
            AndroidFragmentApplication.this.k.dispose();
        }

        @Override // com.oplus.aiunit.vision.yta
        public void pause() {
            AndroidFragmentApplication.this.k.pause();
        }

        @Override // com.oplus.aiunit.vision.yta
        public void resume() {
            AndroidFragmentApplication.this.k.resume();
        }
    }

    public interface b {
    }

    public static /* synthetic */ yta[] g0(int i) {
        return new yta[i];
    }

    @Override // com.oplus.aiunit.vision.ia0
    public xhj<yta> G() {
        return this.t;
    }

    @Override // com.oplus.aiunit.vision.ia0
    public Window J() {
        return getActivity().getWindow();
    }

    @Override // com.oplus.aiunit.vision.ia0
    public bn0<Runnable> P() {
        return this.r;
    }

    @Override // com.badlogic.gdx.Application
    public Graphics X() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ia0
    public void Z(boolean z) {
        if (z) {
            this.i.p().setSystemUiVisibility(5894);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void b(String str, String str2, Throwable th) {
        if (this.v >= 2) {
            Log.i(str, str2, th);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void c(String str, String str2) {
        if (this.v >= 2) {
            Log.i(str, str2);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void debug(String str, String str2) {
        if (this.v >= 3) {
            Log.d(str, str2);
        }
    }

    @Override // com.badlogic.gdx.Application
    public void error(String str, String str2) {
        if (this.v >= 1) {
            Log.e(str, str2);
        }
    }

    @Override // androidx.fragment.app.Fragment, com.oplus.aiunit.vision.ia0
    public Context getContext() {
        return getActivity();
    }

    @Override // com.oplus.aiunit.vision.ia0
    public Handler getHandler() {
        return this.p;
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
        return (WindowManager) getContext().getSystemService("window");
    }

    @Override // com.oplus.aiunit.vision.ia0
    public bn0<Runnable> h() {
        return this.s;
    }

    public void h0(yta ytaVar) {
        synchronized (this.t) {
            this.t.a(ytaVar);
        }
    }

    public ma0 i0(Context context, ja0 ja0Var) {
        return !ja0Var.o ? new yb5(context, ja0Var) : new fa6();
    }

    public nb0 j0() {
        return new v(getResources().getAssets(), getActivity(), true);
    }

    public yb0 k0(Application application, Context context, Object obj, ja0 ja0Var) {
        return new zb5(this, getActivity(), this.i.i, ja0Var);
    }

    public void l0(boolean z) {
        if (z) {
            getActivity().getWindow().addFlags(128);
        }
    }

    public jr0 m0() {
        return this.k;
    }

    public Files n0() {
        return this.l;
    }

    public Net o0() {
        return this.m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        synchronized (this.u) {
            int i3 = 0;
            while (true) {
                try {
                    bn0<lb0> bn0Var = this.u;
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        if (activity instanceof b) {
            this.x = (b) activity;
        } else if (getParentFragment() instanceof b) {
            this.x = (b) getParentFragment();
        } else {
            if (!(getTargetFragment() instanceof b)) {
                throw new RuntimeException("Missing AndroidFragmentApplication.Callbacks. Please implement AndroidFragmentApplication.Callbacks on the parent activity, fragment or target fragment.");
            }
            this.x = (b) getTargetFragment();
        }
        super.onAttach(activity);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.j.A0(configuration.hardKeyboardHidden == 1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.x = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        boolean zC = this.i.c();
        boolean z = rb0.Z;
        rb0.Z = true;
        this.i.x(true);
        this.i.u();
        this.j.onPause();
        if (isRemoving() || r0() || getActivity().isFinishing()) {
            this.i.k();
            this.i.m();
        }
        rb0.Z = z;
        this.i.x(zC);
        this.i.s();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        ec8.a = this;
        ec8.d = getInput();
        ec8.c = m0();
        ec8.e = n0();
        ec8.b = X();
        ec8.f = o0();
        this.j.onResume();
        rb0 rb0Var = this.i;
        if (rb0Var != null) {
            rb0Var.t();
        }
        if (this.q) {
            this.q = false;
        } else {
            this.i.w();
        }
        super.onResume();
    }

    public int p0() {
        return Build.VERSION.SDK_INT;
    }

    @Override // com.badlogic.gdx.Application
    public ul0 q() {
        return this.o;
    }

    public View q0(ul0 ul0Var, ja0 ja0Var) {
        if (p0() < 21) {
            throw new GdxRuntimeException("libGDX requires Android API Level 21 or later.");
        }
        hc8.a();
        s0(new la0());
        com.badlogic.gdx.backends.android.surfaceview.b aVar = ja0Var.q;
        if (aVar == null) {
            aVar = new com.badlogic.gdx.backends.android.surfaceview.a();
        }
        this.i = new rb0(this, ja0Var, aVar);
        this.j = k0(this, getActivity(), this.i.i, ja0Var);
        this.k = i0(getActivity(), ja0Var);
        this.l = j0();
        this.m = new ec0(this, ja0Var);
        this.o = ul0Var;
        this.p = new Handler();
        this.n = new pa0(getActivity());
        h0(new a());
        ec8.a = this;
        ec8.d = getInput();
        ec8.c = m0();
        ec8.e = n0();
        ec8.b = X();
        ec8.f = o0();
        l0(ja0Var.n);
        Z(ja0Var.s);
        if (ja0Var.s) {
            new yc0().a(this);
        }
        if (getResources().getConfiguration().keyboard != 1) {
            this.j.A0(true);
        }
        return this.i.p();
    }

    public final boolean r0() {
        for (Fragment parentFragment = getParentFragment(); parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment.isRemoving()) {
                return true;
            }
        }
        return false;
    }

    public void s0(vl0 vl0Var) {
        this.w = vl0Var;
    }

    public void t0(int i) {
        this.v = i;
    }

    @Override // com.badlogic.gdx.Application
    public void error(String str, String str2, Throwable th) {
        if (this.v >= 1) {
            Log.e(str, str2, th);
        }
    }
}
