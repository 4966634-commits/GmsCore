package com.google.android.gms.internal.location;

import com.google.android.gms.location.LocationAvailability;
import com.oplus.aiunit.vision.nza;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public final class b implements twa.b {
    public final /* synthetic */ LocationAvailability a;

    public b(zzcw zzcwVar, LocationAvailability locationAvailability) {
        this.a = locationAvailability;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* synthetic */ void notifyListener(Object obj) {
        ((nza) obj).a(this.a);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
