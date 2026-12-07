package com.oplus.aiunit.vision;

import java.io.IOException;

/* loaded from: classes4.dex */
public final class ww0 implements ts3 {
    public static final ts3 a = new ww0();

    public static final class a implements dcd<a5h> {
        public static final a a = new a();
        public static final hl7 b = hl7.d("rolloutId");
        public static final hl7 c = hl7.d("parameterKey");
        public static final hl7 d = hl7.d("parameterValue");
        public static final hl7 e = hl7.d("variantId");
        public static final hl7 f = hl7.d("templateVersion");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(a5h a5hVar, ecd ecdVar) throws IOException {
            ecdVar.g(b, a5hVar.e());
            ecdVar.g(c, a5hVar.c());
            ecdVar.g(d, a5hVar.d());
            ecdVar.g(e, a5hVar.g());
            ecdVar.c(f, a5hVar.f());
        }
    }

    @Override // com.oplus.aiunit.vision.ts3
    public void a(nw6<?> nw6Var) {
        a aVar = a.a;
        nw6Var.a(a5h.class, aVar);
        nw6Var.a(px0.class, aVar);
    }
}
