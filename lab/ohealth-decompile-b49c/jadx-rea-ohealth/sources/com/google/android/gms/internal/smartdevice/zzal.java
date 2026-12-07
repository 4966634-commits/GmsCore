package com.google.android.gms.internal.smartdevice;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.x1o;

/* loaded from: classes3.dex */
final class zzal extends x1o {
    public zzal(zzam zzamVar, twa.a aVar) {
        super(aVar);
    }

    @Override // com.oplus.aiunit.vision.x1o
    public final /* bridge */ /* synthetic */ void unregisterListener(a.b bVar, nlm nlmVar) throws RemoteException {
        nlmVar.c(Boolean.TRUE);
    }
}
