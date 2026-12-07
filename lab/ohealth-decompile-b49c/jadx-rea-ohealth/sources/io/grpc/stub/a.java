package io.grpc.stub;

import com.oplus.aiunit.vision.f43;
import com.oplus.aiunit.vision.ro2;
import io.grpc.stub.ClientCalls;
import io.grpc.stub.a;
import io.grpc.stub.b;

/* loaded from: classes12.dex */
public abstract class a<S extends a<S>> extends b<S> {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    public a(f43 f43Var, ro2 ro2Var) {
        super(f43Var, ro2Var);
    }

    public static <T extends b<T>> T newStub(b.a<T> aVar, f43 f43Var) {
        return (T) newStub(aVar, f43Var, ro2.l);
    }

    public static <T extends b<T>> T newStub(b.a<T> aVar, f43 f43Var, ro2 ro2Var) {
        return (T) aVar.newStub(f43Var, ro2Var.u(ClientCalls.c, ClientCalls.StubType.FUTURE));
    }
}
