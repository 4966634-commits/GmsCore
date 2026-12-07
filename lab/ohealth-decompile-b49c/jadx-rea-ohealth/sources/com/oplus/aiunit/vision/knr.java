package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class knr implements dcd {
    public static final knr a = new knr();
    public static final hl7 b;
    public static final hl7 c;
    public static final hl7 d;

    static {
        hl7.b bVarA = hl7.a("detectorMode");
        rkq rkqVar = new rkq();
        rkqVar.a(1);
        b = bVarA.b(rkqVar.b()).a();
        hl7.b bVarA2 = hl7.a("streamModeSmoothingRatio");
        rkq rkqVar2 = new rkq();
        rkqVar2.a(2);
        c = bVarA2.b(rkqVar2.b()).a();
        hl7.b bVarA3 = hl7.a("rawSizeMaskEnabled");
        rkq rkqVar3 = new rkq();
        rkqVar3.a(3);
        d = bVarA3.b(rkqVar3.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        throw null;
    }
}
