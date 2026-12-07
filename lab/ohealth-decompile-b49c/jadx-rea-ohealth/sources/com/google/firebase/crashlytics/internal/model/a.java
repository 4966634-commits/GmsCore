package com.google.firebase.crashlytics.internal.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.vision.dcd;
import com.oplus.aiunit.vision.ecd;
import com.oplus.aiunit.vision.hl7;
import com.oplus.aiunit.vision.nw6;
import com.oplus.aiunit.vision.ts3;
import com.oplus.wearable.linkservice.sdk.Node;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class a implements ts3 {
    public static final ts3 a = new a();

    /* renamed from: com.google.firebase.crashlytics.internal.model.a$a, reason: collision with other inner class name */
    public static final class C0246a implements dcd<CrashlyticsReport.a.AbstractC0228a> {
        public static final C0246a a = new C0246a();
        public static final hl7 b = hl7.d("arch");
        public static final hl7 c = hl7.d("libraryName");
        public static final hl7 d = hl7.d("buildId");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.a.AbstractC0228a abstractC0228a, ecd ecdVar) throws IOException {
            ecdVar.g(b, abstractC0228a.b());
            ecdVar.g(c, abstractC0228a.d());
            ecdVar.g(d, abstractC0228a.c());
        }
    }

    public static final class b implements dcd<CrashlyticsReport.a> {
        public static final b a = new b();
        public static final hl7 b = hl7.d("pid");
        public static final hl7 c = hl7.d("processName");
        public static final hl7 d = hl7.d("reasonCode");
        public static final hl7 e = hl7.d("importance");
        public static final hl7 f = hl7.d("pss");
        public static final hl7 g = hl7.d("rss");
        public static final hl7 h = hl7.d("timestamp");
        public static final hl7 i = hl7.d("traceFile");
        public static final hl7 j = hl7.d("buildIdMappingForArch");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.a aVar, ecd ecdVar) throws IOException {
            ecdVar.d(b, aVar.d());
            ecdVar.g(c, aVar.e());
            ecdVar.d(d, aVar.g());
            ecdVar.d(e, aVar.c());
            ecdVar.c(f, aVar.f());
            ecdVar.c(g, aVar.h());
            ecdVar.c(h, aVar.i());
            ecdVar.g(i, aVar.j());
            ecdVar.g(j, aVar.b());
        }
    }

    public static final class c implements dcd<CrashlyticsReport.c> {
        public static final c a = new c();
        public static final hl7 b = hl7.d("key");
        public static final hl7 c = hl7.d("value");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.c cVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, cVar.b());
            ecdVar.g(c, cVar.c());
        }
    }

    public static final class d implements dcd<CrashlyticsReport> {
        public static final d a = new d();
        public static final hl7 b = hl7.d("sdkVersion");
        public static final hl7 c = hl7.d("gmpAppId");
        public static final hl7 d = hl7.d("platform");
        public static final hl7 e = hl7.d("installationUuid");
        public static final hl7 f = hl7.d("firebaseInstallationId");
        public static final hl7 g = hl7.d("firebaseAuthenticationToken");
        public static final hl7 h = hl7.d("appQualitySessionId");
        public static final hl7 i = hl7.d("buildVersion");
        public static final hl7 j = hl7.d("displayVersion");
        public static final hl7 k = hl7.d("session");
        public static final hl7 l = hl7.d("ndkPayload");
        public static final hl7 m = hl7.d("appExitInfo");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport crashlyticsReport, ecd ecdVar) throws IOException {
            ecdVar.g(b, crashlyticsReport.m());
            ecdVar.g(c, crashlyticsReport.i());
            ecdVar.d(d, crashlyticsReport.l());
            ecdVar.g(e, crashlyticsReport.j());
            ecdVar.g(f, crashlyticsReport.h());
            ecdVar.g(g, crashlyticsReport.g());
            ecdVar.g(h, crashlyticsReport.d());
            ecdVar.g(i, crashlyticsReport.e());
            ecdVar.g(j, crashlyticsReport.f());
            ecdVar.g(k, crashlyticsReport.n());
            ecdVar.g(l, crashlyticsReport.k());
            ecdVar.g(m, crashlyticsReport.c());
        }
    }

    public static final class e implements dcd<CrashlyticsReport.d> {
        public static final e a = new e();
        public static final hl7 b = hl7.d("files");
        public static final hl7 c = hl7.d("orgId");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.d dVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, dVar.b());
            ecdVar.g(c, dVar.c());
        }
    }

    public static final class f implements dcd<CrashlyticsReport.d.b> {
        public static final f a = new f();
        public static final hl7 b = hl7.d("filename");
        public static final hl7 c = hl7.d("contents");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.d.b bVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, bVar.c());
            ecdVar.g(c, bVar.b());
        }
    }

    public static final class g implements dcd<CrashlyticsReport.e.a> {
        public static final g a = new g();
        public static final hl7 b = hl7.d("identifier");
        public static final hl7 c = hl7.d("version");
        public static final hl7 d = hl7.d("displayVersion");
        public static final hl7 e = hl7.d("organization");
        public static final hl7 f = hl7.d("installationUuid");
        public static final hl7 g = hl7.d("developmentPlatform");
        public static final hl7 h = hl7.d("developmentPlatformVersion");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.a aVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, aVar.e());
            ecdVar.g(c, aVar.h());
            ecdVar.g(d, aVar.d());
            ecdVar.g(e, aVar.g());
            ecdVar.g(f, aVar.f());
            ecdVar.g(g, aVar.b());
            ecdVar.g(h, aVar.c());
        }
    }

    public static final class h implements dcd<CrashlyticsReport.e.a.b> {
        public static final h a = new h();
        public static final hl7 b = hl7.d("clsId");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.a.b bVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, bVar.a());
        }
    }

    public static final class i implements dcd<CrashlyticsReport.e.c> {
        public static final i a = new i();
        public static final hl7 b = hl7.d("arch");
        public static final hl7 c = hl7.d("model");
        public static final hl7 d = hl7.d("cores");
        public static final hl7 e = hl7.d("ram");
        public static final hl7 f = hl7.d("diskSpace");
        public static final hl7 g = hl7.d("simulator");
        public static final hl7 h = hl7.d("state");
        public static final hl7 i = hl7.d(DBTableConstants.BloodPressure.MANUFACTURER);
        public static final hl7 j = hl7.d("modelClass");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.c cVar, ecd ecdVar) throws IOException {
            ecdVar.d(b, cVar.b());
            ecdVar.g(c, cVar.f());
            ecdVar.d(d, cVar.c());
            ecdVar.c(e, cVar.h());
            ecdVar.c(f, cVar.d());
            ecdVar.e(g, cVar.j());
            ecdVar.d(h, cVar.i());
            ecdVar.g(i, cVar.e());
            ecdVar.g(j, cVar.g());
        }
    }

    public static final class j implements dcd<CrashlyticsReport.e> {
        public static final j a = new j();
        public static final hl7 b = hl7.d("generator");
        public static final hl7 c = hl7.d("identifier");
        public static final hl7 d = hl7.d("appQualitySessionId");
        public static final hl7 e = hl7.d("startedAt");
        public static final hl7 f = hl7.d("endedAt");
        public static final hl7 g = hl7.d("crashed");
        public static final hl7 h = hl7.d(zzfjs.zzaA);
        public static final hl7 i = hl7.d("user");
        public static final hl7 j = hl7.d("os");
        public static final hl7 k = hl7.d("device");
        public static final hl7 l = hl7.d("events");
        public static final hl7 m = hl7.d("generatorType");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e eVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, eVar.g());
            ecdVar.g(c, eVar.j());
            ecdVar.g(d, eVar.c());
            ecdVar.c(e, eVar.l());
            ecdVar.g(f, eVar.e());
            ecdVar.e(g, eVar.n());
            ecdVar.g(h, eVar.b());
            ecdVar.g(i, eVar.m());
            ecdVar.g(j, eVar.k());
            ecdVar.g(k, eVar.d());
            ecdVar.g(l, eVar.f());
            ecdVar.d(m, eVar.h());
        }
    }

    public static final class k implements dcd<CrashlyticsReport.e.d.a> {
        public static final k a = new k();
        public static final hl7 b = hl7.d("execution");
        public static final hl7 c = hl7.d("customAttributes");
        public static final hl7 d = hl7.d("internalKeys");
        public static final hl7 e = hl7.d("background");
        public static final hl7 f = hl7.d("currentProcessDetails");
        public static final hl7 g = hl7.d("appProcessDetails");
        public static final hl7 h = hl7.d("uiOrientation");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.a aVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, aVar.f());
            ecdVar.g(c, aVar.e());
            ecdVar.g(d, aVar.g());
            ecdVar.g(e, aVar.c());
            ecdVar.g(f, aVar.d());
            ecdVar.g(g, aVar.b());
            ecdVar.d(h, aVar.h());
        }
    }

    public static final class l implements dcd<CrashlyticsReport.e.d.a.b.AbstractC0232a> {
        public static final l a = new l();
        public static final hl7 b = hl7.d("baseAddress");
        public static final hl7 c = hl7.d("size");
        public static final hl7 d = hl7.d("name");
        public static final hl7 e = hl7.d(Constants.EXTRA_UUID);

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.a.b.AbstractC0232a abstractC0232a, ecd ecdVar) throws IOException {
            ecdVar.c(b, abstractC0232a.b());
            ecdVar.c(c, abstractC0232a.d());
            ecdVar.g(d, abstractC0232a.c());
            ecdVar.g(e, abstractC0232a.f());
        }
    }

    public static final class m implements dcd<CrashlyticsReport.e.d.a.b> {
        public static final m a = new m();
        public static final hl7 b = hl7.d("threads");
        public static final hl7 c = hl7.d("exception");
        public static final hl7 d = hl7.d("appExitInfo");
        public static final hl7 e = hl7.d("signal");
        public static final hl7 f = hl7.d("binaries");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.a.b bVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, bVar.f());
            ecdVar.g(c, bVar.d());
            ecdVar.g(d, bVar.b());
            ecdVar.g(e, bVar.e());
            ecdVar.g(f, bVar.c());
        }
    }

    public static final class n implements dcd<CrashlyticsReport.e.d.a.b.c> {
        public static final n a = new n();
        public static final hl7 b = hl7.d("type");
        public static final hl7 c = hl7.d("reason");
        public static final hl7 d = hl7.d("frames");
        public static final hl7 e = hl7.d("causedBy");
        public static final hl7 f = hl7.d("overflowCount");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.a.b.c cVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, cVar.f());
            ecdVar.g(c, cVar.e());
            ecdVar.g(d, cVar.c());
            ecdVar.g(e, cVar.b());
            ecdVar.d(f, cVar.d());
        }
    }

    public static final class o implements dcd<CrashlyticsReport.e.d.a.b.AbstractC0236d> {
        public static final o a = new o();
        public static final hl7 b = hl7.d("name");
        public static final hl7 c = hl7.d("code");
        public static final hl7 d = hl7.d(Node.ADDRESS);

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.a.b.AbstractC0236d abstractC0236d, ecd ecdVar) throws IOException {
            ecdVar.g(b, abstractC0236d.d());
            ecdVar.g(c, abstractC0236d.c());
            ecdVar.c(d, abstractC0236d.b());
        }
    }

    public static final class p implements dcd<CrashlyticsReport.e.d.a.b.AbstractC0238e> {
        public static final p a = new p();
        public static final hl7 b = hl7.d("name");
        public static final hl7 c = hl7.d("importance");
        public static final hl7 d = hl7.d("frames");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.a.b.AbstractC0238e abstractC0238e, ecd ecdVar) throws IOException {
            ecdVar.g(b, abstractC0238e.d());
            ecdVar.d(c, abstractC0238e.c());
            ecdVar.g(d, abstractC0238e.b());
        }
    }

    public static final class q implements dcd<CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b> {
        public static final q a = new q();
        public static final hl7 b = hl7.d("pc");
        public static final hl7 c = hl7.d("symbol");
        public static final hl7 d = hl7.d("file");
        public static final hl7 e = hl7.d(TypedValues.CycleType.S_WAVE_OFFSET);
        public static final hl7 f = hl7.d("importance");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b abstractC0240b, ecd ecdVar) throws IOException {
            ecdVar.c(b, abstractC0240b.e());
            ecdVar.g(c, abstractC0240b.f());
            ecdVar.g(d, abstractC0240b.b());
            ecdVar.c(e, abstractC0240b.d());
            ecdVar.d(f, abstractC0240b.c());
        }
    }

    public static final class r implements dcd<CrashlyticsReport.e.d.a.c> {
        public static final r a = new r();
        public static final hl7 b = hl7.d("processName");
        public static final hl7 c = hl7.d("pid");
        public static final hl7 d = hl7.d("importance");
        public static final hl7 e = hl7.d("defaultProcess");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.a.c cVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, cVar.d());
            ecdVar.d(c, cVar.c());
            ecdVar.d(d, cVar.b());
            ecdVar.e(e, cVar.e());
        }
    }

    public static final class s implements dcd<CrashlyticsReport.e.d.c> {
        public static final s a = new s();
        public static final hl7 b = hl7.d("batteryLevel");
        public static final hl7 c = hl7.d("batteryVelocity");
        public static final hl7 d = hl7.d("proximityOn");
        public static final hl7 e = hl7.d("orientation");
        public static final hl7 f = hl7.d("ramUsed");
        public static final hl7 g = hl7.d("diskUsed");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.c cVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, cVar.b());
            ecdVar.d(c, cVar.c());
            ecdVar.e(d, cVar.g());
            ecdVar.d(e, cVar.e());
            ecdVar.c(f, cVar.f());
            ecdVar.c(g, cVar.d());
        }
    }

    public static final class t implements dcd<CrashlyticsReport.e.d> {
        public static final t a = new t();
        public static final hl7 b = hl7.d("timestamp");
        public static final hl7 c = hl7.d("type");
        public static final hl7 d = hl7.d(zzfjs.zzaA);
        public static final hl7 e = hl7.d("device");
        public static final hl7 f = hl7.d("log");
        public static final hl7 g = hl7.d("rollouts");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d dVar, ecd ecdVar) throws IOException {
            ecdVar.c(b, dVar.f());
            ecdVar.g(c, dVar.g());
            ecdVar.g(d, dVar.b());
            ecdVar.g(e, dVar.c());
            ecdVar.g(f, dVar.d());
            ecdVar.g(g, dVar.e());
        }
    }

    public static final class u implements dcd<CrashlyticsReport.e.d.AbstractC0243d> {
        public static final u a = new u();
        public static final hl7 b = hl7.d(DataCollection.CONTENT);

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.AbstractC0243d abstractC0243d, ecd ecdVar) throws IOException {
            ecdVar.g(b, abstractC0243d.b());
        }
    }

    public static final class v implements dcd<CrashlyticsReport.e.d.AbstractC0244e> {
        public static final v a = new v();
        public static final hl7 b = hl7.d("rolloutVariant");
        public static final hl7 c = hl7.d("parameterKey");
        public static final hl7 d = hl7.d("parameterValue");
        public static final hl7 e = hl7.d("templateVersion");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.AbstractC0244e abstractC0244e, ecd ecdVar) throws IOException {
            ecdVar.g(b, abstractC0244e.d());
            ecdVar.g(c, abstractC0244e.b());
            ecdVar.g(d, abstractC0244e.c());
            ecdVar.c(e, abstractC0244e.e());
        }
    }

    public static final class w implements dcd<CrashlyticsReport.e.d.AbstractC0244e.b> {
        public static final w a = new w();
        public static final hl7 b = hl7.d("rolloutId");
        public static final hl7 c = hl7.d("variantId");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.AbstractC0244e.b bVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, bVar.b());
            ecdVar.g(c, bVar.c());
        }
    }

    public static final class x implements dcd<CrashlyticsReport.e.d.f> {
        public static final x a = new x();
        public static final hl7 b = hl7.d("assignments");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.d.f fVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, fVar.b());
        }
    }

    public static final class y implements dcd<CrashlyticsReport.e.AbstractC0245e> {
        public static final y a = new y();
        public static final hl7 b = hl7.d("platform");
        public static final hl7 c = hl7.d("version");
        public static final hl7 d = hl7.d("buildVersion");
        public static final hl7 e = hl7.d("jailbroken");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.AbstractC0245e abstractC0245e, ecd ecdVar) throws IOException {
            ecdVar.d(b, abstractC0245e.c());
            ecdVar.g(c, abstractC0245e.d());
            ecdVar.g(d, abstractC0245e.b());
            ecdVar.e(e, abstractC0245e.e());
        }
    }

    public static final class z implements dcd<CrashlyticsReport.e.f> {
        public static final z a = new z();
        public static final hl7 b = hl7.d("identifier");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CrashlyticsReport.e.f fVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, fVar.b());
        }
    }

    @Override // com.oplus.aiunit.vision.ts3
    public void a(nw6<?> nw6Var) {
        d dVar = d.a;
        nw6Var.a(CrashlyticsReport.class, dVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.b.class, dVar);
        j jVar = j.a;
        nw6Var.a(CrashlyticsReport.e.class, jVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.h.class, jVar);
        g gVar = g.a;
        nw6Var.a(CrashlyticsReport.e.a.class, gVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.i.class, gVar);
        h hVar = h.a;
        nw6Var.a(CrashlyticsReport.e.a.b.class, hVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.j.class, hVar);
        z zVar = z.a;
        nw6Var.a(CrashlyticsReport.e.f.class, zVar);
        nw6Var.a(a0.class, zVar);
        y yVar = y.a;
        nw6Var.a(CrashlyticsReport.e.AbstractC0245e.class, yVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.z.class, yVar);
        i iVar = i.a;
        nw6Var.a(CrashlyticsReport.e.c.class, iVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.k.class, iVar);
        t tVar = t.a;
        nw6Var.a(CrashlyticsReport.e.d.class, tVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.l.class, tVar);
        k kVar = k.a;
        nw6Var.a(CrashlyticsReport.e.d.a.class, kVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.m.class, kVar);
        m mVar = m.a;
        nw6Var.a(CrashlyticsReport.e.d.a.b.class, mVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.n.class, mVar);
        p pVar = p.a;
        nw6Var.a(CrashlyticsReport.e.d.a.b.AbstractC0238e.class, pVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.r.class, pVar);
        q qVar = q.a;
        nw6Var.a(CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.class, qVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.s.class, qVar);
        n nVar = n.a;
        nw6Var.a(CrashlyticsReport.e.d.a.b.c.class, nVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.p.class, nVar);
        b bVar = b.a;
        nw6Var.a(CrashlyticsReport.a.class, bVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.c.class, bVar);
        C0246a c0246a = C0246a.a;
        nw6Var.a(CrashlyticsReport.a.AbstractC0228a.class, c0246a);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.d.class, c0246a);
        o oVar = o.a;
        nw6Var.a(CrashlyticsReport.e.d.a.b.AbstractC0236d.class, oVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.q.class, oVar);
        l lVar = l.a;
        nw6Var.a(CrashlyticsReport.e.d.a.b.AbstractC0232a.class, lVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.o.class, lVar);
        c cVar = c.a;
        nw6Var.a(CrashlyticsReport.c.class, cVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.e.class, cVar);
        r rVar = r.a;
        nw6Var.a(CrashlyticsReport.e.d.a.c.class, rVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.t.class, rVar);
        s sVar = s.a;
        nw6Var.a(CrashlyticsReport.e.d.c.class, sVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.u.class, sVar);
        u uVar = u.a;
        nw6Var.a(CrashlyticsReport.e.d.AbstractC0243d.class, uVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.v.class, uVar);
        x xVar = x.a;
        nw6Var.a(CrashlyticsReport.e.d.f.class, xVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.y.class, xVar);
        v vVar = v.a;
        nw6Var.a(CrashlyticsReport.e.d.AbstractC0244e.class, vVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.w.class, vVar);
        w wVar = w.a;
        nw6Var.a(CrashlyticsReport.e.d.AbstractC0244e.b.class, wVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.x.class, wVar);
        e eVar = e.a;
        nw6Var.a(CrashlyticsReport.d.class, eVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.f.class, eVar);
        f fVar = f.a;
        nw6Var.a(CrashlyticsReport.d.b.class, fVar);
        nw6Var.a(com.google.firebase.crashlytics.internal.model.g.class, fVar);
    }
}
