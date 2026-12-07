package com.oplus.aiunit.vision;

import autodispose2.OutsideScopeException;

/* loaded from: classes9.dex */
public final class qsh {
    public static /* synthetic */ dl3 a(msh mshVar) throws Throwable {
        try {
            return mshVar.c();
        } catch (OutsideScopeException e) {
            a04<? super OutsideScopeException> a04VarA = zv0.a();
            if (a04VarA == null) {
                return sk3.e(e);
            }
            a04VarA.accept(e);
            return sk3.b();
        }
    }

    public static sk3 b(final msh mshVar) {
        return sk3.d(new gxl() { // from class: com.oplus.aiunit.vision.psh
            @Override // com.oplus.aiunit.vision.gxl
            public final Object get() {
                return qsh.a(mshVar);
            }
        });
    }
}
