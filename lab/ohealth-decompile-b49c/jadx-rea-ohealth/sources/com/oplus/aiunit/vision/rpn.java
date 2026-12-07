package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes8.dex */
public class rpn {
    public long a;
    public q17 b;

    public rpn(Context context, long j) {
        y64.b(context);
        this.a = j;
    }

    public static rpn a(Context context, long j) {
        return new rpn(context, j);
    }

    public q17 b() {
        return this.b;
    }

    public void c(rr9 rr9Var) {
        this.b = new q17(this.a, rr9Var);
        l17.f().g(this);
    }
}
