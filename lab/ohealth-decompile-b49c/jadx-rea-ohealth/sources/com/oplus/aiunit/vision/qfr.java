package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class qfr implements dcd {
    public static final qfr a = new qfr();
    public static final hl7 b;
    public static final hl7 c;
    public static final hl7 d;
    public static final hl7 e;
    public static final hl7 f;

    static {
        hl7.b bVarA = hl7.a("inferenceCommonLogEvent");
        rkq rkqVar = new rkq();
        rkqVar.a(1);
        b = bVarA.b(rkqVar.b()).a();
        hl7.b bVarA2 = hl7.a("options");
        rkq rkqVar2 = new rkq();
        rkqVar2.a(2);
        c = bVarA2.b(rkqVar2.b()).a();
        hl7.b bVarA3 = hl7.a("detectedBarcodeFormats");
        rkq rkqVar3 = new rkq();
        rkqVar3.a(3);
        d = bVarA3.b(rkqVar3.b()).a();
        hl7.b bVarA4 = hl7.a("detectedBarcodeValueTypes");
        rkq rkqVar4 = new rkq();
        rkqVar4.a(4);
        e = bVarA4.b(rkqVar4.b()).a();
        hl7.b bVarA5 = hl7.a("imageInfo");
        rkq rkqVar5 = new rkq();
        rkqVar5.a(5);
        f = bVarA5.b(rkqVar5.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        throw null;
    }
}
