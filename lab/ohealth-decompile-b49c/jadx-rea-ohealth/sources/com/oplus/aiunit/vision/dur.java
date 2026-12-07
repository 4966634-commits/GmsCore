package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class dur implements dcd {
    public static final dur a = new dur();
    public static final hl7 b;
    public static final hl7 c;
    public static final hl7 d;

    static {
        hl7.b bVarA = hl7.a("logEventKey");
        wgr wgrVar = new wgr();
        wgrVar.a(1);
        b = bVarA.b(wgrVar.b()).a();
        hl7.b bVarA2 = hl7.a("eventCount");
        wgr wgrVar2 = new wgr();
        wgrVar2.a(2);
        c = bVarA2.b(wgrVar2.b()).a();
        hl7.b bVarA3 = hl7.a("inferenceDurationStats");
        wgr wgrVar3 = new wgr();
        wgrVar3.a(3);
        d = bVarA3.b(wgrVar3.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        ekr ekrVar = (ekr) obj;
        ecd ecdVar2 = ecdVar;
        ecdVar2.g(b, ekrVar.a());
        ecdVar2.g(c, ekrVar.c());
        ecdVar2.g(d, ekrVar.b());
    }
}
