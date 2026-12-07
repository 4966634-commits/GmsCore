package io.grpc.internal;

import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.lx3;
import io.grpc.ChannelLogger;
import io.grpc.HttpConnectProxiedSocketAddress;
import java.io.Closeable;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes12.dex */
public interface f extends Closeable, AutoCloseable {

    public static final class a {
        public String a = "unknown-authority";
        public fr0 b = fr0.c;
        public String c;
        public HttpConnectProxiedSocketAddress d;

        public String a() {
            return this.a;
        }

        public fr0 b() {
            return this.b;
        }

        public a c(String str) {
            this.a = (String) jse.t(str, "authority");
            return this;
        }

        public a d(fr0 fr0Var) {
            jse.t(fr0Var, "eagAttributes");
            this.b = fr0Var;
            return this;
        }

        public a e(HttpConnectProxiedSocketAddress httpConnectProxiedSocketAddress) {
            this.d = httpConnectProxiedSocketAddress;
            return this;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a.equals(aVar.a) && this.b.equals(aVar.b) && jcd.a(this.c, aVar.c) && jcd.a(this.d, aVar.d);
        }

        public a f(String str) {
            this.c = str;
            return this;
        }

        public int hashCode() {
            return jcd.b(this.a, this.b, this.c, this.d);
        }
    }

    Collection<Class<? extends SocketAddress>> H();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    ScheduledExecutorService o();

    lx3 y(SocketAddress socketAddress, a aVar, ChannelLogger channelLogger);
}
