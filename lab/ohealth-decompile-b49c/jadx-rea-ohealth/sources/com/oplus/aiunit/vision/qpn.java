package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes12.dex */
public class qpn {
    public long a;
    public p17 b;

    public qpn(Context context, long j) {
        x64.b(context);
        this.a = j;
    }

    public static qpn a(Context context, long j) {
        return new qpn(context, j);
    }

    public p17 b() {
        return this.b;
    }

    public void c(qr9 qr9Var) {
        this.b = new p17(this.a, qr9Var);
        k17.f().g(this);
    }
}
