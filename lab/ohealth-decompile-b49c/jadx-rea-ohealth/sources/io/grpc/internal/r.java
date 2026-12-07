package io.grpc.internal;

import androidx.camera.video.AudioStats;
import com.oplus.aiunit.vision.bfa;
import com.oplus.aiunit.vision.cql;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.lb9;
import com.oplus.aiunit.vision.oxa;
import com.oplus.aiunit.vision.r3h;
import com.oplus.aiunit.vision.ro2;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.y;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class r {
    public final b a;
    public final Map<String, b> b;
    public final Map<String, b> c;
    public final y.d0 d;
    public final Object e;
    public final Map<String, ?> f;

    public static final class b {
        public static final ro2.c<b> g = ro2.c.b("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");
        public final Long a;
        public final Boolean b;
        public final Integer c;
        public final Integer d;
        public final r3h e;
        public final lb9 f;

        public b(Map<String, ?> map, boolean z, int i, int i2) {
            this.a = a0.w(map);
            this.b = a0.x(map);
            Integer numL = a0.l(map);
            this.c = numL;
            if (numL != null) {
                jse.m(numL.intValue() >= 0, "maxInboundMessageSize %s exceeds bounds", numL);
            }
            Integer numK = a0.k(map);
            this.d = numK;
            if (numK != null) {
                jse.m(numK.intValue() >= 0, "maxOutboundMessageSize %s exceeds bounds", numK);
            }
            Map<String, ?> mapR = z ? a0.r(map) : null;
            this.e = mapR == null ? null : b(mapR, i);
            Map<String, ?> mapD = z ? a0.d(map) : null;
            this.f = mapD != null ? a(mapD, i2) : null;
        }

        public static lb9 a(Map<String, ?> map, int i) {
            int iIntValue = ((Integer) jse.t(a0.h(map), "maxAttempts cannot be empty")).intValue();
            jse.h(iIntValue >= 2, "maxAttempts must be greater than 1: %s", iIntValue);
            int iMin = Math.min(iIntValue, i);
            long jLongValue = ((Long) jse.t(a0.c(map), "hedgingDelay cannot be empty")).longValue();
            jse.j(jLongValue >= 0, "hedgingDelay must not be negative: %s", jLongValue);
            return new lb9(iMin, jLongValue, a0.p(map));
        }

        public static r3h b(Map<String, ?> map, int i) {
            int iIntValue = ((Integer) jse.t(a0.i(map), "maxAttempts cannot be empty")).intValue();
            jse.h(iIntValue >= 2, "maxAttempts must be greater than 1: %s", iIntValue);
            int iMin = Math.min(iIntValue, i);
            long jLongValue = ((Long) jse.t(a0.e(map), "initialBackoff cannot be empty")).longValue();
            jse.j(jLongValue > 0, "initialBackoffNanos must be greater than 0: %s", jLongValue);
            long jLongValue2 = ((Long) jse.t(a0.j(map), "maxBackoff cannot be empty")).longValue();
            jse.j(jLongValue2 > 0, "maxBackoff must be greater than 0: %s", jLongValue2);
            Double d = (Double) jse.t(a0.a(map), "backoffMultiplier cannot be empty");
            double dDoubleValue = d.doubleValue();
            jse.m(dDoubleValue > AudioStats.AUDIO_AMPLITUDE_NONE, "backoffMultiplier must be greater than 0: %s", d);
            Long lQ = a0.q(map);
            jse.m(lQ == null || lQ.longValue() >= 0, "perAttemptRecvTimeout cannot be negative: %s", lQ);
            Set<Status.Code> setS = a0.s(map);
            jse.e((lQ == null && setS.isEmpty()) ? false : true, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            return new r3h(iMin, jLongValue, jLongValue2, dDoubleValue, lQ, setS);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return jcd.a(this.a, bVar.a) && jcd.a(this.b, bVar.b) && jcd.a(this.c, bVar.c) && jcd.a(this.d, bVar.d) && jcd.a(this.e, bVar.e) && jcd.a(this.f, bVar.f);
        }

        public int hashCode() {
            return jcd.b(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        public String toString() {
            return com.google.common.base.a.c(this).d("timeoutNanos", this.a).d("waitForReady", this.b).d("maxInboundMessageSize", this.c).d("maxOutboundMessageSize", this.d).d("retryPolicy", this.e).d("hedgingPolicy", this.f).toString();
        }
    }

    public static final class c extends bfa {
        public final r b;

        @Override // com.oplus.aiunit.vision.bfa
        public bfa.b a(oxa.h hVar) {
            return bfa.b.d().b(this.b).a();
        }

        public c(r rVar) {
            this.b = rVar;
        }
    }

    public r(b bVar, Map<String, b> map, Map<String, b> map2, y.d0 d0Var, Object obj, Map<String, ?> map3) {
        this.a = bVar;
        this.b = Collections.unmodifiableMap(new HashMap(map));
        this.c = Collections.unmodifiableMap(new HashMap(map2));
        this.d = d0Var;
        this.e = obj;
        this.f = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    public static r a() {
        return new r(null, new HashMap(), new HashMap(), null, null, null);
    }

    public static r b(Map<String, ?> map, boolean z, int i, int i2, Object obj) {
        y.d0 d0VarV = z ? a0.v(map) : null;
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Map<String, ?> mapB = a0.b(map);
        List<Map<String, ?>> listM = a0.m(map);
        if (listM == null) {
            return new r(null, map2, map3, d0VarV, obj, mapB);
        }
        b bVar = null;
        for (Map<String, ?> map4 : listM) {
            b bVar2 = new b(map4, z, i, i2);
            List<Map<String, ?>> listO = a0.o(map4);
            if (listO != null && !listO.isEmpty()) {
                for (Map<String, ?> map5 : listO) {
                    String strT = a0.t(map5);
                    String strN = a0.n(map5);
                    if (cql.b(strT)) {
                        jse.m(cql.b(strN), "missing service name for method %s", strN);
                        jse.m(bVar == null, "Duplicate default method config in service config %s", map);
                        bVar = bVar2;
                    } else if (cql.b(strN)) {
                        jse.m(!map3.containsKey(strT), "Duplicate service %s", strT);
                        map3.put(strT, bVar2);
                    } else {
                        String strB = MethodDescriptor.b(strT, strN);
                        jse.m(!map2.containsKey(strB), "Duplicate method name %s", strB);
                        map2.put(strB, bVar2);
                    }
                }
            }
        }
        return new r(bVar, map2, map3, d0VarV, obj, mapB);
    }

    public bfa c() {
        if (this.c.isEmpty() && this.b.isEmpty() && this.a == null) {
            return null;
        }
        return new c();
    }

    public Map<String, ?> d() {
        return this.f;
    }

    public Object e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (jcd.a(this.a, rVar.a) && jcd.a(this.b, rVar.b) && jcd.a(this.c, rVar.c) && jcd.a(this.d, rVar.d) && jcd.a(this.e, rVar.e)) {
                return true;
            }
        }
        return false;
    }

    public b f(MethodDescriptor<?, ?> methodDescriptor) {
        b bVar = this.b.get(methodDescriptor.c());
        if (bVar == null) {
            bVar = this.c.get(methodDescriptor.d());
        }
        return bVar == null ? this.a : bVar;
    }

    public y.d0 g() {
        return this.d;
    }

    public int hashCode() {
        return jcd.b(this.a, this.b, this.c, this.d, this.e);
    }

    public String toString() {
        return com.google.common.base.a.c(this).d("defaultMethodConfig", this.a).d("serviceMethodMap", this.b).d("serviceMap", this.c).d("retryThrottling", this.d).d("loadBalancingConfig", this.e).toString();
    }
}
