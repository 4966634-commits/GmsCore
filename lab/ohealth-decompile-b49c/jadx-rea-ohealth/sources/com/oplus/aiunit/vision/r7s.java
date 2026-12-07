package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class r7s implements dcd {
    public static final r7s a = new r7s();
    public static final hl7 b;
    public static final hl7 c;
    public static final hl7 d;
    public static final hl7 e;
    public static final hl7 f;
    public static final hl7 g;

    static {
        hl7.b bVarA = hl7.a("maxMs");
        wgr wgrVar = new wgr();
        wgrVar.a(1);
        b = bVarA.b(wgrVar.b()).a();
        hl7.b bVarA2 = hl7.a("minMs");
        wgr wgrVar2 = new wgr();
        wgrVar2.a(2);
        c = bVarA2.b(wgrVar2.b()).a();
        hl7.b bVarA3 = hl7.a("avgMs");
        wgr wgrVar3 = new wgr();
        wgrVar3.a(3);
        d = bVarA3.b(wgrVar3.b()).a();
        hl7.b bVarA4 = hl7.a("firstQuartileMs");
        wgr wgrVar4 = new wgr();
        wgrVar4.a(4);
        e = bVarA4.b(wgrVar4.b()).a();
        hl7.b bVarA5 = hl7.a("medianMs");
        wgr wgrVar5 = new wgr();
        wgrVar5.a(5);
        f = bVarA5.b(wgrVar5.b()).a();
        hl7.b bVarA6 = hl7.a("thirdQuartileMs");
        wgr wgrVar6 = new wgr();
        wgrVar6.a(6);
        g = bVarA6.b(wgrVar6.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        jus jusVar = (jus) obj;
        ecd ecdVar2 = ecdVar;
        ecdVar2.g(b, jusVar.c());
        ecdVar2.g(c, jusVar.e());
        ecdVar2.g(d, jusVar.a());
        ecdVar2.g(e, jusVar.b());
        ecdVar2.g(f, jusVar.d());
        ecdVar2.g(g, jusVar.f());
    }
}
