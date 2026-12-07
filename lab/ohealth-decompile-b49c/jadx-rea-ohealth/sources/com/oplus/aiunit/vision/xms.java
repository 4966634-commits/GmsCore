package com.oplus.aiunit.vision;

import com.heytap.accessory.constant.Constants;
import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class xms implements dcd {
    public static final xms a = new xms();

    static {
        hl7.b bVarA = hl7.a("inferenceCommonLogEvent");
        wgr wgrVar = new wgr();
        wgrVar.a(1);
        bVarA.b(wgrVar.b()).a();
        hl7.b bVarA2 = hl7.a("imageInfo");
        wgr wgrVar2 = new wgr();
        wgrVar2.a(2);
        bVarA2.b(wgrVar2.b()).a();
        hl7.b bVarA3 = hl7.a("errorCode");
        wgr wgrVar3 = new wgr();
        wgrVar3.a(3);
        bVarA3.b(wgrVar3.b()).a();
        hl7.b bVarA4 = hl7.a(Constants.EXTRA_PARAMS);
        wgr wgrVar4 = new wgr();
        wgrVar4.a(4);
        bVarA4.b(wgrVar4.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        throw null;
    }
}
