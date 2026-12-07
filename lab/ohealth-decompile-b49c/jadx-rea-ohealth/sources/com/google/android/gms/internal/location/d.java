package com.google.android.gms.internal.location;

import android.location.Location;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.tza;

/* loaded from: classes3.dex */
public final class d implements twa.b {
    public final /* synthetic */ Location a;

    public d(zzcz zzczVar, Location location) {
        this.a = location;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        ((tza) obj).onLocationChanged(this.a);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
