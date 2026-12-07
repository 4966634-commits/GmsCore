package com.oplus.aiunit.vision;

import io.grpc.Context;

/* loaded from: classes12.dex */
public abstract class a74 implements Runnable {
    public final Context i;

    public a74(Context context) {
        this.i = context;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        Context contextB = this.i.b();
        try {
            a();
        } finally {
            this.i.f(contextB);
        }
    }
}
