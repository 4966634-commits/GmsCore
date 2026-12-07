package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import java.io.IOException;
import okhttp3.httpdns.IpInfo;

/* loaded from: classes4.dex */
public final class kw0 implements ts3 {
    public static final ts3 a = new kw0();

    public static final class a implements dcd<MessagingClientEvent> {
        public static final a a = new a();
        public static final hl7 b = hl7.a("projectNumber").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();
        public static final hl7 c = hl7.a("messageId").b(com.google.firebase.encoders.proto.a.b().c(2).a()).a();
        public static final hl7 d = hl7.a("instanceId").b(com.google.firebase.encoders.proto.a.b().c(3).a()).a();
        public static final hl7 e = hl7.a("messageType").b(com.google.firebase.encoders.proto.a.b().c(4).a()).a();
        public static final hl7 f = hl7.a("sdkPlatform").b(com.google.firebase.encoders.proto.a.b().c(5).a()).a();
        public static final hl7 g = hl7.a("packageName").b(com.google.firebase.encoders.proto.a.b().c(6).a()).a();
        public static final hl7 h = hl7.a("collapseKey").b(com.google.firebase.encoders.proto.a.b().c(7).a()).a();
        public static final hl7 i = hl7.a("priority").b(com.google.firebase.encoders.proto.a.b().c(8).a()).a();
        public static final hl7 j = hl7.a(IpInfo.COLUMN_TTL).b(com.google.firebase.encoders.proto.a.b().c(9).a()).a();
        public static final hl7 k = hl7.a("topic").b(com.google.firebase.encoders.proto.a.b().c(10).a()).a();
        public static final hl7 l = hl7.a("bulkId").b(com.google.firebase.encoders.proto.a.b().c(11).a()).a();
        public static final hl7 m = hl7.a(NotificationCompat.CATEGORY_EVENT).b(com.google.firebase.encoders.proto.a.b().c(12).a()).a();
        public static final hl7 n = hl7.a("analyticsLabel").b(com.google.firebase.encoders.proto.a.b().c(13).a()).a();
        public static final hl7 o = hl7.a("campaignId").b(com.google.firebase.encoders.proto.a.b().c(14).a()).a();
        public static final hl7 p = hl7.a("composerLabel").b(com.google.firebase.encoders.proto.a.b().c(15).a()).a();

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MessagingClientEvent messagingClientEvent, ecd ecdVar) throws IOException {
            ecdVar.c(b, messagingClientEvent.l());
            ecdVar.g(c, messagingClientEvent.h());
            ecdVar.g(d, messagingClientEvent.g());
            ecdVar.g(e, messagingClientEvent.i());
            ecdVar.g(f, messagingClientEvent.m());
            ecdVar.g(g, messagingClientEvent.j());
            ecdVar.g(h, messagingClientEvent.d());
            ecdVar.d(i, messagingClientEvent.k());
            ecdVar.d(j, messagingClientEvent.o());
            ecdVar.g(k, messagingClientEvent.n());
            ecdVar.c(l, messagingClientEvent.b());
            ecdVar.g(m, messagingClientEvent.f());
            ecdVar.g(n, messagingClientEvent.a());
            ecdVar.c(o, messagingClientEvent.c());
            ecdVar.g(p, messagingClientEvent.e());
        }
    }

    public static final class b implements dcd<m6c> {
        public static final b a = new b();
        public static final hl7 b = hl7.a("messagingClientEvent").b(com.google.firebase.encoders.proto.a.b().c(1).a()).a();

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(m6c m6cVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, m6cVar.a());
        }
    }

    public static final class c implements dcd<r1f> {
        public static final c a = new c();
        public static final hl7 b = hl7.d("messagingClientEventExtension");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(r1f r1fVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, r1fVar.b());
        }
    }

    @Override // com.oplus.aiunit.vision.ts3
    public void a(nw6<?> nw6Var) {
        nw6Var.a(r1f.class, c.a);
        nw6Var.a(m6c.class, b.a);
        nw6Var.a(MessagingClientEvent.class, a.a);
    }
}
