package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public final class jms implements ins {
    public final /* synthetic */ com.google.android.gms.measurement.internal.n a;

    public jms(com.google.android.gms.measurement.internal.n nVar) {
        this.a = nVar;
    }

    @Override // com.oplus.aiunit.vision.ins
    public final void b(String str, String str2, Bundle bundle) throws IllegalStateException {
        if (!TextUtils.isEmpty(str)) {
            this.a.zzl().y(new gms(this, str, str2, bundle));
        } else if (this.a.l != null) {
            this.a.l.zzj().B().b("AppId not known when logging event", str2);
        }
    }
}
