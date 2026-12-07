package io.grpc.stub;

import com.oplus.aiunit.vision.f43;
import com.oplus.aiunit.vision.g93;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.k75;
import com.oplus.aiunit.vision.ofa;
import com.oplus.aiunit.vision.oo2;
import com.oplus.aiunit.vision.ro2;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import io.grpc.c;
import io.grpc.stub.b;
import java.time.Duration;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public abstract class b<S extends b<S>> {
    private final ro2 callOptions;
    private final f43 channel;

    public interface a<T extends b<T>> {
        T newStub(f43 f43Var, ro2 ro2Var);
    }

    public b(f43 f43Var) {
        this(f43Var, ro2.l);
    }

    public static <T extends b<T>> T newStub(a<T> aVar, f43 f43Var) {
        return (T) newStub(aVar, f43Var, ro2.l);
    }

    public abstract S build(f43 f43Var, ro2 ro2Var);

    public final ro2 getCallOptions() {
        return this.callOptions;
    }

    public final f43 getChannel() {
        return this.channel;
    }

    public final S withCallCredentials(oo2 oo2Var) {
        return (S) build(this.channel, this.callOptions.m(oo2Var));
    }

    @Deprecated
    public final S withChannel(f43 f43Var) {
        return (S) build(f43Var, this.callOptions);
    }

    public final S withCompression(String str) {
        return (S) build(this.channel, this.callOptions.n(str));
    }

    public final S withDeadline(k75 k75Var) {
        return (S) build(this.channel, this.callOptions.o(k75Var));
    }

    public final S withDeadlineAfter(long j, TimeUnit timeUnit) {
        return (S) build(this.channel, this.callOptions.p(j, timeUnit));
    }

    public final S withExecutor(Executor executor) {
        return (S) build(this.channel, this.callOptions.q(executor));
    }

    public final S withInterceptors(g93... g93VarArr) {
        return (S) build(c.b(this.channel, g93VarArr), this.callOptions);
    }

    public final S withMaxInboundMessageSize(int i) {
        return (S) build(this.channel, this.callOptions.r(i));
    }

    public final S withMaxOutboundMessageSize(int i) {
        return (S) build(this.channel, this.callOptions.s(i));
    }

    public final S withOnReadyThreshold(int i) {
        return (S) build(this.channel, this.callOptions.t(i));
    }

    public final <T> S withOption(ro2.c<T> cVar, T t) {
        return (S) build(this.channel, this.callOptions.u(cVar, t));
    }

    public final S withWaitForReady() {
        return (S) build(this.channel, this.callOptions.w());
    }

    public b(f43 f43Var, ro2 ro2Var) {
        this.channel = (f43) jse.t(f43Var, AppConfig.CHANNEL);
        this.callOptions = (ro2) jse.t(ro2Var, "callOptions");
    }

    public static <T extends b<T>> T newStub(a<T> aVar, f43 f43Var, ro2 ro2Var) {
        return (T) aVar.newStub(f43Var, ro2Var);
    }

    public final S withDeadlineAfter(Duration duration) {
        return (S) withDeadlineAfter(ofa.a(duration), TimeUnit.NANOSECONDS);
    }
}
