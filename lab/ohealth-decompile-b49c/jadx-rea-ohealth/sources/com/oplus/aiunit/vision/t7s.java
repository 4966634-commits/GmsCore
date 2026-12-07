package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public final class t7s implements ins {
    public final /* synthetic */ com.google.android.gms.measurement.internal.h a;

    public t7s(com.google.android.gms.measurement.internal.h hVar) {
        this.a = hVar;
    }

    @Override // com.oplus.aiunit.vision.ins
    public final void b(String str, String str2, Bundle bundle) throws IllegalStateException {
        if (TextUtils.isEmpty(str)) {
            this.a.M0("auto", str2, bundle);
        } else {
            this.a.c0("auto", str2, bundle, str);
        }
    }
}
