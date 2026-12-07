package io.grpc;

import com.oplus.aiunit.vision.kfa;
import com.oplus.aiunit.vision.pfa;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class InternalChannelz {
    public static final Logger f = Logger.getLogger(InternalChannelz.class.getName());
    public static final InternalChannelz g = new InternalChannelz();
    public final ConcurrentNavigableMap<Long, kfa<Object>> a = new ConcurrentSkipListMap();
    public final ConcurrentNavigableMap<Long, kfa<Object>> b = new ConcurrentSkipListMap();
    public final ConcurrentMap<Long, kfa<Object>> c = new ConcurrentHashMap();
    public final ConcurrentMap<Long, kfa<Object>> d = new ConcurrentHashMap();
    public final ConcurrentMap<Long, ServerSocketMap> e = new ConcurrentHashMap();

    public static final class ServerSocketMap extends ConcurrentSkipListMap<Long, kfa<Object>> {
        private static final long serialVersionUID = -7883772124944661414L;

        private ServerSocketMap() {
        }
    }

    public static <T extends kfa<?>> void a(Map<Long, T> map, T t) {
        map.put(Long.valueOf(t.b().d()), t);
    }

    public static long e(pfa pfaVar) {
        return pfaVar.b().d();
    }

    public static InternalChannelz f() {
        return g;
    }

    public static <T extends kfa<?>> void g(Map<Long, T> map, T t) {
        map.remove(Long.valueOf(e(t)));
    }

    public void b(kfa<Object> kfaVar) {
        a(this.d, kfaVar);
    }

    public void c(kfa<Object> kfaVar) {
        a(this.b, kfaVar);
    }

    public void d(kfa<Object> kfaVar) {
        a(this.c, kfaVar);
    }

    public void h(kfa<Object> kfaVar) {
        g(this.d, kfaVar);
    }

    public void i(kfa<Object> kfaVar) {
        g(this.b, kfaVar);
    }

    public void j(kfa<Object> kfaVar) {
        g(this.c, kfaVar);
    }
}
