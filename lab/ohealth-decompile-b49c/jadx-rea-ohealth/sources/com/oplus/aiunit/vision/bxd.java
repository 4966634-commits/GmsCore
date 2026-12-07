package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.oxa;
import com.oplus.aiunit.vision.p93;
import com.oplus.aiunit.vision.yhm;
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import io.grpc.Status;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.internal.connection.RealConnection;

/* loaded from: classes12.dex */
public final class bxd extends oxa {
    public static final fr0.c<d> r = fr0.c.a("endpointTrackerKey");
    public final e h;
    public final Map<SocketAddress, d> i = new HashMap();
    public final yhm j;
    public final oxa.e k;
    public final si8 l;
    public len m;
    public final ScheduledExecutorService n;
    public yhm.d o;
    public Long p;
    public final ChannelLogger q;

    public class b extends d58 {
        public oxa.e a;

        public b(oxa.e eVar) {
            this.a = new cz8(eVar);
        }

        @Override // com.oplus.aiunit.vision.d58, com.oplus.aiunit.vision.oxa.e
        public oxa.j a(oxa.b bVar) {
            i iVar = bxd.this.new i(bVar, this.a);
            List<dz6> listA = bVar.a();
            if (bxd.m(listA) && bxd.this.i.containsKey(listA.get(0).a().get(0))) {
                d dVar = bxd.this.i.get(listA.get(0).a().get(0));
                dVar.b(iVar);
                if (dVar.d != null) {
                    iVar.n();
                }
            }
            return iVar;
        }

        @Override // com.oplus.aiunit.vision.d58, com.oplus.aiunit.vision.oxa.e
        public void f(ConnectivityState connectivityState, oxa.k kVar) {
            this.a.f(connectivityState, bxd.this.new h(kVar));
        }

        @Override // com.oplus.aiunit.vision.d58
        public oxa.e g() {
            return this.a;
        }
    }

    public class c implements Runnable {
        public g i;
        public ChannelLogger j;

        public c(g gVar, ChannelLogger channelLogger) {
            this.i = gVar;
            this.j = channelLogger;
        }

        @Override // java.lang.Runnable
        public void run() {
            bxd bxdVar = bxd.this;
            bxdVar.p = Long.valueOf(bxdVar.m.a());
            bxd.this.h.j();
            for (j jVar : j.b(this.i, this.j)) {
                bxd bxdVar2 = bxd.this;
                jVar.a(bxdVar2.h, bxdVar2.p.longValue());
            }
            bxd bxdVar3 = bxd.this;
            bxdVar3.h.f(bxdVar3.p);
        }
    }

    public static class d {
        public g a;
        public volatile a b;
        public a c;
        public Long d;
        public int e;
        public final Set<i> f = new HashSet();

        public static class a {
            public AtomicLong a;
            public AtomicLong b;

            public a() {
                this.a = new AtomicLong();
                this.b = new AtomicLong();
            }

            public void a() {
                this.a.set(0L);
                this.b.set(0L);
            }
        }

        public d(g gVar) {
            this.b = new a();
            this.c = new a();
            this.a = gVar;
        }

        public boolean b(i iVar) {
            if (m() && !iVar.o()) {
                iVar.n();
            } else if (!m() && iVar.o()) {
                iVar.q();
            }
            iVar.p(this);
            return this.f.add(iVar);
        }

        public void c() {
            int i = this.e;
            this.e = i == 0 ? 0 : i - 1;
        }

        public void d(long j) {
            this.d = Long.valueOf(j);
            this.e++;
            Iterator<i> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().n();
            }
        }

        public double e() {
            return this.c.b.get() / f();
        }

        public long f() {
            return this.c.a.get() + this.c.b.get();
        }

        public void g(boolean z) {
            g gVar = this.a;
            if (gVar.e == null && gVar.f == null) {
                return;
            }
            if (z) {
                this.b.a.getAndIncrement();
            } else {
                this.b.b.getAndIncrement();
            }
        }

        public boolean h(long j) {
            return j > this.d.longValue() + Math.min(this.a.b.longValue() * ((long) this.e), Math.max(this.a.b.longValue(), this.a.c.longValue()));
        }

        public boolean i(i iVar) {
            iVar.m();
            return this.f.remove(iVar);
        }

        public void j() {
            this.b.a();
            this.c.a();
        }

        public void k() {
            this.e = 0;
        }

        public void l(g gVar) {
            this.a = gVar;
        }

