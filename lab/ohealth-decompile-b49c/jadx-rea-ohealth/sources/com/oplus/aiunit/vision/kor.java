package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class kor implements dcd {
    public static final kor a = new kor();
    public static final hl7 b;
    public static final hl7 c;
    public static final hl7 d;

    static {
        hl7.b bVarA = hl7.a("languageOption");
        rkq rkqVar = new rkq();
        rkqVar.a(3);
        b = bVarA.b(rkqVar.b()).a();
        hl7.b bVarA2 = hl7.a("isUsingLegacyApi");
        rkq rkqVar2 = new rkq();
        rkqVar2.a(4);
        c = bVarA2.b(rkqVar2.b()).a();
        hl7.b bVarA3 = hl7.a("sdkVersion");
        rkq rkqVar3 = new rkq();
        rkqVar3.a(5);
        d = bVarA3.b(rkqVar3.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        throw null;
    }
}
