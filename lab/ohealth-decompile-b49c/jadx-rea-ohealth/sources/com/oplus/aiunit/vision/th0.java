package com.oplus.aiunit.vision;

import android.app.Application;

/* loaded from: classes8.dex */
public class th0 {
    public final d7a a;
    public final e7a b;
    public final ch0 c;

    public th0(Application application) {
        ch0 ch0VarA = ch0.a(application);
        this.c = ch0VarA;
        uh0 uh0Var = new uh0(application, ch0VarA);
        this.b = uh0Var;
        d7a d7aVar = new d7a(uh0Var, ch0VarA);
        this.a = d7aVar;
        d7aVar.e(application);
    }

    public static th0 a(Application application) {
        return new th0(application);
    }

    public void b() {
        this.a.f();
    }
}
