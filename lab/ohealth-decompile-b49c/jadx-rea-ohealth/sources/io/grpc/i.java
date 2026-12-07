package io.grpc;

import io.grpc.Context;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class i extends Context.c {
    public static final Logger a = Logger.getLogger(i.class.getName());
    public static final ThreadLocal<Context> b = new ThreadLocal<>();

    @Override // io.grpc.Context.c
    public Context a() {
        Context context = b.get();
        return context == null ? Context.c : context;
    }

    @Override // io.grpc.Context.c
    public void b(Context context, Context context2) {
        if (a() != context) {
            a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (context2 != Context.c) {
            b.set(context2);
        } else {
            b.set(null);
        }
    }

    @Override // io.grpc.Context.c
    public Context c(Context context) {
        Context contextA = a();
        b.set(context);
        return contextA;
    }
}
