package com.oplus.aiunit.vision;

import java.io.File;

/* loaded from: classes2.dex */
public class sya extends l7 {
    public static /* synthetic */ void b(String str, String str2, add addVar) throws Throwable {
        lp7.d(str, new File(str2), false);
        addVar.onNext(Float.valueOf(1.0f));
        addVar.onComplete();
    }

    @Override // com.oplus.aiunit.vision.l7
    public ocd<Float> a(final String str, final String str2, String str3) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.rya
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                sya.b(str2, str, addVar);
            }
        });
    }
}
