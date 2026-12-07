package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class cas implements dcd {
    public static final cas a = new cas();

    static {
        hl7.b bVarA = hl7.a("identifyLanguageConfidenceThreshold");
        wgr wgrVar = new wgr();
        wgrVar.a(1);
        bVarA.b(wgrVar.b()).a();
        hl7.b bVarA2 = hl7.a("identifyAllLanguagesConfidenceThreshold");
        wgr wgrVar2 = new wgr();
        wgrVar2.a(2);
        bVarA2.b(wgrVar2.b()).a();
        hl7.b bVarA3 = hl7.a("confidenceThreshold");
        wgr wgrVar3 = new wgr();
        wgrVar3.a(3);
        bVarA3.b(wgrVar3.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        throw null;
    }
}
