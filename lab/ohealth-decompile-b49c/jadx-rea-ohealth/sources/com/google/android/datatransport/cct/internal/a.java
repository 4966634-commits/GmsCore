package com.google.android.datatransport.cct.internal;

import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.band.cities.CityBean;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.a1b;
import com.oplus.aiunit.vision.ax0;
import com.oplus.aiunit.vision.dcd;
import com.oplus.aiunit.vision.ecd;
import com.oplus.aiunit.vision.gj1;
import com.oplus.aiunit.vision.hl7;
import com.oplus.aiunit.vision.kx0;
import com.oplus.aiunit.vision.l1b;
import com.oplus.aiunit.vision.lx0;
import com.oplus.aiunit.vision.nw6;
import com.oplus.aiunit.vision.oa0;
import com.oplus.aiunit.vision.ts3;
import com.oplus.aiunit.vision.yw0;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class a implements ts3 {
    public static final ts3 a = new a();

    /* renamed from: com.google.android.datatransport.cct.internal.a$a, reason: collision with other inner class name */
    public static final class C0194a implements dcd<oa0> {
        public static final C0194a a = new C0194a();
        public static final hl7 b = hl7.d("sdkVersion");
        public static final hl7 c = hl7.d("model");
        public static final hl7 d = hl7.d("hardware");
        public static final hl7 e = hl7.d("device");
        public static final hl7 f = hl7.d("product");
        public static final hl7 g = hl7.d("osBuild");
        public static final hl7 h = hl7.d(DBTableConstants.BloodPressure.MANUFACTURER);
        public static final hl7 i = hl7.d("fingerprint");
        public static final hl7 j = hl7.d(CityBean.LOCALE);
        public static final hl7 k = hl7.d(AcOpenGetTokenExecutor.COUNTRY_KEY);
        public static final hl7 l = hl7.d("mccMnc");
        public static final hl7 m = hl7.d("applicationBuild");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(oa0 oa0Var, ecd ecdVar) throws IOException {
            ecdVar.g(b, oa0Var.m());
            ecdVar.g(c, oa0Var.j());
            ecdVar.g(d, oa0Var.f());
            ecdVar.g(e, oa0Var.d());
            ecdVar.g(f, oa0Var.l());
            ecdVar.g(g, oa0Var.k());
            ecdVar.g(h, oa0Var.h());
            ecdVar.g(i, oa0Var.e());
            ecdVar.g(j, oa0Var.g());
            ecdVar.g(k, oa0Var.c());
            ecdVar.g(l, oa0Var.i());
            ecdVar.g(m, oa0Var.b());
        }
    }

    public static final class b implements dcd<gj1> {
        public static final b a = new b();
        public static final hl7 b = hl7.d("logRequest");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(gj1 gj1Var, ecd ecdVar) throws IOException {
            ecdVar.g(b, gj1Var.c());
        }
    }

    public static final class c implements dcd<ClientInfo> {
        public static final c a = new c();
        public static final hl7 b = hl7.d("clientType");
        public static final hl7 c = hl7.d("androidClientInfo");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ClientInfo clientInfo, ecd ecdVar) throws IOException {
            ecdVar.g(b, clientInfo.c());
            ecdVar.g(c, clientInfo.b());
        }
    }

    public static final class d implements dcd<a1b> {
        public static final d a = new d();
        public static final hl7 b = hl7.d("eventTimeMs");
        public static final hl7 c = hl7.d("eventCode");
        public static final hl7 d = hl7.d("eventUptimeMs");
        public static final hl7 e = hl7.d("sourceExtension");
        public static final hl7 f = hl7.d("sourceExtensionJsonProto3");
        public static final hl7 g = hl7.d("timezoneOffsetSeconds");
        public static final hl7 h = hl7.d("networkConnectionInfo");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(a1b a1bVar, ecd ecdVar) throws IOException {
            ecdVar.c(b, a1bVar.c());
            ecdVar.g(c, a1bVar.b());
            ecdVar.c(d, a1bVar.d());
            ecdVar.g(e, a1bVar.f());
            ecdVar.g(f, a1bVar.g());
            ecdVar.c(g, a1bVar.h());
            ecdVar.g(h, a1bVar.e());
        }
    }

    public static final class e implements dcd<l1b> {
        public static final e a = new e();
        public static final hl7 b = hl7.d("requestTimeMs");
        public static final hl7 c = hl7.d("requestUptimeMs");
        public static final hl7 d = hl7.d("clientInfo");
        public static final hl7 e = hl7.d("logSource");
        public static final hl7 f = hl7.d("logSourceName");
        public static final hl7 g = hl7.d("logEvent");
        public static final hl7 h = hl7.d("qosTier");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(l1b l1bVar, ecd ecdVar) throws IOException {
            ecdVar.c(b, l1bVar.g());
            ecdVar.c(c, l1bVar.h());
            ecdVar.g(d, l1bVar.b());
            ecdVar.g(e, l1bVar.d());
            ecdVar.g(f, l1bVar.e());
            ecdVar.g(g, l1bVar.c());
            ecdVar.g(h, l1bVar.f());
        }
    }

    public static final class f implements dcd<NetworkConnectionInfo> {
        public static final f a = new f();
        public static final hl7 b = hl7.d("networkType");
        public static final hl7 c = hl7.d("mobileSubtype");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(NetworkConnectionInfo networkConnectionInfo, ecd ecdVar) throws IOException {
            ecdVar.g(b, networkConnectionInfo.c());
            ecdVar.g(c, networkConnectionInfo.b());
        }
    }

    @Override // com.oplus.aiunit.vision.ts3
    public void a(nw6<?> nw6Var) {
        b bVar = b.a;
        nw6Var.a(gj1.class, bVar);
        nw6Var.a(ax0.class, bVar);
        e eVar = e.a;
        nw6Var.a(l1b.class, eVar);
        nw6Var.a(lx0.class, eVar);
        c cVar = c.a;
        nw6Var.a(ClientInfo.class, cVar);
        nw6Var.a(com.google.android.datatransport.cct.internal.b.class, cVar);
        C0194a c0194a = C0194a.a;
        nw6Var.a(oa0.class, c0194a);
        nw6Var.a(yw0.class, c0194a);
        d dVar = d.a;
        nw6Var.a(a1b.class, dVar);
        nw6Var.a(kx0.class, dVar);
        f fVar = f.a;
        nw6Var.a(NetworkConnectionInfo.class, fVar);
        nw6Var.a(com.google.android.datatransport.cct.internal.c.class, fVar);
    }
}
