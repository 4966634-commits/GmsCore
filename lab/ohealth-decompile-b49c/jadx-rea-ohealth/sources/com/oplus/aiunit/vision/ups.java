package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class ups implements dcd {
    public static final ups a = new ups();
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
    public static final hl7 l;
    public static final hl7 m;
    public static final hl7 n;
    public static final hl7 o;

    static {
        hl7.b bVarA = hl7.a("appId");
        wgr wgrVar = new wgr();
        wgrVar.a(1);
        b = bVarA.b(wgrVar.b()).a();
        hl7.b bVarA2 = hl7.a("appVersion");
        wgr wgrVar2 = new wgr();
        wgrVar2.a(2);
        c = bVarA2.b(wgrVar2.b()).a();
        hl7.b bVarA3 = hl7.a("firebaseProjectId");
        wgr wgrVar3 = new wgr();
        wgrVar3.a(3);
        d = bVarA3.b(wgrVar3.b()).a();
        hl7.b bVarA4 = hl7.a("mlSdkVersion");
        wgr wgrVar4 = new wgr();
        wgrVar4.a(4);
        e = bVarA4.b(wgrVar4.b()).a();
        hl7.b bVarA5 = hl7.a("tfliteSchemaVersion");
        wgr wgrVar5 = new wgr();
        wgrVar5.a(5);
        f = bVarA5.b(wgrVar5.b()).a();
        hl7.b bVarA6 = hl7.a("gcmSenderId");
        wgr wgrVar6 = new wgr();
        wgrVar6.a(6);
        g = bVarA6.b(wgrVar6.b()).a();
        hl7.b bVarA7 = hl7.a("apiKey");
        wgr wgrVar7 = new wgr();
        wgrVar7.a(7);
        h = bVarA7.b(wgrVar7.b()).a();
        hl7.b bVarA8 = hl7.a("languages");
        wgr wgrVar8 = new wgr();
        wgrVar8.a(8);
        i = bVarA8.b(wgrVar8.b()).a();
        hl7.b bVarA9 = hl7.a("mlSdkInstanceId");
        wgr wgrVar9 = new wgr();
        wgrVar9.a(9);
        j = bVarA9.b(wgrVar9.b()).a();
        hl7.b bVarA10 = hl7.a("isClearcutClient");
        wgr wgrVar10 = new wgr();
        wgrVar10.a(10);
        k = bVarA10.b(wgrVar10.b()).a();
        hl7.b bVarA11 = hl7.a("isStandaloneMlkit");
        wgr wgrVar11 = new wgr();
        wgrVar11.a(11);
        l = bVarA11.b(wgrVar11.b()).a();
        hl7.b bVarA12 = hl7.a("isJsonLogging");
        wgr wgrVar12 = new wgr();
        wgrVar12.a(12);
        m = bVarA12.b(wgrVar12.b()).a();
        hl7.b bVarA13 = hl7.a("buildLevel");
        wgr wgrVar13 = new wgr();
        wgrVar13.a(13);
        n = bVarA13.b(wgrVar13.b()).a();
        hl7.b bVarA14 = hl7.a("optionalModuleVersion");
        wgr wgrVar14 = new wgr();
        wgrVar14.a(14);
        o = bVarA14.b(wgrVar14.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        r2t r2tVar = (r2t) obj;
        ecd ecdVar2 = ecdVar;
        ecdVar2.g(b, r2tVar.g());
        ecdVar2.g(c, r2tVar.h());
        ecdVar2.g(d, null);
        ecdVar2.g(e, r2tVar.j());
        ecdVar2.g(f, r2tVar.k());
        ecdVar2.g(g, null);
        ecdVar2.g(h, null);
        ecdVar2.g(i, r2tVar.a());
        ecdVar2.g(j, r2tVar.i());
        ecdVar2.g(k, r2tVar.b());
        ecdVar2.g(l, r2tVar.d());
        ecdVar2.g(m, r2tVar.c());
        ecdVar2.g(n, r2tVar.e());
        ecdVar2.g(o, r2tVar.f());
    }
}
