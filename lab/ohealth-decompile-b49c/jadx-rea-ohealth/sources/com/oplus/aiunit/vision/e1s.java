package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hl7;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class e1s implements dcd {
    public static final e1s a = new e1s();
    public static final hl7 b;

    static {
        hl7.b bVarA = hl7.a("format");
        wgr wgrVar = new wgr();
        wgrVar.a(1);
        b = bVarA.b(wgrVar.b()).a();
    }

    @Override // com.oplus.aiunit.vision.lw6
    public final /* bridge */ /* synthetic */ void a(Object obj, ecd ecdVar) throws IOException {
        ecdVar.g(b, ((m3t) obj).a());
    }
}
