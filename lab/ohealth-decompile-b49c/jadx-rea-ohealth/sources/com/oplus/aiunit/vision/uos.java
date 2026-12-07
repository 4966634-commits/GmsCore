package com.oplus.aiunit.vision;

import com.heytap.accessory.constant.Constants;
import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class uos implements dcd {
    public static final uos a = new uos();

    static {
        hl7.b bVarA = hl7.a("deviceInfo");
        wgr wgrVar = new wgr();
        wgrVar.a(1);
        bVarA.b(wgrVar.b()).a();
        hl7.b bVarA2 = hl7.a("nnapiInfo");
        wgr wgrVar2 = new wgr();
        wgrVar2.a(2);
        bVarA2.b(wgrVar2.b()).a();
        hl7.b bVarA3 = hl7.a("gpuInfo");
        wgr wgrVar3 = new wgr();
        wgrVar3.a(3);
        bVarA3.b(wgrVar3.b()).a();
        hl7.b bVarA4 = hl7.a("pipelineIdentifier");
        wgr wgrVar4 = new wgr();
        wgrVar4.a(4);
        bVarA4.b(wgrVar4.b()).a();
        hl7.b bVarA5 = hl7.a("acceptedConfigurations");
        wgr wgrVar5 = new wgr();
        wgrVar5.a(5);
        bVarA5.b(wgrVar5.b()).a();
        hl7.b bVarA6 = hl7.a(Constants.EXTRA_INTENT_ACTION);
        wgr wgrVar6 = new wgr();
        wgrVar6.a(6);
        bVarA6.b(wgrVar6.b()).a();
        hl7.b bVarA7 = hl7.a("status");
        wgr wgrVar7 = new wgr();
        wgrVar7.a(7);
        bVarA7.b(wgrVar7.b()).a();
        hl7.b bVarA8 = hl7.a("customErrors");
        wgr wgrVar8 = new wgr();
        wgrVar8.a(8);
        bVarA8.b(wgrVar8.b()).a();
        hl7.b bVarA9 = hl7.a("benchmarkStatus");
        wgr wgrVar9 = new wgr();
        wgrVar9.a(9);
        bVarA9.b(wgrVar9.b()).a();
        hl7.b bVarA10 = hl7.a("validationTestResult");
        wgr wgrVar10 = new wgr();
        wgrVar10.a(10);
        bVarA10.b(wgrVar10.b()).a();
        hl7.b bVarA11 = hl7.a("timestampUs");
        wgr wgrVar11 = new wgr();
        wgrVar11.a(11);
        bVarA11.b(wgrVar11.b()).a();
        hl7.b bVarA12 = hl7.a("elapsedUs");
        wgr wgrVar12 = new wgr();
        wgrVar12.a(12);
        bVarA12.b(wgrVar12.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        throw null;
    }
}