        public boolean m() {
            return this.d != null;
        }

        public double n() {
            return this.c.a.get() / f();
        }

        public void o() {
            this.c.a();
            a aVar = this.b;
            this.b = this.c;
            this.c = aVar;
        }

        public void p() {
            jse.z(this.d != null, "not currently ejected");
            this.d = null;
            Iterator<i> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().q();
            }
        }

        public String toString() {
            return "EndpointTracker{subchannels=" + this.f + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static class e extends f58<Set<SocketAddress>, d> {
        public final Map<Set<SocketAddress>, d> i = new HashMap();

        public void a() {
            for (d dVar : this.i.values()) {
                if (dVar.m()) {
                    dVar.p();
                }
                dVar.k();
            }
        }

        public double c() {
            if (this.i.isEmpty()) {
                return AudioStats.AUDIO_AMPLITUDE_NONE;
            }
            Iterator<d> it = this.i.values().iterator();
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                i2++;
                if (it.next().m()) {
                    i++;
                }
            }
            return (i / i2) * 100.0d;
        }

        public void f(Long l) {
            for (d dVar : this.i.values()) {
                if (!dVar.m()) {
                    dVar.c();
                }
                if (dVar.m() && dVar.h(l.longValue())) {
                    dVar.p();
                }
            }
        }

        public void h(g gVar, Set<Set<SocketAddress>> set) {
            for (Set<SocketAddress> set2 : set) {
                if (!this.i.containsKey(set2)) {
                    this.i.put(set2, new d(gVar));
                }
            }
        }

        public void i() {
            Iterator<d> it = this.i.values().iterator();
            while (it.hasNext()) {
                it.next().j();
            }
        }

        public void j() {
            Iterator<d> it = this.i.values().iterator();
            while (it.hasNext()) {
                it.next().o();
            }
        }

        public void k(g gVar) {
            Iterator<d> it = this.i.values().iterator();
            while (it.hasNext()) {
                it.next().l(gVar);
            }
        }

        @Override // com.oplus.aiunit.vision.f58, com.oplus.aiunit.vision.j58
        public Map<Set<SocketAddress>, d> delegate() {
            return this.i;
        }
    }

    public static class f implements j {
        public final g a;
        public final ChannelLogger b;

        public f(g gVar, ChannelLogger channelLogger) {
            this.a = gVar;
            this.b = channelLogger;
        }

        @Override // com.oplus.aiunit.vision.bxd.j
        public void a(e eVar, long j) {
            List<d> listN = bxd.n(eVar, this.a.f.d.intValue());
            if (listN.size() < this.a.f.c.intValue() || listN.size() == 0) {
                return;
            }
            for (d dVar : listN) {
                if (eVar.c() >= this.a.d.intValue()) {
                    return;
                }
                if (dVar.f() >= this.a.f.d.intValue()) {
                    if (dVar.e() > this.a.f.a.intValue() / 100.0d) {
                        this.b.b(ChannelLogger.ChannelLogLevel.DEBUG, "FailurePercentage algorithm detected outlier: {0}, failureRate={1}", dVar, Double.valueOf(dVar.e()));
                        if (new Random().nextInt(100) < this.a.f.b.intValue()) {
                            dVar.d(j);
                        }
                    }
                }
            }
        }
    }

    public static final class g {
        public final Long a;
        public final Long b;
        public final Long c;
        public final Integer d;
        public final c e;
        public final b f;
        public final Object g;

        public static class a {
            public Long a = Long.valueOf(RealConnection.IDLE_CONNECTION_HEALTHY_NS);
            public Long b = 30000000000L;
            public Long c = 300000000000L;
            public Integer d = 10;
            public c e;
            public b f;
            public Object g;

            public g a() {
                jse.y(this.g != null);
                return new g(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
            }

            public a b(Long l) {
                jse.d(l != null);
                this.b = l;
                return this;
            }

            public a c(Object obj) {
                jse.y(obj != null);
                this.g = obj;
                return this;
            }

            public a d(b bVar) {
                this.f = bVar;
                return this;
            }

            public a e(Long l) {
                jse.d(l != null);
                this.a = l;
                return this;
            }

            public a f(Integer num) {
                jse.d(num != null);
                this.d = num;
                return this;
            }

            public a g(Long l) {
                jse.d(l != null);
                this.c = l;
                return this;
            }

            public a h(c cVar) {
                this.e = cVar;
                return this;
            }
        }

        public static class b {
            public final Integer a;
            public final Integer b;
            public final Integer c;
            public final Integer d;

            public static class a {
                public Integer a = 85;
                public Integer b = 100;
                public Integer c = 5;
                public Integer d = 50;

                public b a() {
                    return new b(this.a, this.b, this.c, this.d);
                }

                public a b(Integer num) {
                    boolean z = false;
                    jse.d(num != null);
                    if (num.intValue() >= 0 && num.intValue() <= 100) {
                        z = true;
                    }
                    jse.d(z);
                    this.b = num;
                    return this;
                }

                public a c(Integer num) {
                    jse.d(num != null);
                    jse.d(num.intValue() >= 0);
                    this.c = num;
                    return this;
                }

                public a d(Integer num) {
                    jse.d(num != null);
                    jse.d(num.intValue() >= 0);
                    this.d = num;
                    return this;
                }

                public a e(Integer num) {
                    boolean z = false;
                    jse.d(num != null);
                    if (num.intValue() >= 0 && num.intValue() <= 100) {
                        z = true;
                    }
                    jse.d(z);
                    this.a = num;
                    return this;
                }
            }

            public b(Integer num, Integer num2, Integer num3, Integer num4) {
                this.a = num;
                this.b = num2;
                this.c = num3;
                this.d = num4;
            }
        }

        public static class c {
            public final Integer a;
            public final Integer b;
            public final Integer c;
            public final Integer d;

            public static final class a {
                public Integer a = 1900;
                public Integer b = 100;
                public Integer c = 5;
                public Integer d = 100;

                public c a() {
                    return new c(this.a, this.b, this.c, this.d);
                }

                public a b(Integer num) {
                    boolean z = false;
                    jse.d(num != null);
                    if (num.intValue() >= 0 && num.intValue() <= 100) {
                        z = true;
                    }
                    jse.d(z);
                    this.b = num;
                    return this;
                }

                public a c(Integer num) {
                    jse.d(num != null);
                    jse.d(num.intValue() >= 0);
                    this.c = num;
                    return this;
                }

                public a d(Integer num) {
                    jse.d(num != null);
                    jse.d(num.intValue() >= 0);
                    this.d = num;
                    return this;
                }

                public a e(Integer num) {
                    jse.d(num != null);
                    this.a = num;
                    return this;
                }
            }

            public c(Integer num, Integer num2, Integer num3, Integer num4) {
                this.a = num;
                this.b = num2;
                this.c = num3;
                this.d = num4;
            }
        }

        public boolean a() {
            return (this.e == null && this.f == null) ? false : true;
        }

        public g(Long l, Long l2, Long l3, Integer num, c cVar, b bVar, Object obj) {
            this.a = l;
            this.b = l2;
            this.c = l3;
            this.d = num;
            this.e = cVar;
            this.f = bVar;
            this.g = obj;
        }
    }

    public class h extends oxa.k {
        public final oxa.k a;

        public class a extends p93.a {
            public final d a;
            public final p93.a b;

            /* renamed from: com.oplus.aiunit.vision.bxd$h$a$a, reason: collision with other inner class name */
            public class C0514a extends v48 {
                public final /* synthetic */ p93 b;

                public C0514a(p93 p93Var) {
                    this.b = p93Var;
                }

                @Override // com.oplus.aiunit.vision.wgl
                public void i(Status status) {
                    a.this.a.g(status.p());
                    p().i(status);
                }

                @Override // com.oplus.aiunit.vision.v48
                public p93 p() {
                    return this.b;
                }
            }

            public class b extends p93 {
                public b() {
                }

                @Override // com.oplus.aiunit.vision.wgl
                public void i(Status status) {
                    a.this.a.g(status.p());
                }
            }

            public a(d dVar, p93.a aVar) {
                this.a = dVar;
                this.b = aVar;
            }

            @Override // com.oplus.aiunit.vision.p93.a
            public p93 a(p93.b bVar, io.grpc.g gVar) {
                p93.a aVar = this.b;
                return aVar != null ? new C0514a(aVar.a(bVar, gVar)) : new b();
            }
        }

        public h(oxa.k kVar) {
            this.a = kVar;
        }

        @Override // com.oplus.aiunit.vision.oxa.k
        public oxa.g a(oxa.h hVar) {
            oxa.g gVarA = this.a.a(hVar);
            oxa.j jVarD = gVarA.d();
            return jVarD != null ? oxa.g.k(jVarD, new a((d) jVarD.c().b(bxd.r), gVarA.c())) : gVarA;
        }
    }

    public class i extends v58 {
        public final oxa.j a;
        public d b;
        public boolean c;
        public az3 d;
        public oxa.l e;
        public final ChannelLogger f;

        public class a implements oxa.l {
            public final oxa.l a;

            public a(oxa.l lVar) {
                this.a = lVar;
            }

            @Override // com.oplus.aiunit.vision.oxa.l
            public void a(az3 az3Var) {
                i.this.d = az3Var;
                if (i.this.c) {
                    return;
                }
                this.a.a(az3Var);
            }
        }

        public i(oxa.b bVar, oxa.e eVar) {
            oxa.b.C0549b<oxa.l> c0549b = oxa.c;
            oxa.l lVar = (oxa.l) bVar.c(c0549b);
            if (lVar != null) {
                this.e = lVar;
                this.a = eVar.a(bVar.e().b(c0549b, new a(lVar)).c());
            } else {
                this.a = eVar.a(bVar);
            }
            this.f = this.a.d();
        }

        @Override // com.oplus.aiunit.vision.v58, com.oplus.aiunit.vision.oxa.j
        public fr0 c() {
            return this.b != null ? this.a.c().d().d(bxd.r, this.b).a() : this.a.c();
        }

        @Override // com.oplus.aiunit.vision.v58, com.oplus.aiunit.vision.oxa.j
        public void g() {
            d dVar = this.b;
            if (dVar != null) {
                dVar.i(this);
            }
            super.g();
        }

        @Override // com.oplus.aiunit.vision.v58, com.oplus.aiunit.vision.oxa.j
        public void h(oxa.l lVar) {
            if (this.e != null) {
                super.h(lVar);
            } else {
                this.e = lVar;
                super.h(new a(lVar));
            }
        }

        @Override // com.oplus.aiunit.vision.v58, com.oplus.aiunit.vision.oxa.j
        public void i(List<dz6> list) {
            if (bxd.m(b()) && bxd.m(list)) {
                if (bxd.this.h.containsValue(this.b)) {
                    this.b.i(this);
                }
                SocketAddress socketAddress = list.get(0).a().get(0);
                if (bxd.this.i.containsKey(socketAddress)) {
                    bxd.this.i.get(socketAddress).b(this);
                }
            } else if (!bxd.m(b()) || bxd.m(list)) {
                if (!bxd.m(b()) && bxd.m(list)) {
                    SocketAddress socketAddress2 = list.get(0).a().get(0);
                    if (bxd.this.i.containsKey(socketAddress2)) {
                        bxd.this.i.get(socketAddress2).b(this);
                    }
                }
            } else if (bxd.this.i.containsKey(a().a().get(0))) {
                d dVar = bxd.this.i.get(a().a().get(0));
                dVar.i(this);
                dVar.j();
            }
            this.a.i(list);
        }

        @Override // com.oplus.aiunit.vision.v58
        public oxa.j j() {
            return this.a;
        }

        public void m() {
            this.b = null;
        }

        public void n() {
            this.c = true;
            this.e.a(az3.b(Status.t.r("The subchannel has been ejected by outlier detection")));
            this.f.b(ChannelLogger.ChannelLogLevel.INFO, "Subchannel ejected: {0}", this);
        }

        public boolean o() {
            return this.c;
        }

        public void p(d dVar) {
            this.b = dVar;
        }

        public void q() {
            this.c = false;
            az3 az3Var = this.d;
            if (az3Var != null) {
                this.e.a(az3Var);
                this.f.b(ChannelLogger.ChannelLogLevel.INFO, "Subchannel unejected: {0}", this);
            }
        }

        @Override // com.oplus.aiunit.vision.v58
        public String toString() {
            return "OutlierDetectionSubchannel{addresses=" + this.a.b() + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public interface j {
        static List<j> b(g gVar, ChannelLogger channelLogger) {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            if (gVar.e != null) {
                aVarBuilder.a(new k(gVar, channelLogger));
            }
            if (gVar.f != null) {
                aVarBuilder.a(new f(gVar, channelLogger));
            }
            return aVarBuilder.e();
        }

        void a(e eVar, long j);
    }

    public static class k implements j {
        public final g a;
        public final ChannelLogger b;

        public k(g gVar, ChannelLogger channelLogger) {
            jse.e(gVar.e != null, "success rate ejection config is null");
            this.a = gVar;
            this.b = channelLogger;
        }

        public static double c(Collection<Double> collection) {
            Iterator<Double> it = collection.iterator();
            double dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
            while (it.hasNext()) {
                dDoubleValue += it.next().doubleValue();
            }
            return dDoubleValue / collection.size();
        }

        public static double d(Collection<Double> collection, double d) {
            Iterator<Double> it = collection.iterator();
            double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
            while (it.hasNext()) {
                double dDoubleValue = it.next().doubleValue() - d;
                d2 += dDoubleValue * dDoubleValue;
            }
            return Math.sqrt(d2 / collection.size());
        }

        @Override // com.oplus.aiunit.vision.bxd.j
        public void a(e eVar, long j) {
            List<d> listN = bxd.n(eVar, this.a.e.d.intValue());
            if (listN.size() < this.a.e.c.intValue() || listN.size() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(((d) it.next()).n()));
            }
            double dC = c(arrayList);
            double d = d(arrayList, dC);
            double dIntValue = dC - ((this.a.e.a.intValue() / 1000.0f) * d);
            for (d dVar : listN) {
                if (eVar.c() >= this.a.d.intValue()) {
                    return;
                }
                if (dVar.n() < dIntValue) {
                    this.b.b(ChannelLogger.ChannelLogLevel.DEBUG, "SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", dVar, Double.valueOf(dVar.n()), Double.valueOf(dC), Double.valueOf(d), Double.valueOf(dIntValue));
                    if (new Random().nextInt(100) < this.a.e.b.intValue()) {
                        dVar.d(j);
                    }
                }
            }
        }
    }

    public bxd(oxa.e eVar, len lenVar) {
        ChannelLogger channelLoggerB = eVar.b();
        this.q = channelLoggerB;
        b bVar = new b((oxa.e) jse.t(eVar, "helper"));
        this.k = bVar;
        this.l = new si8(bVar);
        this.h = new e();
        this.j = (yhm) jse.t(eVar.d(), "syncContext");
        this.n = (ScheduledExecutorService) jse.t(eVar.c(), "timeService");
        this.m = lenVar;
        channelLoggerB.a(ChannelLogger.ChannelLogLevel.DEBUG, "OutlierDetection lb created.");
    }

    public static boolean m(List<dz6> list) {
        Iterator<dz6> it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().a().size();
            if (size > 1) {
                return false;
            }
        }
        return true;
    }

    public static List<d> n(e eVar, int i2) {
        ArrayList arrayList = new ArrayList();
        for (d dVar : eVar.values()) {
            if (dVar.f() >= i2) {
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.oxa
    public Status a(oxa.i iVar) {
        this.q.b(ChannelLogger.ChannelLogLevel.DEBUG, "Received resolution result: {0}", iVar);
        g gVar = (g) iVar.c();
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        for (dz6 dz6Var : iVar.a()) {
            ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf((Collection) dz6Var.a());
            hashSet.add(immutableSetCopyOf);
            for (SocketAddress socketAddress : dz6Var.a()) {
                if (map.containsKey(socketAddress)) {
                    this.q.b(ChannelLogger.ChannelLogLevel.WARNING, "Unexpected duplicated address {0} belongs to multiple endpoints", socketAddress);
                }
                map.put(socketAddress, immutableSetCopyOf);
            }
        }
        this.h.keySet().retainAll(hashSet);
        this.h.k(gVar);
        this.h.h(gVar, hashSet);
        this.i.clear();
        for (Map.Entry entry : map.entrySet()) {
            this.i.put((SocketAddress) entry.getKey(), this.h.get(entry.getValue()));
        }
        if (gVar.a()) {
            Long lValueOf = this.p == null ? gVar.a : Long.valueOf(Math.max(0L, gVar.a.longValue() - (this.m.a() - this.p.longValue())));
            yhm.d dVar = this.o;
            if (dVar != null) {
                dVar.a();
                this.h.i();
            }
            this.o = this.j.d(new c(gVar, this.q), lValueOf.longValue(), gVar.a.longValue(), TimeUnit.NANOSECONDS, this.n);
        } else {
            yhm.d dVar2 = this.o;
            if (dVar2 != null) {
                dVar2.a();
                this.p = null;
                this.h.a();
            }
        }
        this.l.d(iVar.e().d(gVar.g).a());
        return Status.e;
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void c(Status status) {
        this.l.c(status);
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void f() {
        this.l.f();
    }
}
