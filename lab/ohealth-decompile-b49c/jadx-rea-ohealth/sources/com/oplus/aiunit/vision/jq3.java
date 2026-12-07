package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.oo2;
import io.grpc.Context;
import java.util.concurrent.Executor;

/* loaded from: classes12.dex */
public final class jq3 extends oo2 {
    public final oo2 a;
    public final oo2 b;

    public final class a extends oo2.a {
        public final oo2.b a;
        public final Executor b;
        public final oo2.a c;
        public final Context d;

        public a(oo2.b bVar, Executor executor, oo2.a aVar, Context context) {
            this.a = bVar;
            this.b = executor;
            this.c = (oo2.a) jse.t(aVar, "delegate");
            this.d = (Context) jse.t(context, "context");
        }
    }

    public jq3(oo2 oo2Var, oo2 oo2Var2) {
        this.a = (oo2) jse.t(oo2Var, "creds1");
        this.b = (oo2) jse.t(oo2Var2, "creds2");
    }

    @Override // com.oplus.aiunit.vision.oo2
    public void a(oo2.b bVar, Executor executor, oo2.a aVar) {
        this.a.a(bVar, executor, new a(bVar, executor, aVar, Context.e()));
    }
}
