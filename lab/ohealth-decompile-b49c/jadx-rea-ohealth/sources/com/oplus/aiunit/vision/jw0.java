package com.oplus.aiunit.vision;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class jw0 implements ts3 {
    public static final ts3 a = new jw0();

    public static final class a implements dcd<l93> {
        public static final a a = new a();
        public static final hl7 b = hl7.a("window").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
        public static final hl7 c = hl7.a("logSourceMetrics").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();
        public static final hl7 d = hl7.a("globalMetrics").b(com.google.firebase.encoders.proto.a.b().c(3).a()).a();
        public static final hl7 e = hl7.a("appNamespace").b(com.google.firebase.encoders.proto.a.b().c(4).a()).a();

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(l93 l93Var, ecd ecdVar) throws IOException {
            ecdVar.g(b, l93Var.d());
            ecdVar.g(c, l93Var.c());
            ecdVar.g(d, l93Var.b());
            ecdVar.g(e, l93Var.a());
        }
    }

    public static final class b implements dcd<uf8> {
        public static final b a = new b();
        public static final hl7 b = hl7.a("storageMetrics").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(uf8 uf8Var, ecd ecdVar) throws IOException {
            ecdVar.g(b, uf8Var.a());
        }
    }

    public static final class c implements dcd<LogEventDropped> {
        public static final c a = new c();
        public static final hl7 b = hl7.a("eventsDroppedCount").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
        public static final hl7 c = hl7.a("reason").b(com.google.firebase.encoders.proto.a.b().c(3).a()).a();

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(LogEventDropped logEventDropped, ecd ecdVar) throws IOException {
            ecdVar.c(b, logEventDropped.a());
            ecdVar.g(c, logEventDropped.b());
        }
    }

    public static final class d implements dcd<o1b> {
        public static final d a = new d();
        public static final hl7 b = hl7.a("logSource").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
        public static final hl7 c = hl7.a("logEventDropped").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(o1b o1bVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, o1bVar.b());
            ecdVar.g(c, o1bVar.a());
        }
    }

    public static final class e implements dcd<s1f> {
        public static final e a = new e();
        public static final hl7 b = hl7.d("clientMetrics");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(s1f s1fVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, s1fVar.b());
        }
    }

    public static final class f implements dcd<qfl> {
        public static final f a = new f();
        public static final hl7 b = hl7.a("currentCacheSizeBytes").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
        public static final hl7 c = hl7.a("maxCacheSizeBytes").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(qfl qflVar, ecd ecdVar) throws IOException {
            ecdVar.c(b, qflVar.a());
            ecdVar.c(c, qflVar.b());
        }
    }

    public static final class g implements dcd<dgn> {
        public static final g a = new g();
        public static final hl7 b = hl7.a("startMs").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
        public static final hl7 c = hl7.a("endMs").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(dgn dgnVar, ecd ecdVar) throws IOException {
            ecdVar.c(b, dgnVar.b());
            ecdVar.c(c, dgnVar.a());
        }
    }

    @Override // com.oplus.aiunit.vision.ts3
    public void a(nw6<?> nw6Var) {
        nw6Var.a(s1f.class, e.a);
        nw6Var.a(l93.class, a.a);
        nw6Var.a(dgn.class, g.a);
        nw6Var.a(o1b.class, d.a);
        nw6Var.a(LogEventDropped.class, c.a);
        nw6Var.a(uf8.class, b.a);
        nw6Var.a(qfl.class, f.a);
    }
}
