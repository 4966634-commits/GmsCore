package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class hur implements dcd {
    public static final hur a = new hur();
    public static final hl7 b;
    public static final hl7 c;
    public static final hl7 d;
    public static final hl7 e;
    public static final hl7 f;
    public static final hl7 g;
    public static final hl7 h;

    static {
        hl7.b bVarA = hl7.a("errorCode");
        wgr wgrVar = new wgr();
        wgrVar.a(1);
        b = bVarA.b(wgrVar.b()).a();
        hl7.b bVarA2 = hl7.a("hasResult");
        wgr wgrVar2 = new wgr();
        wgrVar2.a(2);
        c = bVarA2.b(wgrVar2.b()).a();
        hl7.b bVarA3 = hl7.a("isColdCall");
        wgr wgrVar3 = new wgr();
        wgrVar3.a(3);
        d = bVarA3.b(wgrVar3.b()).a();
        hl7.b bVarA4 = hl7.a("imageInfo");
        wgr wgrVar4 = new wgr();
        wgrVar4.a(4);
        e = bVarA4.b(wgrVar4.b()).a();
        hl7.b bVarA5 = hl7.a("options");
        wgr wgrVar5 = new wgr();
        wgrVar5.a(5);
        f = bVarA5.b(wgrVar5.b()).a();
        hl7.b bVarA6 = hl7.a("detectedBarcodeFormats");
        wgr wgrVar6 = new wgr();
        wgrVar6.a(6);
        g = bVarA6.b(wgrVar6.b()).a();
        hl7.b bVarA7 = hl7.a("detectedBarcodeValueTypes");
        wgr wgrVar7 = new wgr();
        wgrVar7.a(7);
        h = bVarA7.b(wgrVar7.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        xjr xjrVar = (xjr) obj;
        ecd ecdVar2 = ecdVar;
        ecdVar2.g(b, xjrVar.c());
        ecdVar2.g(c, null);
        ecdVar2.g(d, xjrVar.e());
        ecdVar2.g(e, null);
        ecdVar2.g(f, xjrVar.d());
        ecdVar2.g(g, xjrVar.a());
        ecdVar2.g(h, xjrVar.b());
    }
}
