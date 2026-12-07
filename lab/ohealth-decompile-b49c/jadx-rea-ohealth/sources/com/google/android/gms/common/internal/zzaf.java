package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class zzaf extends Exception {
    public final ConnectionResult zza;

    public zzaf(ConnectionResult connectionResult) {
        ise.b(connectionResult.hasResolution(), "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.zza = connectionResult;
    }
}
