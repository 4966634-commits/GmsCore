package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class n8r implements dcd {
    public static final n8r a = new n8r();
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

    static {
        hl7.b bVarA = hl7.a("sdkVersion");
        rkq rkqVar = new rkq();
        rkqVar.a(1);
        b = bVarA.b(rkqVar.b()).a();
        hl7.b bVarA2 = hl7.a("osBuild");
        rkq rkqVar2 = new rkq();
        rkqVar2.a(2);
        c = bVarA2.b(rkqVar2.b()).a();
        hl7.b bVarA3 = hl7.a("brand");
        rkq rkqVar3 = new rkq();
        rkqVar3.a(3);
        d = bVarA3.b(rkqVar3.b()).a();
        hl7.b bVarA4 = hl7.a("device");
        rkq rkqVar4 = new rkq();
        rkqVar4.a(4);
        e = bVarA4.b(rkqVar4.b()).a();
        hl7.b bVarA5 = hl7.a("hardware");
        rkq rkqVar5 = new rkq();
        rkqVar5.a(5);
        f = bVarA5.b(rkqVar5.b()).a();
        hl7.b bVarA6 = hl7.a(DBTableConstants.BloodPressure.MANUFACTURER);
        rkq rkqVar6 = new rkq();
        rkqVar6.a(6);
        g = bVarA6.b(rkqVar6.b()).a();
        hl7.b bVarA7 = hl7.a("model");
        rkq rkqVar7 = new rkq();
        rkqVar7.a(7);
        h = bVarA7.b(rkqVar7.b()).a();
        hl7.b bVarA8 = hl7.a("product");
        rkq rkqVar8 = new rkq();
        rkqVar8.a(8);
        i = bVarA8.b(rkqVar8.b()).a();
        hl7.b bVarA9 = hl7.a("soc");
        rkq rkqVar9 = new rkq();
        rkqVar9.a(9);
        j = bVarA9.b(rkqVar9.b()).a();
        hl7.b bVarA10 = hl7.a("socMetaBuildId");
        rkq rkqVar10 = new rkq();
        rkqVar10.a(10);
        k = bVarA10.b(rkqVar10.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        throw null;
    }
}
