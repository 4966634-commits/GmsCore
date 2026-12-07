package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.List;
import okhttp3.Interceptor;

/* loaded from: classes4.dex */
public class wb {
    public fj a;

    public wb(Context context, ub ubVar, List<Interceptor> list, mo9 mo9Var) {
        vb.c(mo9Var);
        this.a = new fj(context, list, ubVar);
    }

    public <T> T a(Class<T> cls) {
        return (T) this.a.c(cls);
    }
}
