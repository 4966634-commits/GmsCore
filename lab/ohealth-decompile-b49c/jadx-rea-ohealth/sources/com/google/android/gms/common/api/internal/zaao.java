package com.google.android.gms.common.api.internal;

import androidx.annotation.BinderThread;
import com.google.android.gms.signin.internal.zac;
import com.google.android.gms.signin.internal.zak;
import com.oplus.aiunit.vision.dcq;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
final class zaao extends zac {
    private final WeakReference zaa;

    public zaao(dcq dcqVar) {
        this.zaa = new WeakReference(dcqVar);
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    @BinderThread
    public final void zab(zak zakVar) {
        dcq dcqVar = (dcq) this.zaa.get();
        if (dcqVar == null) {
            return;
        }
        new b(this, dcqVar, dcqVar, zakVar);
        dcqVar.a();
        throw null;
    }
}
