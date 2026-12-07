package com.google.android.gms.internal.location;

import com.google.android.gms.location.LocationResult;
import com.oplus.aiunit.vision.nza;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public final class a implements twa.b {
    public final /* synthetic */ LocationResult a;

    public a(zzcw zzcwVar, LocationResult locationResult) {
        this.a = locationResult;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* synthetic */ void notifyListener(Object obj) {
        ((nza) obj).b(this.a);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
