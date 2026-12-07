package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class iqr implements dcd {
    public static final iqr a = new iqr();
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
        rkq rkqVar = new rkq();
        rkqVar.a(1);
        b = bVarA.b(rkqVar.b()).a();
        hl7.b bVarA2 = hl7.a("appVersion");
        rkq rkqVar2 = new rkq();
        rkqVar2.a(2);
        c = bVarA2.b(rkqVar2.b()).a();
        hl7.b bVarA3 = hl7.a("firebaseProjectId");
        rkq rkqVar3 = new rkq();
        rkqVar3.a(3);
        d = bVarA3.b(rkqVar3.b()).a();
        hl7.b bVarA4 = hl7.a("mlSdkVersion");
        rkq rkqVar4 = new rkq();
        rkqVar4.a(4);
        e = bVarA4.b(rkqVar4.b()).a();
        hl7.b bVarA5 = hl7.a("tfliteSchemaVersion");
        rkq rkqVar5 = new rkq();
        rkqVar5.a(5);
        f = bVarA5.b(rkqVar5.b()).a();
        hl7.b bVarA6 = hl7.a("gcmSenderId");
        rkq rkqVar6 = new rkq();
        rkqVar6.a(6);
        g = bVarA6.b(rkqVar6.b()).a();
        hl7.b bVarA7 = hl7.a("apiKey");
        rkq rkqVar7 = new rkq();
        rkqVar7.a(7);
        h = bVarA7.b(rkqVar7.b()).a();
        hl7.b bVarA8 = hl7.a("languages");
        rkq rkqVar8 = new rkq();
        rkqVar8.a(8);
        i = bVarA8.b(rkqVar8.b()).a();
        hl7.b bVarA9 = hl7.a("mlSdkInstanceId");
        rkq rkqVar9 = new rkq();
        rkqVar9.a(9);
        j = bVarA9.b(rkqVar9.b()).a();
        hl7.b bVarA10 = hl7.a("isClearcutClient");
        rkq rkqVar10 = new rkq();
        rkqVar10.a(10);
        k = bVarA10.b(rkqVar10.b()).a();
        hl7.b bVarA11 = hl7.a("isStandaloneMlkit");
        rkq rkqVar11 = new rkq();
        rkqVar11.a(11);
        l = bVarA11.b(rkqVar11.b()).a();
        hl7.b bVarA12 = hl7.a("isJsonLogging");
        rkq rkqVar12 = new rkq();
        rkqVar12.a(12);
        m = bVarA12.b(rkqVar12.b()).a();
        hl7.b bVarA13 = hl7.a("buildLevel");
        rkq rkqVar13 = new rkq();
        rkqVar13.a(13);
        n = bVarA13.b(rkqVar13.b()).a();
        hl7.b bVarA14 = hl7.a("optionalModuleVersion");
        rkq rkqVar14 = new rkq();
        rkqVar14.a(14);
        o = bVarA14.b(rkqVar14.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        rcs rcsVar = (rcs) obj;
        ecd ecdVar2 = ecdVar;
        ecdVar2.g(b, rcsVar.g());
        ecdVar2.g(c, rcsVar.h());
        ecdVar2.g(d, null);
        ecdVar2.g(e, rcsVar.j());
        ecdVar2.g(f, rcsVar.k());
        ecdVar2.g(g, null);
        ecdVar2.g(h, null);
        ecdVar2.g(i, rcsVar.a());
        ecdVar2.g(j, rcsVar.i());
        ecdVar2.g(k, rcsVar.b());
        ecdVar2.g(l, rcsVar.d());
        ecdVar2.g(m, rcsVar.c());
        ecdVar2.g(n, rcsVar.e());
        ecdVar2.g(o, rcsVar.f());
    }
}
