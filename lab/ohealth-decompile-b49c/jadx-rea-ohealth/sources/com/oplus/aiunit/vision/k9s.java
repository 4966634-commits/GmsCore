package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class k9s implements dcd {
    public static final k9s a = new k9s();
    public static final hl7 b;
    public static final hl7 c;
    public static final hl7 d;
    public static final hl7 e;
    public static final hl7 f;
    public static final hl7 g;
    public static final hl7 h;
    public static final hl7 i;
    public static final hl7 j;
    public static final hl7 k;

    static {
        hl7.b bVarA = hl7.a("durationMs");
        wgr wgrVar = new wgr();
        wgrVar.a(1);
        b = bVarA.b(wgrVar.b()).a();
        hl7.b bVarA2 = hl7.a("errorCode");
        wgr wgrVar2 = new wgr();
        wgrVar2.a(2);
        c = bVarA2.b(wgrVar2.b()).a();
        hl7.b bVarA3 = hl7.a("isColdCall");
        wgr wgrVar3 = new wgr();
        wgrVar3.a(3);
        d = bVarA3.b(wgrVar3.b()).a();
        hl7.b bVarA4 = hl7.a("autoManageModelOnBackground");
        wgr wgrVar4 = new wgr();
        wgrVar4.a(4);
        e = bVarA4.b(wgrVar4.b()).a();
        hl7.b bVarA5 = hl7.a("autoManageModelOnLowMemory");
        wgr wgrVar5 = new wgr();
        wgrVar5.a(5);
        f = bVarA5.b(wgrVar5.b()).a();
        hl7.b bVarA6 = hl7.a("isNnApiEnabled");
        wgr wgrVar6 = new wgr();
        wgrVar6.a(6);
        g = bVarA6.b(wgrVar6.b()).a();
        hl7.b bVarA7 = hl7.a("eventsCount");
        wgr wgrVar7 = new wgr();
        wgrVar7.a(7);
        h = bVarA7.b(wgrVar7.b()).a();
        hl7.b bVarA8 = hl7.a("otherErrors");
        wgr wgrVar8 = new wgr();
        wgrVar8.a(8);
        i = bVarA8.b(wgrVar8.b()).a();
        hl7.b bVarA9 = hl7.a("remoteConfigValueForAcceleration");
        wgr wgrVar9 = new wgr();
        wgrVar9.a(9);
        j = bVarA9.b(wgrVar9.b()).a();
        hl7.b bVarA10 = hl7.a("isAccelerated");
        wgr wgrVar10 = new wgr();
        wgrVar10.a(10);
        k = bVarA10.b(wgrVar10.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        vus vusVar = (vus) obj;
        ecd ecdVar2 = ecdVar;
        ecdVar2.g(b, vusVar.e());
        ecdVar2.g(c, vusVar.a());
        ecdVar2.g(d, vusVar.d());
        ecdVar2.g(e, vusVar.b());
        ecdVar2.g(f, vusVar.c());
        ecdVar2.g(g, null);
        ecdVar2.g(h, null);
        ecdVar2.g(i, null);
        ecdVar2.g(j, null);
        ecdVar2.g(k, null);
    }
}
