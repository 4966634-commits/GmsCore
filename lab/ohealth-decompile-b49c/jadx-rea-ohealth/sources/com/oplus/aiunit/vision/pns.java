package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class pns implements dcd {
    public static final pns a = new pns();

    static {
        hl7.b bVarA = hl7.a("languageOption");
        wgr wgrVar = new wgr();
        wgrVar.a(3);
        bVarA.b(wgrVar.b()).a();
        hl7.b bVarA2 = hl7.a("isUsingLegacyApi");
        wgr wgrVar2 = new wgr();
        wgrVar2.a(4);
        bVarA2.b(wgrVar2.b()).a();
        hl7.b bVarA3 = hl7.a("sdkVersion");
        wgr wgrVar3 = new wgr();
        wgrVar3.a(5);
        bVarA3.b(wgrVar3.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        throw null;
    }
}
